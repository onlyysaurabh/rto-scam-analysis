package p006d;

/* JADX INFO: renamed from: d.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0052a0 implements InterfaceC0054b0 {

    /* JADX INFO: renamed from: a */
    public final boolean f124a;

    public C0052a0(boolean z2) {
        this.f124a = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0052a0) && this.f124a == ((C0052a0) obj).f124a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f124a);
    }

    public final String toString() {
        return "VpnPermissionResult(granted=" + this.f124a + ")";
    }
}
