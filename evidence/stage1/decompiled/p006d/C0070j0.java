package p006d;

/* JADX INFO: renamed from: d.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0070j0 implements InterfaceC0092u0 {

    /* JADX INFO: renamed from: a */
    public final C0094v0 f162a;

    public C0070j0(C0094v0 c0094v0) {
        this.f162a = c0094v0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0070j0) && this.f162a.equals(((C0070j0) obj).f162a);
    }

    public final int hashCode() {
        return this.f162a.hashCode();
    }

    public final String toString() {
        return "AwaitingInstallPermission(target=" + this.f162a + ")";
    }
}
