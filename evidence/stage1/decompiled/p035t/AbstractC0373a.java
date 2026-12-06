package p035t;

import java.util.List;
import java.util.Locale;
import p030q0.AbstractC0293k;
import p040w.AbstractC0439h;

/* JADX INFO: renamed from: t.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0373a {

    /* JADX INFO: renamed from: a */
    public static final List f792a = AbstractC0439h.m494i0("http://", "https://");

    /* JADX INFO: renamed from: a */
    public static boolean m443a(String str) {
        str.getClass();
        String lowerCase = AbstractC0293k.m322t0(str).toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        List<String> list = f792a;
        if (list != null && list.isEmpty()) {
            return false;
        }
        for (String str2 : list) {
            str2.getClass();
            if (lowerCase.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }
}
