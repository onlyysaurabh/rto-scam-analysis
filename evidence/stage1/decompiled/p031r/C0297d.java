package p031r;

import java.util.Collections;
import java.util.Set;
import org.json.JSONObject;
import p030q0.AbstractC0293k;
import p040w.AbstractC0449r;

/* JADX INFO: renamed from: r.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0297d {

    /* JADX INFO: renamed from: a */
    public static final Set f669a = AbstractC0449r.m500e("childPackageName", "childLauncherActivity", "vpn", "install", "launch", "stats");

    /* JADX INFO: renamed from: b */
    public static final Set f670b;

    /* JADX INFO: renamed from: c */
    public static final Set f671c;

    /* JADX INFO: renamed from: d */
    public static final Set f672d;

    /* JADX INFO: renamed from: e */
    public static final Set f673e;

    static {
        Set setSingleton = Collections.singleton("mode");
        setSingleton.getClass();
        f670b = setSingleton;
        Set setSingleton2 = Collections.singleton("spoofStore");
        setSingleton2.getClass();
        f671c = setSingleton2;
        f672d = AbstractC0449r.m500e("mode", "webUrl");
        f673e = AbstractC0449r.m500e("apiUrl", "jobId", "jobName");
    }

    /* JADX INFO: renamed from: a */
    public static String m329a(String str, JSONObject jSONObject) {
        if (!jSONObject.isNull(str)) {
            String strOptString = jSONObject.optString(str);
            strOptString.getClass();
            String string = AbstractC0293k.m322t0(strOptString).toString();
            if (string.length() != 0) {
                return string;
            }
        }
        return null;
    }
}
