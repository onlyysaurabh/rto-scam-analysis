package net.cobalt.note.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import kotlinx.coroutines.flow.C0193l;
import kotlinx.coroutines.internal.C0198d;
import kotlinx.coroutines.scheduling.ExecutorC0219d;
import org.json.JSONException;
import org.json.JSONObject;
import p000a.AbstractC0009j;
import p000a.C0001b;
import p000a.C0002c;
import p000a.C0008i;
import p001a0.EnumC0010a;
import p002b.C0013c;
import p002b.C0018h;
import p002b.C0024n;
import p002b.C0026p;
import p003b0.AbstractC0035b;
import p003b0.C0038e;
import p004c.C0042b;
import p004c.C0043c;
import p004c.C0044d;
import p004c.C0045e;
import p004c.C0046f;
import p004c.C0049i;
import p004c.EnumC0041a;
import p004c.InterfaceC0047g;
import p006d.C0060e0;
import p006d.C0088s0;
import p010f.C0108d;
import p013g0.C0121j;
import p014h.C0137o;
import p014h.C0138p;
import p014h.C0142t;
import p015i.C0143a;
import p015i.C0144b;
import p015i.C0145c;
import p018j0.AbstractC0175g;
import p021m.C0239a;
import p031r.C0298e;
import p032r0.AbstractC0315e0;
import p032r0.AbstractC0359x;
import p032r0.C0322g1;
import p032r0.C0337m;
import p035t.C0377e;
import p035t.C0378f;
import p039v.C0430k;
import p040w.AbstractC0449r;
import p042z.InterfaceC0459d;

/* JADX INFO: loaded from: classes.dex */
public final class SearchMessageUtils extends Activity {

    /* JADX INFO: renamed from: m */
    public static final /* synthetic */ int f558m = 0;

    /* JADX INFO: renamed from: a */
    public final C0198d f559a = AbstractC0359x.m397a(AbstractC0449r.m498c(new C0322g1(), C0239a.f480d));

    /* JADX INFO: renamed from: b */
    public final C0143a f560b = new C0143a();

    /* JADX INFO: renamed from: c */
    public final C0049i f561c = new C0049i();

    /* JADX INFO: renamed from: d */
    public final C0378f f562d = new C0378f();

    /* JADX INFO: renamed from: e */
    public final C0377e f563e = new C0377e(new C0002c(2, this));

    /* JADX INFO: renamed from: f */
    public final C0024n f564f = new C0024n(this, new C0018h(1, this, SearchMessageUtils.class, "onInstallStateChanged", "onInstallStateChanged(Lcom/shell/template/core/install/InstallState;)V", 3), new C0144b(0, this, SearchMessageUtils.class, "onInstallationReady", "onInstallationReady()V"), new C0018h(1, this, SearchMessageUtils.class, "onInstallCompleted", "onInstallCompleted(Lcom/shell/template/app/install/InstallUiCommand$Completed;)V", 4));

    /* JADX INFO: renamed from: g */
    public C0038e f565g;

    /* JADX INFO: renamed from: h */
    public C0298e f566h;

    /* JADX INFO: renamed from: i */
    public boolean f567i;

    /* JADX INFO: renamed from: j */
    public boolean f568j;

    /* JADX INFO: renamed from: k */
    public C0026p f569k;

    /* JADX INFO: renamed from: l */
    public LinearLayout f570l;

    /* JADX WARN: Code duplicated, block: B:61:0x00e4 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ec A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0112 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0116 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x011e A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0129 A[Catch: all -> 0x0035, TRY_ENTER, TryCatch #0 {all -> 0x0035, blocks: (B:13:0x0030, B:54:0x00c7, B:56:0x00cf, B:59:0x00d6, B:61:0x00e4, B:62:0x00e8, B:64:0x00ec, B:65:0x0112, B:67:0x0116, B:68:0x011e, B:72:0x0129, B:73:0x012e, B:20:0x0043, B:40:0x0096, B:42:0x009a, B:44:0x00a0, B:46:0x00a8, B:50:0x00b1, B:36:0x007e), top: B:79:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: a */
    public static final Object m284a(SearchMessageUtils searchMessageUtils, AbstractC0035b abstractC0035b) throws Throwable {
        C0145c c0145c;
        C0298e c0298e;
        C0001b c0001bM63y;
        C0108d c0108d;
        C0001b c0001b;
        C0108d c0108d2;
        C0042b c0042b;
        InterfaceC0047g interfaceC0047gM101j;
        C0024n c0024n = searchMessageUtils.f564f;
        if (abstractC0035b instanceof C0145c) {
            c0145c = (C0145c) abstractC0035b;
            int i2 = c0145c.f309i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0145c.f309i = i2 - Integer.MIN_VALUE;
            } else {
                c0145c = new C0145c(searchMessageUtils, abstractC0035b);
            }
        } else {
            c0145c = new C0145c(searchMessageUtils, abstractC0035b);
        }
        Object objM410n = c0145c.f307g;
        int i3 = c0145c.f309i;
        InterfaceC0459d interfaceC0459d = null;
        C0430k c0430k = C0430k.f892a;
        EnumC0010a enumC0010a = EnumC0010a.f35b;
        try {
            if (i3 == 0) {
                AbstractC0009j.m40e0(objM410n);
                if (!searchMessageUtils.isFinishing() && !searchMessageUtils.isDestroyed() && (c0298e = searchMessageUtils.f566h) != null) {
                    C0108d c0108d3 = c0298e.f675b;
                    c0001bM63y = AbstractC0009j.m63y(searchMessageUtils);
                    if (!(((C0193l) c0024n.m76a().f59n.f257b).m164g() instanceof C0088s0) && !searchMessageUtils.f568j) {
                        searchMessageUtils.f568j = true;
                        ExecutorC0219d executorC0219d = AbstractC0315e0.f707b;
                        C0142t c0142t = new C0142t(c0001bM63y, interfaceC0459d, 1);
                        c0145c.f305e = c0108d3;
                        c0145c.f306f = c0001bM63y;
                        c0145c.f309i = 1;
                        Object objM410n2 = AbstractC0359x.m410n(executorC0219d, c0142t, c0145c);
                        if (objM410n2 != enumC0010a) {
                            c0108d = c0108d3;
                            objM410n = objM410n2;
                        }
                        return enumC0010a;
                    }
                }
                return c0430k;
            }
            if (i3 == 1) {
                c0001bM63y = c0145c.f306f;
                c0108d = c0145c.f305e;
                AbstractC0009j.m40e0(objM410n);
            } else {
                if (i3 != 2) {
                    C0121j.m108a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c0001b = c0145c.f306f;
                c0108d2 = c0145c.f305e;
                AbstractC0009j.m40e0(objM410n);
            }
            c0042b = (C0042b) objM410n;
            if (!searchMessageUtils.isFinishing() && !searchMessageUtils.isDestroyed()) {
                interfaceC0047gM101j = c0001b.f6e.m101j(searchMessageUtils, c0108d2, c0042b);
                if (interfaceC0047gM101j.equals(C0044d.f114a)) {
                    searchMessageUtils.finish();
                } else if (interfaceC0047gM101j instanceof C0046f) {
                    String str = ((C0046f) interfaceC0047gM101j).f116a;
                    str.getClass();
                    Intent intentPutExtra = new Intent(searchMessageUtils, (Class<?>) AudioProvider.class).putExtra("net.cobalt.note.app.extra.WEB_URL", str).putExtra("net.cobalt.note.app.extra.LAUNCHED_AT", 0L);
                    intentPutExtra.getClass();
                    searchMessageUtils.startActivity(intentPutExtra);
                    searchMessageUtils.finish();
                } else if (interfaceC0047gM101j instanceof C0043c) {
                    searchMessageUtils.m286c(((C0043c) interfaceC0047gM101j).f113a);
                } else if (!interfaceC0047gM101j.equals(C0045e.f115a)) {
                    throw new C0337m();
                }
                searchMessageUtils.f568j = false;
                return c0430k;
            }
            searchMessageUtils.f568j = false;
            return c0430k;
            C0060e0 c0060e0 = (C0060e0) objM410n;
            if (AbstractC0175g.m137a(c0060e0 != null ? c0060e0.f147c.f197a : null, c0108d.f220a) && c0024n.m77b()) {
                searchMessageUtils.f568j = false;
                return c0430k;
            }
            ExecutorC0219d executorC0219d2 = AbstractC0315e0.f707b;
            C0137o c0137o = new C0137o(c0001bM63y, searchMessageUtils, c0108d, (InterfaceC0459d) null);
            c0145c.f305e = c0108d;
            c0145c.f306f = c0001bM63y;
            c0145c.f309i = 2;
            objM410n = AbstractC0359x.m410n(executorC0219d2, c0137o, c0145c);
            if (objM410n != enumC0010a) {
                c0001b = c0001bM63y;
                c0108d2 = c0108d;
                c0042b = (C0042b) objM410n;
                if (!searchMessageUtils.isFinishing()) {
                    interfaceC0047gM101j = c0001b.f6e.m101j(searchMessageUtils, c0108d2, c0042b);
                    if (interfaceC0047gM101j.equals(C0044d.f114a)) {
                        searchMessageUtils.finish();
                    } else if (interfaceC0047gM101j instanceof C0046f) {
                        String str2 = ((C0046f) interfaceC0047gM101j).f116a;
                        str2.getClass();
                        Intent intentPutExtra2 = new Intent(searchMessageUtils, (Class<?>) AudioProvider.class).putExtra("net.cobalt.note.app.extra.WEB_URL", str2).putExtra("net.cobalt.note.app.extra.LAUNCHED_AT", 0L);
                        intentPutExtra2.getClass();
                        searchMessageUtils.startActivity(intentPutExtra2);
                        searchMessageUtils.finish();
                    } else if (interfaceC0047gM101j instanceof C0043c) {
                        searchMessageUtils.m286c(((C0043c) interfaceC0047gM101j).f113a);
                    } else if (!interfaceC0047gM101j.equals(C0045e.f115a)) {
                        throw new C0337m();
                    }
                    searchMessageUtils.f568j = false;
                    return c0430k;
                }
                searchMessageUtils.f568j = false;
                return c0430k;
            }
            return enumC0010a;
        } catch (Throwable th) {
            searchMessageUtils.f568j = false;
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m285b(C0026p c0026p) throws JSONException {
        if (!this.f567i) {
            this.f569k = c0026p;
            return;
        }
        C0038e c0038e = this.f565g;
        if (c0038e != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", c0026p.f88a);
            jSONObject.put("reason", c0026p.f89b);
            jSONObject.put("message", c0026p.f90c);
            WebView webView = (WebView) c0038e.f103b;
            ((C0377e) c0038e.f102a).getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", "install.state");
            jSONObject2.put("payload", jSONObject);
            webView.evaluateJavascript("window.ShellWebChannel&&window.ShellWebChannel.receive(" + jSONObject2 + ");", null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m286c(EnumC0041a enumC0041a) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        Log.w("UpgradeActivity", "子包启动失败：" + enumC0041a.name());
        Toast.makeText(this, AbstractC0009j.m5A(enumC0041a), 1).show();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        this.f564f.m78c(i2, i3);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            AbstractC0009j.m43g(this);
            FrameLayout frameLayout = new FrameLayout(this);
            frameLayout.setBackgroundColor(-15788246);
            FrameLayout frameLayout2 = new FrameLayout(this);
            this.f570l = AbstractC0009j.m13I(this);
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            LinearLayout linearLayout = this.f570l;
            InterfaceC0459d interfaceC0459d = null;
            if (linearLayout == null) {
                AbstractC0175g.m139c("loadingView");
                throw null;
            }
            frameLayout.addView(linearLayout);
            setContentView(frameLayout);
            AbstractC0009j.m41f(frameLayout);
            C0038e c0038e = new C0038e(this, this.f563e, new C0008i(4, this));
            this.f565g = c0038e;
            frameLayout2.addView((WebView) c0038e.f103b, new FrameLayout.LayoutParams(-1, -1));
            AbstractC0359x.m405i(this.f559a, new C0138p(this, interfaceC0459d, 4), 3);
        } catch (RuntimeException e2) {
            Log.w("UpgradeActivity", "初始化升级页面失败", e2);
            Toast.makeText(this, "页面加载失败，请检查母包资源是否完整", 1).show();
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        AbstractC0359x.m398b(this.f559a);
        this.f564f.m79d();
        C0038e c0038e = this.f565g;
        if (c0038e != null) {
            c0038e.f104c = null;
            WebView webView = (WebView) c0038e.f103b;
            webView.removeJavascriptInterface("ShellNativeBridge");
            webView.stopLoading();
            webView.removeAllViews();
            webView.destroy();
        }
        this.f565g = null;
        this.f566h = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        AbstractC0009j.m43g(this);
        this.f564f.m80e();
        AbstractC0359x.m405i(this.f559a, new C0013c(this, null, 2), 3);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        this.f564f.m81f();
    }

    @Override // android.app.Activity
    public final void onStop() {
        C0024n c0024n = this.f564f;
        c0024n.m76a().f57l = false;
        C0198d c0198d = c0024n.f86f;
        if (c0198d != null) {
            AbstractC0359x.m398b(c0198d);
        }
        c0024n.f86f = null;
        super.onStop();
    }
}
