package p014h;

/* JADX INFO: renamed from: h.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0129g {

    /* JADX INFO: renamed from: a */
    public final String f267a;

    /* JADX INFO: renamed from: b */
    public final int f268b;

    /* JADX INFO: renamed from: c */
    public final int f269c;

    public C0129g(String str, int i2, int i3) {
        this.f267a = str;
        this.f268b = i2;
        this.f269c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0129g)) {
            return false;
        }
        C0129g c0129g = (C0129g) obj;
        return this.f267a.equals(c0129g.f267a) && this.f268b == c0129g.f268b && this.f269c == c0129g.f269c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f269c) + ((Integer.hashCode(this.f268b) + (this.f267a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "StateTone(label=" + this.f267a + ", textColor=" + this.f268b + ", containerColor=" + this.f269c + ")";
    }
}
