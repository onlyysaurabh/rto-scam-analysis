package p010f;

/* JADX INFO: renamed from: f.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0105a {

    /* JADX INFO: renamed from: a */
    public final boolean f212a;

    public C0105a(boolean z2) {
        this.f212a = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0105a) && this.f212a == ((C0105a) obj).f212a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f212a);
    }

    public final String toString() {
        return "InstallPolicy(spoofStore=" + this.f212a + ")";
    }
}
