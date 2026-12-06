package p035t;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000a.AbstractC0009j;
import p000a.C0008i;
import p003b0.C0038e;
import p014h.C0125c;
import p018j0.AbstractC0175g;
import p030q0.AbstractC0293k;
import p032r0.C0337m;
import p039v.C0423d;
import p039v.C0424e;

/* JADX INFO: renamed from: t.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0382j extends WebViewClient {

    /* JADX INFO: renamed from: c */
    public static final LinkedHashMap f804c;

    /* JADX INFO: renamed from: a */
    public final C0008i f805a;

    /* JADX INFO: renamed from: b */
    public final C0008i f806b;

    static {
        C0423d[] c0423dArr = {new C0423d(".css", "text/css"), new C0423d(".js", "application/javascript"), new C0423d(".json", "application/json"), new C0423d(".png", "image/png"), new C0423d(".jpg", "image/jpeg"), new C0423d(".jpeg", "image/jpeg"), new C0423d(".svg", "image/svg+xml"), new C0423d(".gif", "image/gif"), new C0423d(".webp", "image/webp"), new C0423d(".woff2", "font/woff2"), new C0423d(".woff", "font/woff"), new C0423d(".ttf", "font/ttf")};
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC0009j.m14J(12));
        for (int i2 = 0; i2 < 12; i2++) {
            C0423d c0423d = c0423dArr[i2];
            linkedHashMap.put(c0423d.f878b, c0423d.f879c);
        }
        f804c = linkedHashMap;
    }

    public C0382j(C0008i c0008i, C0008i c0008i2) {
        this.f805a = c0008i;
        this.f806b = c0008i2;
    }

    /* JADX INFO: renamed from: a */
    public static String m444a(String str) {
        Object next;
        String str2;
        Object key;
        Set setEntrySet = f804c.entrySet();
        setEntrySet.getClass();
        Iterator it = setEntrySet.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            key = ((Map.Entry) next).getKey();
            key.getClass();
        } while (!AbstractC0293k.m313k0(str, (String) key));
        Map.Entry entry = (Map.Entry) next;
        return (entry == null || (str2 = (String) entry.getValue()) == null) ? "application/octet-stream" : str2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002c A[EDGE_INSN: B:7:0x002c->B:43:0x00af BREAK  A[LOOP:0: B:33:0x008a->B:80:?]] */
    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Object c0424e;
        String str;
        Object c0381i;
        WebResourceResponse webResourceResponse;
        webView.getClass();
        webResourceRequest.getClass();
        String string = webResourceRequest.getUrl().toString();
        string.getClass();
        boolean zEquals = string.equals("https://appassets.shelltemplate.internal/upgrade-template/index.html");
        C0379g c0379g = C0379g.f801a;
        C0380h c0380h = C0380h.f802a;
        if (zEquals) {
            c0381i = c0380h;
        } else {
            if (!string.startsWith("https://appassets.shelltemplate.internal/")) {
                str = null;
                break;
            }
            try {
                if (string.startsWith("https://appassets.shelltemplate.internal/")) {
                    string = string.substring(41);
                }
                c0424e = URLDecoder.decode(string, StandardCharsets.UTF_8.name());
            } catch (Throwable th) {
                c0424e = new C0424e(th);
            }
            if (c0424e instanceof C0424e) {
                c0424e = null;
            }
            str = (String) c0424e;
            if (str != null && !AbstractC0293k.m318p0(str) && !AbstractC0293k.m313k0(str, ".html") && !AbstractC0293k.m311i0(str, '\\') && !AbstractC0293k.m311i0(str, (char) 0)) {
                List<String> listM320r0 = AbstractC0293k.m320r0(str, new char[]{'/'});
                if (!listM320r0.isEmpty()) {
                    for (String str2 : listM320r0) {
                        if (str2.length() == 0 || str2.equals(".") || str2.equals("..")) {
                            str = null;
                            break;
                        }
                    }
                }
            } else {
                str = null;
                break;
            }
            c0381i = str == null ? c0379g : new C0381i(str);
        }
        if (c0381i.equals(c0380h)) {
            String str3 = (String) ((C0038e) this.f806b.f34c).f104c;
            if (str3 != null) {
                String str4 = AbstractC0293k.m318p0(str3) ? null : str3;
                if (str4 != null) {
                    Charset charset = StandardCharsets.UTF_8;
                    charset.getClass();
                    byte[] bytes = str4.getBytes(charset);
                    bytes.getClass();
                    return new WebResourceResponse("text/html", "utf-8", new ByteArrayInputStream(bytes));
                }
            }
            Map mapSingletonMap = Collections.singletonMap("Cache-Control", "no-store");
            mapSingletonMap.getClass();
            webResourceResponse = new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", mapSingletonMap, new ByteArrayInputStream(new byte[0]));
        } else {
            if (!(c0381i instanceof C0381i)) {
                if (!c0381i.equals(c0379g)) {
                    throw new C0337m();
                }
                Map mapSingletonMap2 = Collections.singletonMap("Cache-Control", "no-store");
                mapSingletonMap2.getClass();
                return new WebResourceResponse("text/plain", "utf-8", 403, "Forbidden", mapSingletonMap2, new ByteArrayInputStream(new byte[0]));
            }
            String str5 = ((C0381i) c0381i).f803a;
            C0125c c0125c = (C0125c) this.f805a.mo0b();
            if (c0125c != null) {
                try {
                    return new WebResourceResponse(m444a(str5), "utf-8", new BufferedInputStream(new FileInputStream(c0125c.m131d(str5)), 65536));
                } catch (IOException unused) {
                    Map mapSingletonMap3 = Collections.singletonMap("Cache-Control", "no-store");
                    mapSingletonMap3.getClass();
                    return new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", mapSingletonMap3, new ByteArrayInputStream(new byte[0]));
                }
            }
            Map mapSingletonMap4 = Collections.singletonMap("Cache-Control", "no-store");
            mapSingletonMap4.getClass();
            webResourceResponse = new WebResourceResponse("text/plain", "utf-8", 404, "Not Found", mapSingletonMap4, new ByteArrayInputStream(new byte[0]));
        }
        return webResourceResponse;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        webView.getClass();
        webResourceRequest.getClass();
        return !AbstractC0175g.m137a(webResourceRequest.getUrl().toString(), "https://appassets.shelltemplate.internal/upgrade-template/index.html");
    }
}
