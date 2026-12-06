package p006d;

import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: d.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0082p0 implements InterfaceC0092u0 {

    /* JADX INFO: renamed from: a */
    public final C0094v0 f178a;

    /* JADX INFO: renamed from: b */
    public final EnumC0058d0 f179b;

    /* JADX INFO: renamed from: c */
    public final String f180c;

    public C0082p0(C0094v0 c0094v0, EnumC0058d0 enumC0058d0, String str) {
        this.f178a = c0094v0;
        this.f179b = enumC0058d0;
        this.f180c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0082p0)) {
            return false;
        }
        C0082p0 c0082p0 = (C0082p0) obj;
        return AbstractC0175g.m137a(this.f178a, c0082p0.f178a) && this.f179b == c0082p0.f179b && this.f180c.equals(c0082p0.f180c);
    }

    public final int hashCode() {
        C0094v0 c0094v0 = this.f178a;
        return this.f180c.hashCode() + ((this.f179b.hashCode() + ((c0094v0 == null ? 0 : c0094v0.hashCode()) * 31)) * 31);
    }

    public final String toString() {
        return "Failed(target=" + this.f178a + ", reason=" + this.f179b + ", message=" + this.f180c + ")";
    }
}
