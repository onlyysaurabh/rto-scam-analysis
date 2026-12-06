package p006d;

/* JADX INFO: renamed from: d.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0080o0 implements InterfaceC0092u0 {

    /* JADX INFO: renamed from: a */
    public final C0094v0 f176a;

    public C0080o0(C0094v0 c0094v0) {
        this.f176a = c0094v0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0080o0) && this.f176a.equals(((C0080o0) obj).f176a);
    }

    public final int hashCode() {
        return this.f176a.hashCode();
    }

    public final String toString() {
        return "CheckingVpn(target=" + this.f176a + ")";
    }
}
