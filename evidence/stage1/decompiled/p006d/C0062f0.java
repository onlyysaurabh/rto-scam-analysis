package p006d;

/* JADX INFO: renamed from: d.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0062f0 {

    /* JADX INFO: renamed from: a */
    public final C0060e0 f154a;

    public C0062f0(C0060e0 c0060e0) {
        this.f154a = c0060e0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0062f0) && this.f154a.equals(((C0062f0) obj).f154a);
    }

    public final int hashCode() {
        return this.f154a.hashCode();
    }

    public final String toString() {
        return "AbandonStale(operation=" + this.f154a + ")";
    }
}
