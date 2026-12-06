package p006d;

/* JADX INFO: renamed from: d.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0088s0 implements InterfaceC0092u0 {

    /* JADX INFO: renamed from: a */
    public final C0094v0 f188a;

    public C0088s0(C0094v0 c0094v0) {
        this.f188a = c0094v0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0088s0) && this.f188a.equals(((C0088s0) obj).f188a);
    }

    public final int hashCode() {
        return this.f188a.hashCode();
    }

    public final String toString() {
        return "Succeeded(target=" + this.f188a + ")";
    }
}
