package p006d;

/* JADX INFO: renamed from: d.z */
/* JADX INFO: loaded from: classes.dex */
public final class C0099z implements InterfaceC0054b0 {

    /* JADX INFO: renamed from: a */
    public final boolean f206a;

    public C0099z(boolean z2) {
        this.f206a = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0099z) && this.f206a == ((C0099z) obj).f206a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f206a);
    }

    public final String toString() {
        return "VpnChecked(permissionIntentRequired=" + this.f206a + ")";
    }
}
