package p002b;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlinx.coroutines.flow.C0189h;
import kotlinx.coroutines.flow.C0193l;
import kotlinx.coroutines.internal.C0198d;
import p000a.AbstractC0009j;
import p000a.C0002c;
import p000a.C0008i;
import p004c.C0049i;
import p006d.C0060e0;
import p006d.C0072k0;
import p006d.C0074l0;
import p006d.C0082p0;
import p006d.C0084q0;
import p006d.C0089t;
import p006d.C0090t0;
import p006d.C0094v0;
import p006d.C0096w0;
import p006d.C0098y;
import p006d.InterfaceC0054b0;
import p006d.InterfaceC0092u0;
import p014h.C0125c;
import p018j0.AbstractC0175g;
import p021m.C0239a;
import p023n.C0245e;
import p023n.C0246f;
import p023n.C0248h;
import p023n.C0253m;
import p023n.C0254n;
import p025o.C0262e;
import p027p.C0269f;
import p032r0.AbstractC0359x;
import p032r0.C0319f1;
import p032r0.C0322g1;
import p036t0.EnumC0391i;
import p040w.AbstractC0449r;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: b.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0015e {

    /* JADX INFO: renamed from: a */
    public final C0246f f46a;

    /* JADX INFO: renamed from: b */
    public final C0253m f47b;

    /* JADX INFO: renamed from: c */
    public final C0049i f48c;

    /* JADX INFO: renamed from: d */
    public final C0245e f49d;

    /* JADX INFO: renamed from: e */
    public final C0269f f50e;

    /* JADX INFO: renamed from: f */
    public final Context f51f;

    /* JADX INFO: renamed from: g */
    public final C0198d f52g;

    /* JADX INFO: renamed from: h */
    public final C0193l f53h;

    /* JADX INFO: renamed from: i */
    public final C0189h f54i;

    /* JADX INFO: renamed from: j */
    public C0319f1 f55j;

    /* JADX INFO: renamed from: k */
    public C0319f1 f56k;

    /* JADX INFO: renamed from: l */
    public volatile boolean f57l;

    /* JADX INFO: renamed from: m */
    public final String f58m;

    /* JADX INFO: renamed from: n */
    public final C0125c f59n;

    /* JADX INFO: renamed from: o */
    public final C0125c f60o;

    /* JADX INFO: renamed from: p */
    public final C0019i f61p;

    /* JADX INFO: renamed from: q */
    public final C0011a f62q;

    public C0015e(Context context, C0246f c0246f, C0253m c0253m, C0049i c0049i, C0125c c0125c, C0254n c0254n, C0049i c0049i2, C0248h c0248h, C0245e c0245e, C0269f c0269f) {
        context.getClass();
        c0246f.getClass();
        c0253m.getClass();
        c0049i.getClass();
        c0125c.getClass();
        c0254n.getClass();
        c0049i2.getClass();
        c0248h.getClass();
        c0245e.getClass();
        c0269f.getClass();
        this.f46a = c0246f;
        this.f47b = c0253m;
        this.f48c = c0049i;
        this.f49d = c0245e;
        this.f50e = c0269f;
        Context applicationContext = context.getApplicationContext();
        this.f51f = applicationContext;
        C0198d c0198dM397a = AbstractC0359x.m397a(AbstractC0449r.m498c(new C0322g1(), C0239a.f480d));
        this.f52g = c0198dM397a;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        C0193l c0193l = new C0193l(C0084q0.f182a);
        this.f53h = c0193l;
        C0189h c0189h = new C0189h(4, EnumC0391i.f827b);
        this.f54i = c0189h;
        String string = UUID.randomUUID().toString();
        string.getClass();
        this.f58m = string;
        this.f59n = new C0125c(3, c0193l);
        this.f60o = new C0125c(2, c0189h);
        applicationContext.getClass();
        this.f61p = new C0019i(applicationContext, c0246f, c0125c, c0254n, c0049i2, c0248h, executorServiceNewSingleThreadExecutor, c0198dM397a, new C0012b(this));
        this.f62q = new C0011a(this);
    }

    /* JADX INFO: renamed from: a */
    public static final void m65a(C0015e c0015e) throws IllegalAccessException, InvocationTargetException {
        C0060e0 c0060e0M259d = c0015e.f46a.m259d();
        if (c0060e0M259d == null) {
            return;
        }
        C0049i c0049i = c0015e.f48c;
        Context context = c0015e.f51f;
        context.getClass();
        String str = c0060e0M259d.f147c.f197a;
        C0262e c0262e = c0060e0M259d.f148d ? new C0262e(c0060e0M259d.f149e) : null;
        c0049i.getClass();
        if (C0049i.m96e(context, str, c0262e)) {
            c0015e.m67c(C0089t.f189a);
        } else {
            c0015e.m67c(C0098y.f205a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m66b(C0060e0 c0060e0) {
        C0319f1 c0319f1 = this.f55j;
        if (c0319f1 != null) {
            c0319f1.mo430k(null);
        }
        C0319f1 c0319f2 = this.f56k;
        if (c0319f2 != null) {
            c0319f2.mo430k(null);
        }
        if (c0060e0 == null && (c0060e0 = this.f46a.m259d()) == null) {
            return;
        }
        this.f49d.m254a(c0060e0, new C0008i(1, this), new C0002c(1, this));
    }

    /* JADX INFO: renamed from: c */
    public final void m67c(InterfaceC0054b0 interfaceC0054b0) throws IllegalAccessException, InvocationTargetException {
        C0060e0 c0060e0M259d;
        Integer num;
        C0193l c0193l = this.f53h;
        InterfaceC0092u0 interfaceC0092u0 = (InterfaceC0092u0) c0193l.m164g();
        C0096w0 c0096w0M17M = AbstractC0009j.m17M((InterfaceC0092u0) c0193l.m164g(), interfaceC0054b0);
        List list = c0096w0M17M.f203b;
        InterfaceC0092u0 interfaceC0092u1 = c0096w0M17M.f202a;
        if (AbstractC0175g.m137a(interfaceC0092u1, c0193l.m164g()) && list.isEmpty()) {
            return;
        }
        C0246f c0246f = this.f46a;
        C0060e0 c0060e0M259d2 = c0246f.m259d();
        if (c0060e0M259d2 != null) {
            Integer num2 = c0060e0M259d2.f150f;
            if (interfaceC0092u1 instanceof C0072k0) {
                num = ((C0072k0) interfaceC0092u1).f165b;
            } else if (interfaceC0092u1 instanceof C0074l0) {
                num = ((C0074l0) interfaceC0092u1).f170b;
            } else {
                num = interfaceC0092u1 instanceof C0090t0 ? ((C0090t0) interfaceC0092u1).f191b : num2;
            }
            if (!AbstractC0175g.m137a(num, num2)) {
                c0246f.m265j(C0060e0.m103a(c0060e0M259d2, num));
            }
        }
        c0193l.m165h(interfaceC0092u1);
        if (!(interfaceC0092u0 instanceof C0082p0) && (interfaceC0092u1 instanceof C0082p0) && (c0060e0M259d = c0246f.m259d()) != null) {
            C0082p0 c0082p0 = (C0082p0) interfaceC0092u1;
            C0094v0 c0094v0 = c0082p0.f178a;
            if (c0094v0 == null) {
                c0094v0 = c0060e0M259d.f147c;
            }
            String str = c0060e0M259d.f146b;
            String str2 = c0094v0.f197a;
            String str3 = c0082p0.f179b.f143b;
            C0269f c0269f = this.f50e;
            c0269f.getClass();
            str2.getClass();
            C0246f c0246f2 = c0269f.f630b;
            if (c0246f2.m260e() == null) {
                Log.w("ShellStats", "上报跳过 " + str3 + "：统计未配置");
            } else {
                String strConcat = "terminal_event_".concat(str);
                SharedPreferences sharedPreferences = c0246f2.f501a;
                if (!sharedPreferences.getBoolean(strConcat, false)) {
                    sharedPreferences.edit().putBoolean(strConcat, true).apply();
                    C0269f.m304c(c0269f, str3.equals("user_cancelled") ? "child_install_cancelled" : "child_install_failed", str2, null, null, null, str3, 28);
                }
            }
        }
        this.f61p.m73a(list);
    }

    /* JADX INFO: renamed from: d */
    public final void m68d() {
        InterfaceC0092u0 interfaceC0092u0 = (InterfaceC0092u0) this.f53h.m164g();
        if ((interfaceC0092u0 instanceof C0072k0) || (interfaceC0092u0 instanceof C0090t0)) {
            C0319f1 c0319f1 = this.f55j;
            InterfaceC0459d interfaceC0459d = null;
            if (c0319f1 != null) {
                c0319f1.mo430k(null);
            }
            this.f55j = AbstractC0359x.m405i(this.f52g, new C0013c(this, interfaceC0459d, 0), 3);
        }
    }
}
