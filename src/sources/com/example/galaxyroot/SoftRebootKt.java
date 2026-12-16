package com.example.galaxyroot;

import android.content.Context;
import android.os.PowerManager;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SoftReboot.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"softReboot", "", "context", "Landroid/content/Context;", "app_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class SoftRebootKt {
    public static final boolean softReboot(Context context) {
        Object obj;
        Object m6667constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        for (String str : CollectionsKt.listOf((Object[]) new String[]{"setprop ctl.restart zygote", "stop; start"})) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Process start = new ProcessBuilder("su", "-c", str).redirectErrorStream(true).start();
                m6667constructorimpl = Result.m6667constructorimpl(Boolean.valueOf(start.waitFor(8L, TimeUnit.SECONDS) && start.exitValue() == 0));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m6667constructorimpl = Result.m6667constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m6673isFailureimpl(m6667constructorimpl)) {
                m6667constructorimpl = r4;
            }
            if (((Boolean) m6667constructorimpl).booleanValue()) {
                return true;
            }
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            Object systemService = context.getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            ((PowerManager) systemService).reboot(null);
            obj = Result.m6667constructorimpl(true);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            obj = Result.m6667constructorimpl(ResultKt.createFailure(th2));
        }
        return ((Boolean) (Result.m6673isFailureimpl(obj) ? false : obj)).booleanValue();
    }
}
