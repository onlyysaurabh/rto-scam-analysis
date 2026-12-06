package p027p;

import p002b.AbstractC0025o;

/* JADX INFO: renamed from: p.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0268e {

    /* JADX INFO: renamed from: a */
    public final String f625a;

    /* JADX INFO: renamed from: b */
    public final String f626b;

    /* JADX INFO: renamed from: c */
    public final String f627c;

    public C0268e(String str, String str2, String str3) {
        this.f625a = str;
        this.f626b = str2;
        this.f627c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0268e)) {
            return false;
        }
        C0268e c0268e = (C0268e) obj;
        return this.f625a.equals(c0268e.f625a) && this.f626b.equals(c0268e.f626b) && this.f627c.equals(c0268e.f627c);
    }

    public final int hashCode() {
        return this.f627c.hashCode() + AbstractC0025o.m83a(this.f626b, this.f625a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "StoredStatsEvent(eventId=" + this.f625a + ", apiUrl=" + this.f626b + ", body=" + this.f627c + ")";
    }
}
