package p014h;

import java.util.Comparator;
import java.util.Locale;
import p019l.C0229a;
import p030q0.AbstractC0293k;
import p040w.AbstractC0449r;

/* JADX INFO: renamed from: h.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0131i implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f271a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Comparator f272b;

    public /* synthetic */ C0131i(Comparator comparator, int i2) {
        this.f271a = i2;
        this.f272b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f271a) {
            case 0:
                int iCompare = ((C0130h) this.f272b).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                String strSubstring = ((C0229a) obj).f461a;
                int iLastIndexOf = strSubstring.lastIndexOf(46, AbstractC0293k.m314l0(strSubstring));
                if (iLastIndexOf >= 0 && iLastIndexOf < strSubstring.length() - 1) {
                    strSubstring = strSubstring.substring(iLastIndexOf + 1);
                }
                Locale locale = Locale.ROOT;
                String lowerCase = strSubstring.toLowerCase(locale);
                lowerCase.getClass();
                String strSubstring2 = ((C0229a) obj2).f461a;
                int iLastIndexOf2 = strSubstring2.lastIndexOf(46, AbstractC0293k.m314l0(strSubstring2));
                if (iLastIndexOf2 >= 0 && iLastIndexOf2 < strSubstring2.length() - 1) {
                    strSubstring2 = strSubstring2.substring(iLastIndexOf2 + 1);
                }
                String lowerCase2 = strSubstring2.toLowerCase(locale);
                lowerCase2.getClass();
                return AbstractC0449r.m497b(lowerCase, lowerCase2);
            case 1:
                int iCompare2 = ((C0131i) this.f272b).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : AbstractC0449r.m497b(((C0229a) obj).f461a, ((C0229a) obj2).f461a);
            default:
                int iCompare3 = ((C0130h) this.f272b).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : AbstractC0449r.m497b(Boolean.valueOf(((C0229a) obj2).f463c), Boolean.valueOf(((C0229a) obj).f463c));
        }
    }
}
