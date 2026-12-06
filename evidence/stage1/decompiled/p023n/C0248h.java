package p023n;

import android.os.Build;
import java.util.Locale;
import java.util.Set;
import p030q0.AbstractC0293k;
import p040w.AbstractC0449r;

/* JADX INFO: renamed from: n.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0248h {

    /* JADX INFO: renamed from: a */
    public static final Set f504a = AbstractC0449r.m500e("xiaomi", "redmi", "poco");

    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX INFO: renamed from: a */
    public static EnumC0247g m268a() {
        String str = Build.MANUFACTURER;
        if (str == null) {
            str = "";
        }
        String str2 = Build.BRAND;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = Build.FINGERPRINT;
        String str4 = str3 != null ? str3 : "";
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = str2.toLowerCase(locale);
        lowerCase2.getClass();
        String lowerCase3 = str4.toLowerCase(locale);
        lowerCase3.getClass();
        Set<String> set = f504a;
        if (set == null || !set.isEmpty()) {
            for (String str5 : set) {
                if (AbstractC0293k.m312j0(lowerCase, str5) || AbstractC0293k.m312j0(lowerCase2, str5)) {
                }
            }
            if (!AbstractC0293k.m312j0(lowerCase3, "miui")) {
                return EnumC0247g.f502b;
            }
        } else if (!AbstractC0293k.m312j0(lowerCase3, "miui")) {
            return EnumC0247g.f502b;
        }
        return EnumC0247g.f503c;
    }
}
