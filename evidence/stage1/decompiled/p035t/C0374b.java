package p035t;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import java.util.List;
import net.cobalt.note.app.AudioProvider;
import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: t.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0374b extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0375c f793a;

    public C0374b(C0375c c0375c) {
        this.f793a = c0375c;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageCommitVisible(WebView webView, String str) {
        AudioProvider audioProvider;
        C0375c c0375c = this.f793a;
        if (c0375c.f796c || (audioProvider = c0375c.f795b) == null) {
            return;
        }
        audioProvider.m274a("页面首帧可见");
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        AudioProvider audioProvider;
        C0375c c0375c = this.f793a;
        if (c0375c.f796c || (audioProvider = c0375c.f795b) == null) {
            return;
        }
        audioProvider.m274a("onPageFinished");
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        C0375c c0375c = this.f793a;
        c0375c.f796c = false;
        AudioProvider audioProvider = c0375c.f795b;
        if (audioProvider != null) {
            Log.i("WebUrlActivity", "onPageStarted，距页面创建 " + (SystemClock.elapsedRealtime() - audioProvider.f530a) + "ms");
            audioProvider.f534e = false;
            LinearLayout linearLayout = audioProvider.f533d;
            if (linearLayout == null) {
                AbstractC0175g.m139c("errorView");
                throw null;
            }
            linearLayout.setVisibility(8);
            LinearLayout linearLayout2 = audioProvider.f532c;
            if (linearLayout2 == null) {
                AbstractC0175g.m139c("loadingView");
                throw null;
            }
            linearLayout2.animate().cancel();
            LinearLayout linearLayout3 = audioProvider.f532c;
            if (linearLayout3 == null) {
                AbstractC0175g.m139c("loadingView");
                throw null;
            }
            linearLayout3.setAlpha(1.0f);
            LinearLayout linearLayout4 = audioProvider.f532c;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(0);
            } else {
                AbstractC0175g.m139c("loadingView");
                throw null;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        CharSequence description;
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        C0375c c0375c = this.f793a;
        c0375c.f796c = true;
        AudioProvider audioProvider = c0375c.f795b;
        if (audioProvider != null) {
            String string = (webResourceError == null || (description = webResourceError.getDescription()) == null) ? null : description.toString();
            if (string == null) {
                string = "";
            }
            audioProvider.f534e = true;
            Log.w("WebUrlActivity", "远程页面加载失败（" + (SystemClock.elapsedRealtime() - audioProvider.f530a) + "ms）：" + string);
            LinearLayout linearLayout = audioProvider.f532c;
            if (linearLayout == null) {
                AbstractC0175g.m139c("loadingView");
                throw null;
            }
            linearLayout.animate().cancel();
            LinearLayout linearLayout2 = audioProvider.f532c;
            if (linearLayout2 == null) {
                AbstractC0175g.m139c("loadingView");
                throw null;
            }
            linearLayout2.setVisibility(8);
            LinearLayout linearLayout3 = audioProvider.f533d;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            } else {
                AbstractC0175g.m139c("errorView");
                throw null;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        webView.getClass();
        webResourceRequest.getClass();
        List list = AbstractC0373a.f792a;
        String string = webResourceRequest.getUrl().toString();
        string.getClass();
        return !AbstractC0373a.m443a(string);
    }
}
