package p014h;

import java.util.Comparator;
import p019l.C0229a;
import p040w.AbstractC0449r;

/* JADX INFO: renamed from: h.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0130h implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f270a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i2;
        switch (this.f270a) {
            case 0:
                C0229a c0229a = (C0229a) obj;
                c0229a.getClass();
                boolean z2 = c0229a.f463c;
                int i3 = 2;
                if (c0229a.f462b && z2) {
                    i2 = 0;
                } else {
                    i2 = !z2 ? 1 : 2;
                }
                Integer numValueOf = Integer.valueOf(i2);
                C0229a c0229a2 = (C0229a) obj2;
                c0229a2.getClass();
                boolean z3 = c0229a2.f463c;
                if (c0229a2.f462b && z3) {
                    i3 = 0;
                } else if (!z3) {
                    i3 = 1;
                }
                return AbstractC0449r.m497b(numValueOf, Integer.valueOf(i3));
            default:
                return AbstractC0449r.m497b(Boolean.valueOf(((C0229a) obj2).f462b), Boolean.valueOf(((C0229a) obj).f462b));
        }
    }
}
