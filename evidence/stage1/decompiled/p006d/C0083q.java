package p006d;

/* JADX INFO: renamed from: d.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0083q implements InterfaceC0054b0 {

    /* JADX INFO: renamed from: a */
    public final boolean f181a;

    public C0083q(boolean z2) {
        this.f181a = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0083q) && this.f181a == ((C0083q) obj).f181a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (Boolean.hashCode(this.f181a) * 31);
    }

    public final String toString() {
        return "InstallPermissionChecked(granted=" + this.f181a + ", promptIfMissing=true)";
    }
}
