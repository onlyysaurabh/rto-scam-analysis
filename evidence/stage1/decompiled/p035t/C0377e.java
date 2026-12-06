package p035t;

import android.util.Log;
import android.webkit.JavascriptInterface;
import org.json.JSONObject;
import p000a.C0002c;
import p030q0.AbstractC0293k;
import p039v.C0424e;
import p039v.C0425f;
import p039v.C0430k;

/* JADX INFO: renamed from: t.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0377e {

    /* JADX INFO: renamed from: a */
    public final C0002c f799a;

    public C0377e(C0002c c0002c) {
        this.f799a = c0002c;
    }

    @JavascriptInterface
    public final void postMessage(String str) {
        Object c0424e;
        Object c0424e2;
        String string;
        str.getClass();
        try {
            c0424e = new JSONObject(str);
        } catch (Throwable th) {
            c0424e = new C0424e(th);
        }
        Throwable thM486a = C0425f.m486a(c0424e);
        if (thM486a != null) {
            try {
                Log.w("ShellWebViewChannel", "解析 WebView 消息失败", thM486a);
            } catch (Throwable unused) {
            }
        }
        C0376d c0376d = null;
        if (c0424e instanceof C0424e) {
            c0424e = null;
        }
        JSONObject jSONObject = (JSONObject) c0424e;
        if (jSONObject != null) {
            if (jSONObject.isNull("type")) {
                string = "";
            } else {
                String strOptString = jSONObject.optString("type");
                strOptString.getClass();
                string = AbstractC0293k.m322t0(strOptString).toString();
            }
            if (string.length() == 0) {
                try {
                    Log.w("ShellWebViewChannel", "忽略没有 type 的 WebView 消息");
                } catch (Throwable unused2) {
                }
            } else {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("payload");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                c0376d = new C0376d(string, jSONObjectOptJSONObject);
            }
        }
        if (c0376d == null) {
            return;
        }
        try {
            this.f799a.mo1l(c0376d);
            c0424e2 = C0430k.f892a;
        } catch (Throwable th2) {
            c0424e2 = new C0424e(th2);
        }
        Throwable thM486a2 = C0425f.m486a(c0424e2);
        if (thM486a2 != null) {
            try {
                Log.w("ShellWebViewChannel", "处理 WebView 消息失败", thM486a2);
            } catch (Throwable unused3) {
            }
        }
    }
}
