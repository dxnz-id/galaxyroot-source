#!/usr/bin/env python3
"""Turn the dead "Autorestart" switch into a working "Disable modules" toggle.

1. res/values/strings.xml: relabel settings_autorestart.
2. smali ExploitRunnerKt.stageLocal: replace the hardcoded `false` written to
   the `disable_modules` key with AppSettings.autorestart(ctx), so the toggle
   value reaches libbootstrap.so (which writes /data/adb/modules/*/disable).

Every assumption about the smali layout is asserted; if the layout differs,
this fails loudly instead of patching the wrong instruction.
"""
import re
import sys
from pathlib import Path

root = Path(sys.argv[1])

# --- 1. relabel the switch (every locale that carries the old label) --------
old = '<string name="settings_autorestart">Autorestart</string>'
new = '<string name="settings_autorestart">Disable modules</string>'
hits = 0
for sx in sorted(root.glob("res/values*/strings.xml")):
    text = sx.read_text(encoding="utf-8")
    if old in text:
        sx.write_text(text.replace(old, new), encoding="utf-8")
        hits += 1
assert hits >= 1, "settings_autorestart label not found in any locale"
print(f"relabeled switch in {hits} locale file(s)")

# --- 2. smali patch --------------------------------------------------------
sm = root / "smali_classes2" / "com" / "example" / "galaxyroot" / "ExploitRunnerKt.smali"
appset = root / "smali_classes2" / "com" / "example" / "galaxyroot" / "AppSettings.smali"
assert sm.exists(), f"missing {sm}"
assert appset.exists(), f"missing {appset}"

# the two symbols we insert must exist with exactly these descriptors
aset = appset.read_text(encoding="utf-8")
assert ".field public static final INSTANCE:Lcom/example/galaxyroot/AppSettings;" in aset, \
    "AppSettings.INSTANCE field declaration not found"
assert ".method public final autorestart(Landroid/content/Context;)Z" in aset, \
    "AppSettings.autorestart(Context)Z method declaration not found"

lines = sm.read_text(encoding="utf-8").splitlines(keepends=True)

# scope to stageLocal(Context, String) - static, so p0 = Context
starts = [k for k, l in enumerate(lines)
          if l.startswith(".method") and "stageLocal(Landroid/content/Context;Ljava/lang/String;)V" in l]
assert len(starts) == 1, f"stageLocal method not found: {len(starts)} matches"
m0 = starts[0]
assert " static " in lines[m0], f"stageLocal is not static: {lines[m0].strip()}"
m1 = next(k for k in range(m0 + 1, len(lines)) if lines[k].startswith(".end method"))
body = lines[m0:m1]

# const-string "disable_modules" inside stageLocal, exactly once
idxs = [k for k, l in enumerate(body)
        if "const-string" in l and '"disable_modules"' in l]
assert len(idxs) == 1, f"expected 1 const-string \"disable_modules\" in stageLocal, got {len(idxs)}"
i = idxs[0]

# dump the whole method so CI logs show the real layout / register liveness
print("---- stageLocal full body ----")
for k, l in enumerate(body):
    print(f"{k:4d}: {l.rstrip()}")
print("-----------------------------")

# sanity: disable_modules is the last key in the editor chain (after soft_reboot)
sr = [k for k, l in enumerate(body) if "const-string" in l and '"soft_reboot"' in l]
assert sr and sr[0] < i, "unexpected key ordering in stageLocal"

dest = re.search(r"const-string\s+(\S+?),", body[i]).group(1)

# the putBoolean that consumes this key register (within the next 8 lines)
j, args = None, None
for k in range(i + 1, min(i + 9, len(body))):
    if "putBoolean(Ljava/lang/String;Z)" in body[k]:
        regs = [r.strip() for r in re.search(r"\{([^}]*)\}", body[k]).group(1).split(",")]
        assert len(regs) == 3, f"unexpected putBoolean args: {regs}"
        if regs[1] == dest:
            j, args = k, regs
            break
assert j is not None, "putBoolean consuming the disable_modules key not found"
editor, key, val = args
assert key == dest and val != key, f"bad register layout: {args}"

# layout must be trivial between key load and putBoolean - anything else means
# we do not understand this bytecode -> fail loudly instead of guessing
for l in body[i + 1:j]:
    assert "invoke" not in l, f"unexpected instruction between key and putBoolean: {l.strip()}"

# drop `const/4 <val>, 0x0` in between (it would clobber our move-result)
dropped = [k for k in range(i + 1, j)
           if re.search(r"const/4\s+%s,\s*0x0\b" % re.escape(val), body[k])]
for k in reversed(dropped):
    del body[k]

# nothing else may touch val between our move-result and the putBoolean
for k in range(i + 1, j - len(dropped)):
    assert not re.search(r"\b%s\b" % re.escape(val), body[k]), \
        f"register {val} still referenced before putBoolean: {body[k].strip()}"

# insert BEFORE the const-string: temp register = key (its old value is dead,
# reloaded on the very next line); value register = val (already consumed by
# the soft_reboot putBoolean above).
ins = [
    f"    sget-object {key}, Lcom/example/galaxyroot/AppSettings;->INSTANCE:Lcom/example/galaxyroot/AppSettings;\n",
    f"    invoke-virtual {{{key}, p0}}, Lcom/example/galaxyroot/AppSettings;->autorestart(Landroid/content/Context;)Z\n",
    f"    move-result {val}\n",
]
body[i:i] = ins
lines[m0:m1] = body
sm.write_text("".join(lines), encoding="utf-8")
print(f"OK: relabeled switch; patched stageLocal "
      f"(key={key}, val={val}, dropped {len(dropped)} const/4, +{len(ins)} instructions)")
