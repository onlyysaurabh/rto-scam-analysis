package p002b;

import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: b.p */
/* JADX INFO: loaded from: classes.dex */
public final class C0026p {

    /* JADX INFO: renamed from: a */
    public final String f88a;

    /* JADX INFO: renamed from: b */
    public final String f89b;

    /* JADX INFO: renamed from: c */
    public final String f90c;

    /* JADX INFO: renamed from: d */
    public final boolean f91d;

    public C0026p(String str, String str2, String str3, boolean z2) {
        str2.getClass();
        this.f88a = str;
        this.f89b = str2;
        this.f90c = str3;
        this.f91d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0026p)) {
            return false;
        }
        C0026p c0026p = (C0026p) obj;
        return this.f88a.equals(c0026p.f88a) && AbstractC0175g.m137a(this.f89b, c0026p.f89b) && this.f90c.equals(c0026p.f90c) && this.f91d == c0026p.f91d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f91d) + AbstractC0025o.m83a(this.f90c, AbstractC0025o.m83a(this.f89b, this.f88a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "InstallPresentation(stateCode=" + this.f88a + ", reasonCode=" + this.f89b + ", message=" + this.f90c + ", busy=" + this.f91d + ")";
    }
}
