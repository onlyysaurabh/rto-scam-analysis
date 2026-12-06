package p002b;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlinx.coroutines.flow.C0193l;
import kotlinx.coroutines.internal.C0198d;
import p000a.AbstractC0009j;
import p000a.C0008i;
import p004c.C0049i;
import p006d.C0052a0;
import p006d.C0060e0;
import p006d.C0062f0;
import p006d.C0064g0;
import p006d.C0066h0;
import p006d.C0068i0;
import p006d.C0070j0;
import p006d.C0074l0;
import p006d.C0082p0;
import p006d.C0084q0;
import p006d.C0085r;
import p006d.C0087s;
import p006d.C0088s0;
import p006d.C0093v;
import p006d.C0094v0;
import p006d.C0096w0;
import p006d.C0097x;
import p006d.EnumC0058d0;
import p006d.InterfaceC0092u0;
import p016i0.InterfaceC0146a;
import p016i0.InterfaceC0157l;
import p018j0.AbstractC0173e;
import p018j0.AbstractC0175g;
import p021m.C0239a;
import p023n.C0246f;
import p023n.C0253m;
import p025o.C0262e;
import p032r0.AbstractC0359x;
import p032r0.C0319f1;
import p032r0.C0322g1;
import p032r0.C0337m;
import p039v.EnumC0422c;
import p040w.AbstractC0449r;
import p040w.C0447p;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: b.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0024n {

    /* JADX INFO: renamed from: a */
    public final Activity f81a;

    /* JADX INFO: renamed from: b */
    public final AbstractC0173e f82b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0146a f83c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0173e f84d;

    /* JADX INFO: renamed from: e */
    public final Object f85e = AbstractC0009j.m11G(EnumC0422c.f877c, new C0008i(2, this));

    /* JADX INFO: renamed from: f */
    public C0198d f86f;

    /* JADX INFO: renamed from: g */
    public C0198d f87g;

    /* JADX WARN: Multi-variable type inference failed */
    public C0024n(Activity activity, InterfaceC0157l interfaceC0157l, InterfaceC0146a interfaceC0146a, InterfaceC0157l interfaceC0157l2) {
        this.f81a = activity;
        this.f82b = (AbstractC0173e) interfaceC0157l;
        this.f83c = interfaceC0146a;
        this.f84d = (AbstractC0173e) interfaceC0157l2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, v.b] */
    /* JADX INFO: renamed from: a */
    public final C0015e m76a() {
        return (C0015e) this.f85e.getValue();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m77b() {
        InterfaceC0092u0 interfaceC0092u0 = (InterfaceC0092u0) m76a().f53h.m164g();
        return (AbstractC0175g.m137a(interfaceC0092u0, C0084q0.f182a) || (interfaceC0092u0 instanceof C0082p0) || (interfaceC0092u0 instanceof C0088s0)) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m78c(int i2, int i3) {
        switch (i2) {
            case 7201:
                C0015e c0015eM76a = m76a();
                boolean z2 = i3 == -1;
                c0015eM76a.getClass();
                c0015eM76a.m67c(new C0052a0(z2));
                return true;
            case 7202:
                if (i3 != 1) {
                    m76a().m67c(C0085r.f183a);
                    return true;
                }
                C0015e c0015eM76a2 = m76a();
                c0015eM76a2.getClass();
                c0015eM76a2.m67c(new C0087s(EnumC0058d0.INSTALL_PERMISSION_FAILED, "无法打开未知来源授权页面"));
                return true;
            case 7203:
                m76a().m67c(C0097x.f204a);
                return true;
            case 7204:
                C0015e c0015eM76a3 = m76a();
                if (i3 == -1) {
                    c0015eM76a3.m68d();
                    return true;
                }
                C0319f1 c0319f1 = c0015eM76a3.f56k;
                if (c0319f1 != null) {
                    c0319f1.mo430k(null);
                }
                c0015eM76a3.f56k = AbstractC0359x.m405i(c0015eM76a3.f52g, new C0014d(c0015eM76a3, null), 3);
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m79d() {
        Map map;
        C0198d c0198d = this.f86f;
        if (c0198d != null) {
            AbstractC0359x.m398b(c0198d);
        }
        this.f86f = null;
        C0198d c0198d2 = this.f87g;
        if (c0198d2 != null) {
            AbstractC0359x.m398b(c0198d2);
        }
        this.f87g = null;
        C0015e c0015eM76a = m76a();
        C0253m c0253m = c0015eM76a.f47b;
        String str = c0015eM76a.f58m;
        synchronized (c0253m) {
            str.getClass();
            Map map2 = c0253m.f514a;
            map2.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
            linkedHashMap.remove(str);
            int size = linkedHashMap.size();
            if (size == 0) {
                map = C0447p.f903b;
            } else if (size != 1) {
                map = linkedHashMap;
            } else {
                Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
                Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
                mapSingletonMap.getClass();
                map = mapSingletonMap;
            }
            c0253m.f514a = map;
        }
        C0319f1 c0319f1 = c0015eM76a.f55j;
        if (c0319f1 != null) {
            c0319f1.mo430k(null);
        }
        C0319f1 c0319f2 = c0015eM76a.f56k;
        if (c0319f2 != null) {
            c0319f2.mo430k(null);
        }
        c0015eM76a.f61p.f73g.shutdownNow();
        AbstractC0359x.m398b(c0015eM76a.f52g);
    }

    /* JADX INFO: renamed from: e */
    public final void m80e() {
        C0015e c0015eM76a = m76a();
        InterfaceC0092u0 interfaceC0092u0 = (InterfaceC0092u0) c0015eM76a.f53h.m164g();
        if (interfaceC0092u0 instanceof C0070j0) {
            c0015eM76a.m67c(C0085r.f183a);
        } else if (interfaceC0092u0 instanceof C0074l0) {
            c0015eM76a.m67c(C0097x.f204a);
        } else {
            c0015eM76a.m68d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX INFO: renamed from: f */
    public final void m81f() {
        Map mapSingletonMap;
        boolean z2;
        boolean z3;
        Object c0064g0;
        boolean zContainsKey;
        C0015e c0015eM76a = m76a();
        c0015eM76a.f57l = true;
        C0253m c0253m = c0015eM76a.f47b;
        String str = c0015eM76a.f58m;
        C0011a c0011a = c0015eM76a.f62q;
        synchronized (c0253m) {
            str.getClass();
            c0011a.getClass();
            Map map = c0253m.f514a;
            map.getClass();
            if (map.isEmpty()) {
                mapSingletonMap = Collections.singletonMap(str, c0011a);
                mapSingletonMap.getClass();
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put(str, c0011a);
                mapSingletonMap = linkedHashMap;
            }
            c0253m.f514a = mapSingletonMap;
        }
        C0066h0 c0066h0 = C0066h0.f158a;
        C0246f c0246f = c0015eM76a.f46a;
        C0060e0 c0060e0M259d = c0246f.m259d();
        InterfaceC0459d interfaceC0459d = null;
        if (c0060e0M259d != null) {
            C0049i c0049i = c0015eM76a.f48c;
            Context context = c0015eM76a.f51f;
            context.getClass();
            String str2 = c0060e0M259d.f147c.f197a;
            C0262e c0262e = c0060e0M259d.f148d ? new C0262e(c0060e0M259d.f149e) : null;
            c0049i.getClass();
            if (C0049i.m96e(context, str2, c0262e)) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        String str3 = c0060e0M259d != null ? c0060e0M259d.f152h : null;
        if (str3 != null && !str3.equals(c0015eM76a.f58m)) {
            C0253m c0253m2 = c0015eM76a.f47b;
            synchronized (c0253m2) {
                zContainsKey = c0253m2.f514a.containsKey(str3);
            }
            z3 = zContainsKey;
        }
        InterfaceC0092u0 interfaceC0092u0 = (InterfaceC0092u0) c0015eM76a.f53h.m164g();
        C0068i0 c0068i0 = C0068i0.f160a;
        interfaceC0092u0.getClass();
        if (!(interfaceC0092u0 instanceof C0084q0)) {
            c0064g0 = c0066h0;
        } else if (c0060e0M259d == null || z3) {
            c0064g0 = c0068i0;
        } else {
            c0064g0 = z2 ? new C0064g0(c0060e0M259d) : new C0062f0(c0060e0M259d);
        }
        if (c0064g0.equals(c0066h0)) {
            c0015eM76a.m68d();
        } else if (!c0064g0.equals(c0068i0)) {
            if (c0064g0 instanceof C0064g0) {
                C0060e0 c0060e0 = ((C0064g0) c0064g0).f156a;
                Log.i("InstallCoordinator", "冷启动发现目标包已安装，静默完成：" + c0060e0.f147c.f197a);
                c0015eM76a.m66b(c0060e0);
            } else {
                if (!(c0064g0 instanceof C0062f0)) {
                    throw new C0337m();
                }
                Log.i("InstallCoordinator", "冷启动丢弃残留安装任务：".concat(((C0062f0) c0064g0).f154a.f146b));
                c0246f.m258a();
            }
        }
        if (this.f87g == null) {
            C0198d c0198dM397a = AbstractC0359x.m397a(AbstractC0449r.m498c(new C0322g1(), C0239a.f480d));
            this.f87g = c0198dM397a;
            AbstractC0359x.m405i(c0198dM397a, new C0022l(this, interfaceC0459d, 0), 3);
        }
        C0198d c0198d = this.f86f;
        if (c0198d != null) {
            AbstractC0359x.m398b(c0198d);
        }
        C0198d c0198dM397a2 = AbstractC0359x.m397a(AbstractC0449r.m498c(new C0322g1(), C0239a.f480d));
        this.f86f = c0198dM397a2;
        AbstractC0359x.m405i(c0198dM397a2, new C0022l(this, interfaceC0459d, 1), 3);
    }

    /* JADX INFO: renamed from: g */
    public final void m82g(C0094v0 c0094v0) {
        boolean zContainsKey;
        C0015e c0015eM76a = m76a();
        C0246f c0246f = c0015eM76a.f46a;
        C0193l c0193l = c0015eM76a.f53h;
        InterfaceC0092u0 interfaceC0092u0 = (InterfaceC0092u0) c0193l.m164g();
        C0084q0 c0084q0 = C0084q0.f182a;
        if (AbstractC0175g.m137a(interfaceC0092u0, c0084q0) || (interfaceC0092u0 instanceof C0082p0) || (interfaceC0092u0 instanceof C0088s0)) {
            C0060e0 c0060e0M259d = c0246f.m259d();
            String str = c0060e0M259d != null ? c0060e0M259d.f152h : null;
            if (str != null && !str.equals(c0015eM76a.f58m)) {
                C0253m c0253m = c0015eM76a.f47b;
                synchronized (c0253m) {
                    zContainsKey = c0253m.f514a.containsKey(str);
                }
                if (zContainsKey) {
                    c0193l.m165h(new C0082p0(c0094v0, EnumC0058d0.CONFIG_MISSING, "另一安装任务正在进行"));
                    return;
                }
            }
            File file = new File(c0094v0.f199c);
            if (file.isFile() && file.canRead()) {
                if (file.length() > 0) {
                    C0049i c0049i = c0015eM76a.f48c;
                    Context context = c0015eM76a.f51f;
                    context.getClass();
                    String str2 = c0094v0.f197a;
                    c0049i.getClass();
                    C0262e c0262eM95d = C0049i.m95d(context, str2);
                    C0096w0 c0096w0M17M = AbstractC0009j.m17M(c0084q0, new C0093v(c0094v0));
                    String string = UUID.randomUUID().toString();
                    string.getClass();
                    c0246f.m265j(new C0060e0(2, string, c0094v0, c0262eM95d != null, c0262eM95d != null ? c0262eM95d.f610a : 0L, null, System.currentTimeMillis(), c0015eM76a.f58m));
                    c0193l.m165h(c0096w0M17M.f202a);
                    c0015eM76a.f61p.m73a(c0096w0M17M.f203b);
                    return;
                }
            }
            c0193l.m165h(new C0082p0(c0094v0, EnumC0058d0.APK_MISSING, ""));
        }
    }
}
