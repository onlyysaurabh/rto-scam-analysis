package p000a;

import android.content.Intent;
import android.os.SystemClock;
import android.util.Log;
import net.cobalt.note.app.SearchMessageUtils;
import net.cobalt.note.app.StartupModel;
import p002b.C0015e;
import p002b.C0019i;
import p002b.C0029s;
import p003b0.AbstractC0040g;
import p004c.C0042b;
import p004c.C0049i;
import p006d.C0060e0;
import p006d.C0081p;
import p006d.C0087s;
import p006d.C0089t;
import p006d.C0095w;
import p006d.C0096w0;
import p006d.EnumC0058d0;
import p010f.C0108d;
import p016i0.InterfaceC0161p;
import p018j0.AbstractC0175g;
import p023n.C0249i;
import p023n.C0250j;
import p023n.C0251k;
import p023n.InterfaceC0252l;
import p027p.C0269f;
import p031r.C0298e;
import p032r0.C0337m;
import p032r0.InterfaceC0353u;
import p039v.C0424e;
import p039v.C0425f;
import p039v.C0430k;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: a.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0005f extends AbstractC0040g implements InterfaceC0161p {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f24f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f25g;

    /* JADX INFO: renamed from: h */
    public /* synthetic */ Object f26h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0005f(Object obj, Object obj2, InterfaceC0459d interfaceC0459d, int i2) {
        super(2, interfaceC0459d);
        this.f24f = i2;
        this.f25g = obj;
        this.f26h = obj2;
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: a */
    public final InterfaceC0459d mo3a(Object obj, InterfaceC0459d interfaceC0459d) {
        switch (this.f24f) {
            case 0:
                return new C0005f((StartupModel) this.f25g, (C0108d) this.f26h, interfaceC0459d, 0);
            case 1:
                C0005f c0005f = new C0005f((StartupModel) this.f25g, interfaceC0459d);
                c0005f.f26h = obj;
                return c0005f;
            case 2:
                return new C0005f((C0015e) this.f25g, (C0096w0) this.f26h, interfaceC0459d, 2);
            case 3:
                return new C0005f((C0015e) this.f25g, (InterfaceC0252l) this.f26h, interfaceC0459d, 3);
            case 4:
                return new C0005f((C0019i) this.f25g, (Intent) this.f26h, interfaceC0459d, 4);
            case 5:
                return new C0005f((C0019i) this.f25g, (Exception) this.f26h, interfaceC0459d, 5);
            case 6:
                return new C0005f((SearchMessageUtils) this.f25g, (C0298e) this.f26h, interfaceC0459d, 6);
            default:
                C0005f c0005f2 = new C0005f((SearchMessageUtils) this.f26h, interfaceC0459d);
                c0005f2.f25g = obj;
                return c0005f2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0170  */
    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: c */
    public final Object mo2c(Object obj) throws Throwable {
        boolean z2;
        Object c0424e;
        Object c0424e2;
        int i2 = this.f24f;
        EnumC0058d0 enumC0058d0 = EnumC0058d0.INSTALLER_START_FAILED;
        C0430k c0430k = C0430k.f892a;
        switch (i2) {
            case 0:
                AbstractC0009j.m40e0(obj);
                StartupModel startupModel = (StartupModel) this.f25g;
                C0108d c0108d = (C0108d) this.f26h;
                int i3 = StartupModel.f590d;
                C0001b c0001bM63y = AbstractC0009j.m63y(startupModel);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (c0108d != null) {
                    Log.i("LaunchRouterActivity", "LaunchRouterActivity: 调用 statsReporter.configure 发送 shell_opened 上报");
                    c0001bM63y.f7f.m305a(c0108d.f225f, c0108d.f220a);
                } else {
                    Log.w("LaunchRouterActivity", "LaunchRouterActivity: runtime.config 为 null");
                }
                C0060e0 c0060e0M259d = c0001bM63y.f3b.m259d();
                if (c0060e0M259d != null) {
                    C0049i c0049i = c0001bM63y.f5d;
                    String str = c0060e0M259d.f147c.f197a;
                    c0049i.getClass();
                    str.getClass();
                    if (C0049i.m95d(startupModel, str) != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                C0042b c0042bM100f = c0108d != null ? c0001bM63y.f6e.m100f(startupModel, c0108d) : null;
                Log.i("LaunchRouterActivity", "路由事实收集耗时 " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
                return new C0007h(c0060e0M259d, z2, c0042bM100f);
            case 1:
                AbstractC0009j.m40e0(obj);
                try {
                    c0424e = AbstractC0009j.m63y((StartupModel) this.f25g).f8g.m333d();
                    break;
                } catch (Throwable th) {
                    c0424e = new C0424e(th);
                }
                Throwable thM486a = C0425f.m486a(c0424e);
                if (thM486a != null) {
                    Log.w("LaunchRouterActivity", "准备母包运行资源失败", thM486a);
                }
                if (c0424e instanceof C0424e) {
                    return null;
                }
                return c0424e;
            case 2:
                AbstractC0009j.m40e0(obj);
                ((C0015e) this.f25g).f61p.m73a(((C0096w0) this.f26h).f203b);
                return c0430k;
            case 3:
                AbstractC0009j.m40e0(obj);
                C0015e c0015e = (C0015e) this.f25g;
                InterfaceC0252l interfaceC0252l = (InterfaceC0252l) this.f26h;
                C0060e0 c0060e0M259d2 = c0015e.f46a.m259d();
                if (c0060e0M259d2 != null && AbstractC0175g.m137a(c0060e0M259d2.f150f, interfaceC0252l.mo269a())) {
                    if (interfaceC0252l instanceof C0250j) {
                        C0250j c0250j = (C0250j) interfaceC0252l;
                        c0015e.f61p.f76j = c0250j.f511c;
                        c0015e.m67c(new C0095w(c0250j.f510b));
                    } else if (interfaceC0252l instanceof C0251k) {
                        c0015e.m67c(C0089t.f189a);
                    } else {
                        if (!(interfaceC0252l instanceof C0249i)) {
                            throw new C0337m();
                        }
                        C0249i c0249i = (C0249i) interfaceC0252l;
                        c0015e.m67c(new C0087s(c0249i.f507c, c0249i.f508d));
                    }
                }
                return c0430k;
            case 4:
                AbstractC0009j.m40e0(obj);
                C0019i c0019i = (C0019i) this.f25g;
                c0019i.f75i.f37a.m67c(C0081p.f177a);
                if (!c0019i.f75i.f37a.f54i.m153n(new C0029s((Intent) this.f26h))) {
                    c0019i.m74b(enumC0058d0, "无法打开系统安装器");
                }
                return c0430k;
            case 5:
                AbstractC0009j.m40e0(obj);
                C0019i c0019i2 = (C0019i) this.f25g;
                String message = ((Exception) this.f26h).getMessage();
                if (message == null) {
                    message = "";
                }
                c0019i2.m74b(enumC0058d0, message);
                return c0430k;
            case 6:
                AbstractC0009j.m40e0(obj);
                C0269f c0269f = AbstractC0009j.m63y((SearchMessageUtils) this.f25g).f7f;
                C0108d c0108d2 = ((C0298e) this.f26h).f675b;
                c0269f.m305a(c0108d2.f225f, c0108d2.f220a);
                return c0430k;
            default:
                AbstractC0009j.m40e0(obj);
                try {
                    c0424e2 = AbstractC0009j.m63y((SearchMessageUtils) this.f26h).f8g.m333d();
                    break;
                } catch (Throwable th2) {
                    c0424e2 = new C0424e(th2);
                }
                return new C0425f(c0424e2);
        }
    }

    @Override // p016i0.InterfaceC0161p
    /* JADX INFO: renamed from: k */
    public final Object mo4k(Object obj, Object obj2) throws Throwable {
        InterfaceC0353u interfaceC0353u = (InterfaceC0353u) obj;
        InterfaceC0459d interfaceC0459d = (InterfaceC0459d) obj2;
        switch (this.f24f) {
            case 0:
                return ((C0005f) mo3a(interfaceC0353u, interfaceC0459d)).mo2c(C0430k.f892a);
            case 1:
                return ((C0005f) mo3a(interfaceC0353u, interfaceC0459d)).mo2c(C0430k.f892a);
            case 2:
                C0005f c0005f = (C0005f) mo3a(interfaceC0353u, interfaceC0459d);
                C0430k c0430k = C0430k.f892a;
                c0005f.mo2c(c0430k);
                return c0430k;
            case 3:
                C0005f c0005f2 = (C0005f) mo3a(interfaceC0353u, interfaceC0459d);
                C0430k c0430k2 = C0430k.f892a;
                c0005f2.mo2c(c0430k2);
                return c0430k2;
            case 4:
                C0005f c0005f3 = (C0005f) mo3a(interfaceC0353u, interfaceC0459d);
                C0430k c0430k3 = C0430k.f892a;
                c0005f3.mo2c(c0430k3);
                return c0430k3;
            case 5:
                C0005f c0005f4 = (C0005f) mo3a(interfaceC0353u, interfaceC0459d);
                C0430k c0430k4 = C0430k.f892a;
                c0005f4.mo2c(c0430k4);
                return c0430k4;
            case 6:
                C0005f c0005f5 = (C0005f) mo3a(interfaceC0353u, interfaceC0459d);
                C0430k c0430k5 = C0430k.f892a;
                c0005f5.mo2c(c0430k5);
                return c0430k5;
            default:
                return ((C0005f) mo3a(interfaceC0353u, interfaceC0459d)).mo2c(C0430k.f892a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0005f(SearchMessageUtils searchMessageUtils, InterfaceC0459d interfaceC0459d) {
        super(2, interfaceC0459d);
        this.f24f = 7;
        this.f26h = searchMessageUtils;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0005f(StartupModel startupModel, InterfaceC0459d interfaceC0459d) {
        super(2, interfaceC0459d);
        this.f24f = 1;
        this.f25g = startupModel;
    }
}
