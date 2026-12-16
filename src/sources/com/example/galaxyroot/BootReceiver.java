package com.example.galaxyroot;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.Log;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* compiled from: BootReceiver.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/example/galaxyroot/BootReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class BootReceiver extends BroadcastReceiver {
    public static final int $stable = 0;
    private static final String TAG = "galaxyroot";

    @Override // android.content.BroadcastReceiver
    public void onReceive(final Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        if ((Intrinsics.areEqual(action, "android.intent.action.BOOT_COMPLETED") || Intrinsics.areEqual(action, "android.intent.action.LOCKED_BOOT_COMPLETED") || Intrinsics.areEqual(action, "android.intent.action.QUICKBOOT_POWERON")) && AppSettings.INSTANCE.autostart(context) && AppSettings.INSTANCE.attempts(context) < 2 && !new File("/dev/df").exists()) {
            final Context createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
            if (Intrinsics.areEqual(action, "android.intent.action.LOCKED_BOOT_COMPLETED")) {
                Intrinsics.checkNotNull(createDeviceProtectedStorageContext);
                if (!ExploitRunnerKt.hasSupportedSuManager(createDeviceProtectedStorageContext)) {
                    Log.i(TAG, "locked boot: SU manager not visible yet, waiting for BOOT_COMPLETED");
                    return;
                }
            }
            Object systemService = context.getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            final PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, "galaxyroot:boot");
            newWakeLock.acquire(900000L);
            new Thread(new Runnable() { // from class: com.example.galaxyroot.BootReceiver$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BootReceiver.onReceive$lambda$1(context, this, createDeviceProtectedStorageContext, newWakeLock);
                }
            }, "galaxyroot-boot").start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceive$lambda$1(Context context, BootReceiver bootReceiver, Context context2, PowerManager.WakeLock wakeLock) {
        boolean z;
        Object runBlocking$default;
        try {
            try {
                runBlocking$default = BuildersKt__BuildersKt.runBlocking$default(null, new BootReceiver$onReceive$1$rc$1(context2, null), 1, null);
                int intValue = ((Number) runBlocking$default).intValue();
                z = intValue == 0;
                try {
                    Log.i(TAG, "boot: exploit rc=" + intValue);
                    if (z) {
                        AppSettings.INSTANCE.resetAttempts(context);
                        AppSettings.INSTANCE.setPendingRun(context, false);
                    } else {
                        int attempts = AppSettings.INSTANCE.attempts(context) + 1;
                        AppSettings.INSTANCE.setAttempts(context, attempts);
                        AppSettings.INSTANCE.setPendingRun(context, true);
                        AppSettings.INSTANCE.setAutostart(context, false);
                        BootReceiverKt.setBootReceiverEnabled(context, false);
                        Log.i(TAG, "boot: failed (" + attempts + "/2) - autostart disabled");
                    }
                    Result.Companion companion = Result.INSTANCE;
                    wakeLock.release();
                    Result.m6667constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    th = th;
                    try {
                        Log.e(TAG, "boot: exploit failed", th);
                        if (z) {
                            AppSettings.INSTANCE.resetAttempts(context);
                            AppSettings.INSTANCE.setPendingRun(context, false);
                        } else {
                            int attempts2 = AppSettings.INSTANCE.attempts(context) + 1;
                            AppSettings.INSTANCE.setAttempts(context, attempts2);
                            AppSettings.INSTANCE.setPendingRun(context, true);
                            AppSettings.INSTANCE.setAutostart(context, false);
                            BootReceiverKt.setBootReceiverEnabled(context, false);
                            Log.i(TAG, "boot: failed (" + attempts2 + "/2) - autostart disabled");
                        }
                        Result.Companion companion2 = Result.INSTANCE;
                        wakeLock.release();
                        Result.m6667constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        if (z) {
                            AppSettings.INSTANCE.resetAttempts(context);
                            AppSettings.INSTANCE.setPendingRun(context, false);
                        } else {
                            int attempts3 = AppSettings.INSTANCE.attempts(context) + 1;
                            AppSettings.INSTANCE.setAttempts(context, attempts3);
                            AppSettings.INSTANCE.setPendingRun(context, true);
                            AppSettings.INSTANCE.setAutostart(context, false);
                            BootReceiverKt.setBootReceiverEnabled(context, false);
                            Log.i(TAG, "boot: failed (" + attempts3 + "/2) - autostart disabled");
                        }
                        try {
                            Result.Companion companion3 = Result.INSTANCE;
                            wakeLock.release();
                            Result.m6667constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion4 = Result.INSTANCE;
                            Result.m6667constructorimpl(ResultKt.createFailure(th3));
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
        } catch (Throwable th5) {
            Result.Companion companion5 = Result.INSTANCE;
            Result.m6667constructorimpl(ResultKt.createFailure(th5));
        }
    }
}
