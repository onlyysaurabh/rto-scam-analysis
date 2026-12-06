package p006d;

/* JADX INFO: renamed from: d.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0078n0 implements InterfaceC0092u0 {

    /* JADX INFO: renamed from: a */
    public final C0094v0 f175a;

    public C0078n0(C0094v0 c0094v0) {
        this.f175a = c0094v0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0078n0) && this.f175a.equals(((C0078n0) obj).f175a);
    }

    public final int hashCode() {
        return this.f175a.hashCode();
    }

    public final String toString() {
        return "CheckingInstallPermission(target=" + this.f175a + ")";
    }
}
