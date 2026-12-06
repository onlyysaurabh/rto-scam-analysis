package p023n;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import p004c.C0049i;
import p006d.C0060e0;
import p006d.C0094v0;
import p010f.C0108d;
import p016i0.InterfaceC0146a;
import p016i0.InterfaceC0157l;
import p025o.C0259b;
import p025o.InterfaceC0261d;

/* JADX INFO: renamed from: n.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0241a implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f482b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0245e f483c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0060e0 f484d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f485e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC0146a f486f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC0157l f487g;

    public /* synthetic */ RunnableC0241a(long j2, C0245e c0245e, C0060e0 c0060e0, int i2, InterfaceC0146a interfaceC0146a, InterfaceC0157l interfaceC0157l) {
        this.f482b = j2;
        this.f483c = c0245e;
        this.f484d = c0060e0;
        this.f485e = i2;
        this.f486f = interfaceC0146a;
        this.f487g = interfaceC0157l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final C0245e c0245e = this.f483c;
        Handler handler = c0245e.f499d;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = this.f482b;
        long j3 = jElapsedRealtime - j2;
        Context context = c0245e.f496a;
        final C0060e0 c0060e0 = this.f484d;
        C0094v0 c0094v0 = c0060e0.f147c;
        int i2 = C0049i.m99i(context, new C0108d(c0094v0.f197a, c0094v0.f198b)) != null ? this.f485e + 1 : 0;
        boolean z2 = i2 >= 3;
        boolean z3 = j3 >= 4000;
        InterfaceC0146a interfaceC0146a = this.f486f;
        boolean z4 = z3;
        final InterfaceC0157l interfaceC0157l = this.f487g;
        if (!(z2 && z4) && j3 < 15000) {
            handler.postDelayed(new RunnableC0241a(j2, c0245e, c0060e0, i2, interfaceC0146a, interfaceC0157l), 500L);
        } else {
            interfaceC0146a.mo0b();
            handler.postDelayed(new Runnable() { // from class: n.b
                @Override // java.lang.Runnable
                public final void run() {
                    C0060e0 c0060e1 = c0060e0;
                    C0094v0 c0094v1 = c0060e1.f147c;
                    String str = c0094v1.f197a;
                    C0245e c0245e2 = c0245e;
                    InterfaceC0261d interfaceC0261dM98h = C0049i.m98h(c0245e2.f496a, new C0108d(str, c0094v1.f198b));
                    boolean zEquals = interfaceC0261dM98h.equals(C0259b.f608a);
                    if (!zEquals) {
                        Log.w("InstallCompletion", "安装完成但拉起目标包失败：" + str + "（" + interfaceC0261dM98h + "）");
                    }
                    c0245e2.m255c(c0060e1);
                    interfaceC0157l.mo1l(new C0244d(true, zEquals));
                }
            }, 1000L);
        }
    }
}
