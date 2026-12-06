package p002b;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.VpnService;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.internal.C0198d;
import net.cobalt.note.app.UploadModel;
import net.cobalt.note.app.WidgetFragment;
import p000a.C0000a;
import p004c.C0049i;
import p006d.C0052a0;
import p006d.C0055c;
import p006d.C0057d;
import p006d.C0059e;
import p006d.C0060e0;
import p006d.C0061f;
import p006d.C0063g;
import p006d.C0065h;
import p006d.C0067i;
import p006d.C0069j;
import p006d.C0070j0;
import p006d.C0071k;
import p006d.C0072k0;
import p006d.C0073l;
import p006d.C0074l0;
import p006d.C0075m;
import p006d.C0076m0;
import p006d.C0077n;
import p006d.C0078n0;
import p006d.C0080o0;
import p006d.C0082p0;
import p006d.C0083q;
import p006d.C0084q0;
import p006d.C0086r0;
import p006d.C0087s;
import p006d.C0088s0;
import p006d.C0090t0;
import p006d.C0094v0;
import p006d.C0099z;
import p006d.EnumC0058d0;
import p006d.InterfaceC0079o;
import p006d.InterfaceC0092u0;
import p010f.EnumC0109e;
import p014h.C0125c;
import p018j0.AbstractC0175g;
import p023n.C0246f;
import p023n.C0248h;
import p023n.C0254n;
import p030q0.AbstractC0293k;
import p032r0.AbstractC0359x;
import p032r0.C0319f1;
import p032r0.C0337m;

/* JADX INFO: renamed from: b.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0019i {

    /* JADX INFO: renamed from: a */
    public final Context f67a;

    /* JADX INFO: renamed from: b */
    public final C0246f f68b;

    /* JADX INFO: renamed from: c */
    public final C0125c f69c;

    /* JADX INFO: renamed from: d */
    public final C0254n f70d;

    /* JADX INFO: renamed from: e */
    public final C0049i f71e;

    /* JADX INFO: renamed from: f */
    public final C0248h f72f;

    /* JADX INFO: renamed from: g */
    public final ExecutorService f73g;

    /* JADX INFO: renamed from: h */
    public final C0198d f74h;

    /* JADX INFO: renamed from: i */
    public final C0012b f75i;

    /* JADX INFO: renamed from: j */
    public Intent f76j;

    public C0019i(Context context, C0246f c0246f, C0125c c0125c, C0254n c0254n, C0049i c0049i, C0248h c0248h, ExecutorService executorService, C0198d c0198d, C0012b c0012b) {
        c0246f.getClass();
        c0125c.getClass();
        c0254n.getClass();
        c0049i.getClass();
        c0248h.getClass();
        this.f67a = context;
        this.f68b = c0246f;
        this.f69c = c0125c;
        this.f70d = c0254n;
        this.f71e = c0049i;
        this.f72f = c0248h;
        this.f73g = executorService;
        this.f74h = c0198d;
        this.f75i = c0012b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [z.d] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX INFO: renamed from: a */
    public final void m73a(List list) {
        Intent intentPrepare;
        C0094v0 c0094v0;
        String string;
        EnumC0058d0 enumC0058d0 = EnumC0058d0.USER_ACTION_FAILED;
        EnumC0109e enumC0109e = EnumC0109e.OFF;
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC0079o interfaceC0079o = (InterfaceC0079o) it.next();
            boolean z2 = false;
            z2 = false;
            z2 = false;
            ?? r5 = 0;
            if (AbstractC0175g.m137a(interfaceC0079o, C0057d.f129a)) {
                if (((EnumC0109e) ((C0000a) this.f69c.f257b).mo0b()) != enumC0109e) {
                    this.f69c.getClass();
                    UploadModel uploadModel = UploadModel.f596f;
                    if (!UploadModel.f597g) {
                        C0125c c0125c = this.f69c;
                        Context context = this.f67a;
                        if (((EnumC0109e) ((C0000a) c0125c.f257b).mo0b()) != enumC0109e) {
                            intentPrepare = VpnService.prepare(context);
                        }
                        if (r5 != 0) {
                            r5 = intentPrepare;
                            z2 = true;
                        }
                    }
                }
                r5 = intentPrepare;
                this.f75i.f37a.m67c(new C0099z(z2));
            } else if (AbstractC0175g.m137a(interfaceC0079o, C0067i.f159a)) {
                Intent intentPrepare2 = ((EnumC0109e) ((C0000a) this.f69c.f257b).mo0b()) != enumC0109e ? VpnService.prepare(this.f67a) : null;
                C0012b c0012b = this.f75i;
                if (intentPrepare2 == null) {
                    c0012b.f37a.m67c(new C0052a0(true));
                } else if (!c0012b.f37a.f54i.m153n(new C0032v(intentPrepare2))) {
                    m74b(EnumC0058d0.VPN_REQUEST_FAILED, "无法请求 VPN 授权");
                }
            } else if (AbstractC0175g.m137a(interfaceC0079o, C0073l.f168a)) {
                C0015e c0015e = this.f75i.f37a;
                InterfaceC0092u0 interfaceC0092u0 = (InterfaceC0092u0) c0015e.f53h.m164g();
                if (AbstractC0175g.m137a(interfaceC0092u0, C0084q0.f182a)) {
                    c0094v0 = null;
                } else if (interfaceC0092u0 instanceof C0070j0) {
                    c0094v0 = ((C0070j0) interfaceC0092u0).f162a;
                } else if (interfaceC0092u0 instanceof C0072k0) {
                    c0094v0 = ((C0072k0) interfaceC0092u0).f164a;
                } else if (interfaceC0092u0 instanceof C0074l0) {
                    c0094v0 = ((C0074l0) interfaceC0092u0).f169a;
                } else if (interfaceC0092u0 instanceof C0076m0) {
                    c0094v0 = ((C0076m0) interfaceC0092u0).f173a;
                } else if (interfaceC0092u0 instanceof C0078n0) {
                    c0094v0 = ((C0078n0) interfaceC0092u0).f175a;
                } else if (interfaceC0092u0 instanceof C0080o0) {
                    c0094v0 = ((C0080o0) interfaceC0092u0).f176a;
                } else if (interfaceC0092u0 instanceof C0082p0) {
                    c0094v0 = ((C0082p0) interfaceC0092u0).f178a;
                } else if (interfaceC0092u0 instanceof C0086r0) {
                    c0094v0 = ((C0086r0) interfaceC0092u0).f184a;
                } else if (interfaceC0092u0 instanceof C0088s0) {
                    c0094v0 = ((C0088s0) interfaceC0092u0).f188a;
                } else {
                    if (!(interfaceC0092u0 instanceof C0090t0)) {
                        throw new C0337m();
                    }
                    c0094v0 = ((C0090t0) interfaceC0092u0).f190a;
                }
                if (c0094v0 == null) {
                    C0060e0 c0060e0M259d = c0015e.f46a.m259d();
                    c0094v0 = c0060e0M259d != null ? c0060e0M259d.f147c : null;
                }
                if (c0094v0 != null) {
                    C0125c c0125c2 = this.f69c;
                    Context context2 = this.f67a;
                    String str = c0094v0.f197a;
                    c0125c2.getClass();
                    EnumC0109e enumC0109e2 = (EnumC0109e) ((C0000a) c0125c2.f257b).mo0b();
                    if (enumC0109e2 != enumC0109e) {
                        Context applicationContext = context2.getApplicationContext();
                        applicationContext.getClass();
                        SharedPreferences sharedPreferences = applicationContext.getApplicationContext().getSharedPreferences("shell_vpn_protected_package", 0);
                        String str2 = enumC0109e2.f230b;
                        sharedPreferences.edit().putString("mode", str2).apply();
                        Intent intent = new Intent(applicationContext, (Class<?>) UploadModel.class);
                        intent.putExtra("net.cobalt.note.app.vpn.MODE", str2);
                        if (str != null && (string = AbstractC0293k.m322t0(str).toString()) != null) {
                            String str3 = string.length() > 0 ? string : null;
                            if (str3 != null) {
                                String string2 = AbstractC0293k.m322t0(str3).toString();
                                if (string2.length() != 0) {
                                    sharedPreferences.edit().putString("package_name", string2).apply();
                                }
                                intent.putExtra("net.cobalt.note.app.vpn.PROTECTED_PACKAGE_NAME", str3);
                            }
                        }
                        applicationContext.startService(intent);
                    }
                }
            } else if (AbstractC0175g.m137a(interfaceC0079o, C0075m.f172a)) {
                C0125c c0125c3 = this.f69c;
                Context context3 = this.f67a;
                c0125c3.getClass();
                C0125c.m127e(context3);
            } else if (interfaceC0079o instanceof C0055c) {
                this.f75i.f37a.m67c(new C0083q(Build.VERSION.SDK_INT < 26 || this.f67a.getPackageManager().canRequestPackageInstalls()));
            } else if (AbstractC0175g.m137a(interfaceC0079o, C0063g.f155a)) {
                int i2 = WidgetFragment.f603d;
                if (!this.f75i.f37a.f54i.m153n(new C0030t(new Intent(this.f67a, (Class<?>) WidgetFragment.class)))) {
                    m74b(EnumC0058d0.INSTALL_PERMISSION_FAILED, "无法打开未知来源授权页面");
                }
            } else if (AbstractC0175g.m137a(interfaceC0079o, C0071k.f163a)) {
                C0060e0 c0060e0M259d2 = this.f68b.m259d();
                if (c0060e0M259d2 == null) {
                    m74b(EnumC0058d0.CONFIG_MISSING, "缺少安装任务");
                } else {
                    this.f73g.submit(new RunnableC0017g(this, c0060e0M259d2, z2 ? 1 : 0));
                }
            } else if (AbstractC0175g.m137a(interfaceC0079o, C0065h.f157a)) {
                Intent intent2 = this.f76j;
                if (intent2 == null) {
                    m74b(enumC0058d0, "缺少系统安装确认页面");
                } else {
                    this.f76j = null;
                    intent2.addFlags(67108864);
                    if (!this.f75i.f37a.f54i.m153n(new C0031u(intent2))) {
                        m74b(enumC0058d0, "无法打开系统安装确认页面");
                    }
                }
            } else if (AbstractC0175g.m137a(interfaceC0079o, C0077n.f174a)) {
                C0015e.m65a(this.f75i.f37a);
            } else if (AbstractC0175g.m137a(interfaceC0079o, C0069j.f161a)) {
                C0015e c0015e2 = this.f75i.f37a;
                C0319f1 c0319f1 = c0015e2.f55j;
                if (c0319f1 != null) {
                    c0319f1.mo430k(null);
                }
                c0015e2.f55j = AbstractC0359x.m405i(c0015e2.f52g, new C0013c(c0015e2, r5, z2 ? 1 : 0), 3);
            } else if (AbstractC0175g.m137a(interfaceC0079o, C0061f.f153a)) {
                this.f75i.f37a.m66b(null);
            } else {
                if (!AbstractC0175g.m137a(interfaceC0079o, C0059e.f144a)) {
                    throw new C0337m();
                }
                this.f68b.m258a();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m74b(EnumC0058d0 enumC0058d0, String str) throws IllegalAccessException, InvocationTargetException {
        this.f75i.f37a.m67c(new C0087s(enumC0058d0, str));
    }
}
