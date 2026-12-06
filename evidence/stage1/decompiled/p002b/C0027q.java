package p002b;

import p018j0.AbstractC0175g;
import p023n.C0244d;

/* JADX INFO: renamed from: b.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0027q implements InterfaceC0033w {

    /* JADX INFO: renamed from: a */
    public final C0244d f92a;

    public C0027q(C0244d c0244d) {
        c0244d.getClass();
        this.f92a = c0244d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0027q) && AbstractC0175g.m137a(this.f92a, ((C0027q) obj).f92a);
    }

    public final int hashCode() {
        return this.f92a.hashCode();
    }

    public final String toString() {
        return "Completed(result=" + this.f92a + ")";
    }
}
