package p006d;

/* JADX INFO: renamed from: d.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0093v implements InterfaceC0054b0 {

    /* JADX INFO: renamed from: a */
    public final C0094v0 f196a;

    public C0093v(C0094v0 c0094v0) {
        this.f196a = c0094v0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0093v) && this.f196a.equals(((C0093v) obj).f196a);
    }

    public final int hashCode() {
        return this.f196a.hashCode();
    }

    public final String toString() {
        return "Start(target=" + this.f196a + ")";
    }
}
