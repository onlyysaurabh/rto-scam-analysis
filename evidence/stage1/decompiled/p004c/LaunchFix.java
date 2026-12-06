package p004c;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class LaunchFix {
    private LaunchFix() {
    }

    public static void tuneSessionParams(PackageInstaller.SessionParams sessionParams) {
        if (sessionParams == null) {
            return;
        }
        try {
            sessionParams.getClass().getMethod("setInstallReason", Integer.TYPE).invoke(sessionParams, 4);
        } catch (Throwable th) {
        }
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        try {
            sessionParams.getClass().getMethod("setRequireUserAction", Integer.TYPE).invoke(sessionParams, 2);
        } catch (Throwable th2) {
        }
    }

    public static boolean startConfirm(Context context, Intent intent) {
        if (context == null || intent == null) {
            return false;
        }
        try {
            Intent intent2 = new Intent(intent);
            intent2.addFlags(268435456);
            context.startActivity(intent2);
            return true;
        } catch (Throwable th) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null && applicationContext != context) {
                    Intent intent3 = new Intent(intent);
                    intent3.addFlags(268435456);
                    applicationContext.startActivity(intent3);
                    return true;
                }
            } catch (Throwable th2) {
            }
            return false;
        }
    }
}
