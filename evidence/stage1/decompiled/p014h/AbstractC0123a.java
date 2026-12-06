package p014h;

import java.util.regex.Pattern;
import p018j0.C0178j;
import p030q0.AbstractC0293k;

/* JADX INFO: renamed from: h.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0123a {

    /* JADX INFO: renamed from: a */
    public static final C0178j f255a = new C0178j("[\\\\/:*?\"<>|\\s]+");

    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    /* JADX INFO: renamed from: a */
    public static String m119a(String str, String str2, Long l2) {
        String string = str2 != null ? AbstractC0293k.m322t0(str2).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            if (l2 == null) {
                string = "debug";
            } else {
                if (l2.longValue() <= 0) {
                    l2 = null;
                }
                if (l2 == null || (string = l2.toString()) == null) {
                    string = "debug";
                }
            }
        }
        String str3 = str + "-" + string;
        C0178j c0178j = f255a;
        c0178j.getClass();
        String strReplaceAll = ((Pattern) c0178j.f325c).matcher(str3).replaceAll("_");
        strReplaceAll.getClass();
        char[] cArr = {'_'};
        int length = strReplaceAll.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length) {
            char cCharAt = strReplaceAll.charAt(!z2 ? i2 : length);
            int i3 = 0;
            while (true) {
                if (i3 >= 1) {
                    i3 = -1;
                    break;
                }
                if (cCharAt == cArr[i3]) {
                    break;
                }
                i3++;
            }
            boolean z3 = i3 >= 0;
            if (z2) {
                if (!z3) {
                    break;
                }
                length--;
            } else if (z3) {
                i2++;
            } else {
                z2 = true;
            }
        }
        String string2 = strReplaceAll.subSequence(i2, length + 1).toString();
        if (string2.length() == 0) {
            string2 = "child";
        }
        return string2.concat(".apk");
    }
}
