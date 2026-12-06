package p006d;

/* JADX INFO: renamed from: d.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0064g0 {

    /* JADX INFO: renamed from: a */
    public final C0060e0 f156a;

    public C0064g0(C0060e0 c0060e0) {
        this.f156a = c0060e0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0064g0) && this.f156a.equals(((C0064g0) obj).f156a);
    }

    public final int hashCode() {
        return this.f156a.hashCode();
    }

    public final String toString() {
        return "CompleteSilently(operation=" + this.f156a + ")";
    }
}
