package net.cobalt.note.app;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import p000a.AbstractC0009j;
import p013g0.C0121j;
import p014h.ViewOnClickListenerC0126d;
import p017j.RunnableC0168a;
import p018j0.AbstractC0175g;
import p029q.C0280a;
import p030q0.AbstractC0293k;
import p035t.AbstractC0373a;
import p035t.C0375c;

/* JADX INFO: loaded from: classes.dex */
public final class AudioProvider extends Activity {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f529f = 0;

    /* JADX INFO: renamed from: a */
    public final long f530a = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: b */
    public C0375c f531b;

    /* JADX INFO: renamed from: c */
    public LinearLayout f532c;

    /* JADX INFO: renamed from: d */
    public LinearLayout f533d;

    /* JADX INFO: renamed from: e */
    public boolean f534e;

    /* JADX INFO: renamed from: a */
    public final void m274a(String str) {
        if (this.f534e) {
            return;
        }
        this.f534e = true;
        Log.i("WebUrlActivity", str + "，距页面创建 " + (SystemClock.elapsedRealtime() - this.f530a) + "ms");
        LinearLayout linearLayout = this.f532c;
        if (linearLayout != null) {
            AbstractC0009j.m60v(linearLayout);
        } else {
            AbstractC0175g.m139c("loadingView");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        C0375c c0375c = this.f531b;
        if (c0375c != null) {
            WebView webView = c0375c.f794a;
            if (webView.canGoBack()) {
                webView.goBack();
                return;
            }
        }
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("net.cobalt.note.app.extra.WEB_URL");
        String string = stringExtra != null ? AbstractC0293k.m322t0(stringExtra).toString() : null;
        if (string == null) {
            string = "";
        }
        if (!AbstractC0373a.m443a(string)) {
            Log.w("WebUrlActivity", "远程页面地址无效：".concat(string));
            finish();
            return;
        }
        long longExtra = getIntent().getLongExtra("net.cobalt.note.app.extra.LAUNCHED_AT", 0L);
        Long lValueOf = Long.valueOf(longExtra);
        if (longExtra <= 0) {
            lValueOf = null;
        }
        long j2 = this.f530a;
        if (lValueOf != null) {
            Log.i("WebUrlActivity", "网页页创建，距路由页创建 " + (j2 - lValueOf.longValue()) + "ms");
        }
        AbstractC0009j.m43g(this);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(-15788246);
        FrameLayout frameLayout2 = new FrameLayout(this);
        this.f532c = AbstractC0009j.m13I(this);
        LinearLayout linearLayoutM51m = AbstractC0009j.m51m(this, 24, 2);
        linearLayoutM51m.setGravity(17);
        linearLayoutM51m.setBackgroundColor(-15788246);
        linearLayoutM51m.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        AbstractC0009j.m31a(linearLayoutM51m, AbstractC0009j.m38d0(this, "网页加载失败，请检查网络后重试", 15.0f, -7035976, 24), 0, 6);
        C0280a c0280aM62x = AbstractC0009j.m62x(this, "重新加载", 6);
        c0280aM62x.setOnClickListener(new ViewOnClickListenerC0126d(2, this));
        AbstractC0009j.m31a(linearLayoutM51m, c0280aM62x, 20, 4);
        linearLayoutM51m.setVisibility(8);
        this.f533d = linearLayoutM51m;
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        View view = this.f532c;
        if (view == null) {
            AbstractC0175g.m139c("loadingView");
            throw null;
        }
        frameLayout.addView(view);
        View view2 = this.f533d;
        if (view2 == null) {
            AbstractC0175g.m139c("errorView");
            throw null;
        }
        frameLayout.addView(view2);
        setContentView(frameLayout);
        AbstractC0009j.m41f(frameLayout);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C0375c c0375c = new C0375c(this);
        Log.i("WebUrlActivity", "WebView 创建耗时 " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
        c0375c.f795b = this;
        this.f531b = c0375c;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        WebView webView = c0375c.f794a;
        frameLayout2.addView(webView, layoutParams);
        String string2 = AbstractC0293k.m322t0(string).toString();
        if (!AbstractC0373a.m443a(string2)) {
            C0121j.m112e("远程页面地址必须是 http(s)");
            return;
        }
        webView.loadUrl(string2);
        Log.i("WebUrlActivity", "loadUrl 已发出，距页面创建 " + (SystemClock.elapsedRealtime() - j2) + "ms");
        webView.post(new RunnableC0168a(this, 0));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        C0375c c0375c = this.f531b;
        if (c0375c != null) {
            c0375c.f795b = null;
            WebView webView = c0375c.f794a;
            webView.stopLoading();
            webView.removeAllViews();
            webView.destroy();
        }
        this.f531b = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        AbstractC0009j.m43g(this);
    }
}
