package p004c;

/* JADX INFO: renamed from: c.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0042b {

    /* JADX INFO: renamed from: a */
    public final boolean f111a;

    /* JADX INFO: renamed from: b */
    public final boolean f112b;

    public C0042b(boolean z2, boolean z3) {
        this.f111a = z2;
        this.f112b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0042b)) {
            return false;
        }
        C0042b c0042b = (C0042b) obj;
        return this.f111a == c0042b.f111a && this.f112b == c0042b.f112b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f112b) + (Boolean.hashCode(this.f111a) * 31);
    }

    public final String toString() {
        return "LaunchFacts(childInstalled=" + this.f111a + ", accessibilityEnabled=" + this.f112b + ")";
    }
}
