package p006d;

/* JADX INFO: renamed from: d.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0076m0 implements InterfaceC0092u0 {

    /* JADX INFO: renamed from: a */
    public final C0094v0 f173a;

    public C0076m0(C0094v0 c0094v0) {
        this.f173a = c0094v0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0076m0) && this.f173a.equals(((C0076m0) obj).f173a);
    }

    public final int hashCode() {
        return this.f173a.hashCode();
    }

    public final String toString() {
        return "AwaitingVpnPermission(target=" + this.f173a + ")";
    }
}
