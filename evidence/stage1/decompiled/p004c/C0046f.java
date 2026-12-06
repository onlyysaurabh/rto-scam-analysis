package p004c;

import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: c.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0046f implements InterfaceC0047g {

    /* JADX INFO: renamed from: a */
    public final String f116a;

    public C0046f(String str) {
        str.getClass();
        this.f116a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0046f) && AbstractC0175g.m137a(this.f116a, ((C0046f) obj).f116a);
    }

    public final int hashCode() {
        return this.f116a.hashCode();
    }

    public final String toString() {
        return "ShowWebPage(url=" + this.f116a + ")";
    }
}
