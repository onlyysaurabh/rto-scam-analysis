package p023n;

/* JADX INFO: renamed from: n.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0244d {

    /* JADX INFO: renamed from: a */
    public final boolean f494a;

    /* JADX INFO: renamed from: b */
    public final boolean f495b;

    public C0244d(boolean z2, boolean z3) {
        this.f494a = z2;
        this.f495b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0244d)) {
            return false;
        }
        C0244d c0244d = (C0244d) obj;
        return this.f494a == c0244d.f494a && this.f495b == c0244d.f495b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f495b) + (Boolean.hashCode(this.f494a) * 31);
    }

    public final String toString() {
        return "CompletionResult(launchAttempted=" + this.f494a + ", launchSucceeded=" + this.f495b + ")";
    }
}
