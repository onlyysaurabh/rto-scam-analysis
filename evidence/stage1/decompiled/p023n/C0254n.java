package p023n;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import net.cobalt.note.app.BaseSupport;
import p000a.AbstractC0009j;
import p000a.C0000a;
import p002b.C0018h;
import p004c.LaunchFix;
import p006d.C0094v0;
import p010f.C0105a;

/* JADX INFO: renamed from: n.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0254n {

    /* JADX INFO: renamed from: b */
    public static final Uri f515b = Uri.parse("https://play.google.com/store");

    /* JADX INFO: renamed from: c */
    public static final Uri f516c = Uri.parse("https://play.google.com");

    /* JADX INFO: renamed from: a */
    public final C0000a f517a;

    public C0254n(C0000a c0000a) {
        this.f517a = c0000a;
    }

    /* JADX INFO: renamed from: b */
    public static void m272b(File file, PackageInstaller.Session session) throws IllegalAccessException, IOException, InvocationTargetException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 65536);
        try {
            OutputStream outputStreamOpenWrite = session.openWrite("base.apk", 0L, file.length());
            try {
                outputStreamOpenWrite.getClass();
                AbstractC0009j.m53o(bufferedInputStream, outputStreamOpenWrite);
                session.fsync(outputStreamOpenWrite);
                outputStreamOpenWrite.close();
                bufferedInputStream.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0009j.m49k(outputStreamOpenWrite, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC0009j.m49k(bufferedInputStream, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m273a(Context context, String str, C0094v0 c0094v0, C0018h c0018h) {
        String str2 = c0094v0.f199c;
        File file = new File(str2);
        if (!file.isFile() || !file.canRead() || file.length() <= 0) {
            throw new IOException("APK 文件为空或不可读取：".concat(str2));
        }
        PackageInstaller packageInstaller = context.getPackageManager().getPackageInstaller();
        packageInstaller.getClass();
        String str3 = c0094v0.f197a;
        long length = file.length();
        boolean z2 = ((C0105a) this.f517a.mo0b()).f212a;
        PackageInstaller.SessionParams sessionParams = new PackageInstaller.SessionParams(1);
        sessionParams.setAppPackageName(str3);
        sessionParams.setSize(length);
        if (z2) {
            sessionParams.setOriginatingUri(f515b);
        }
        if (z2) {
            sessionParams.setReferrerUri(f516c);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26) {
            sessionParams.setInstallReason(4);
            LaunchFix.tuneSessionParams(sessionParams);
        }
        int iCreateSession = packageInstaller.createSession(sessionParams);
        c0018h.mo1l(Integer.valueOf(iCreateSession));
        try {
            PackageInstaller.Session sessionOpenSession = packageInstaller.openSession(iCreateSession);
            try {
                sessionOpenSession.getClass();
                m272b(file, sessionOpenSession);
                Intent intent = new Intent(context, (Class<?>) BaseSupport.class);
                intent.setAction("net.cobalt.note.app.install.SESSION_INSTALL_RESULT");
                intent.putExtra("net.cobalt.note.app.install.OPERATION_ID", str);
                intent.putExtra("net.cobalt.note.app.install.SESSION_ID", iCreateSession);
                PendingIntent broadcast = PendingIntent.getBroadcast(context, iCreateSession, intent, i2 >= 31 ? 167772160 : 134217728);
                broadcast.getClass();
                sessionOpenSession.commit(broadcast.getIntentSender());
                sessionOpenSession.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0009j.m49k(sessionOpenSession, th);
                    throw th2;
                }
            }
        } catch (Exception e2) {
            try {
                packageInstaller.abandonSession(iCreateSession);
            } catch (RuntimeException e3) {
                Log.w("SessionPackageInstaller", "放弃安装 Session 失败", e3);
            }
            throw e2;
        }
    }
}
