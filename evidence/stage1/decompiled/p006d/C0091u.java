package p006d;

/* JADX INFO: renamed from: d.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0091u implements InterfaceC0054b0 {

    /* JADX INFO: renamed from: a */
    public final int f195a;

    public C0091u(int i2) {
        this.f195a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0091u) && this.f195a == ((C0091u) obj).f195a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f195a);
    }

    public final String toString() {
        return "SessionCreated(sessionId=" + this.f195a + ")";
    }
}
