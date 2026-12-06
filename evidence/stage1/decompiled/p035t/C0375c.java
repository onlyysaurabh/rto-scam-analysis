package p035t;

import android.os.Build;
import android.webkit.WebSettings;
import android.webkit.WebView;
import net.cobalt.note.app.AudioProvider;

/* JADX INFO: renamed from: t.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0375c {

    /* JADX INFO: renamed from: a */
    public final WebView f794a;

    /* JADX INFO: renamed from: b */
    public AudioProvider f795b;

    /* JADX INFO: renamed from: c */
    public boolean f796c;

    public C0375c(AudioProvider audioProvider) {
        WebView webView = new WebView(audioProvider);
        this.f794a = webView;
        WebView.setWebContentsDebuggingEnabled(false);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setBlockNetworkLoads(false);
        settings.setMixedContentMode(1);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setSupportMultipleWindows(false);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(true);
        settings.setCacheMode(-1);
        if (Build.VERSION.SDK_INT >= 26) {
            settings.setSafeBrowsingEnabled(true);
        }
        webView.setVerticalScrollBarEnabled(true);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setOverScrollMode(2);
        webView.setBackgroundColor(-15788246);
        webView.setWebViewClient(new C0374b(this));
    }
}
