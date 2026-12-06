package p035t;

/* JADX INFO: renamed from: t.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0381i {

    /* JADX INFO: renamed from: a */
    public final String f803a;

    public C0381i(String str) {
        this.f803a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0381i) && this.f803a.equals(((C0381i) obj).f803a);
    }

    public final int hashCode() {
        return this.f803a.hashCode();
    }

    public final String toString() {
        return "File(relativePath=" + this.f803a + ")";
    }
}
