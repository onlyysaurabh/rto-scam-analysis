package p027p;

import p002b.AbstractC0025o;

/* JADX INFO: renamed from: p.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0270g {

    /* JADX INFO: renamed from: a */
    public final String f632a;

    /* JADX INFO: renamed from: b */
    public final String f633b;

    /* JADX INFO: renamed from: c */
    public final String f634c;

    public C0270g(String str, String str2, String str3) {
        this.f632a = str;
        this.f633b = str2;
        this.f634c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0270g)) {
            return false;
        }
        C0270g c0270g = (C0270g) obj;
        return this.f632a.equals(c0270g.f632a) && this.f633b.equals(c0270g.f633b) && this.f634c.equals(c0270g.f634c);
    }

    public final int hashCode() {
        return this.f634c.hashCode() + AbstractC0025o.m83a(this.f633b, this.f632a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "StatsStoredConfig(apiUrl=" + this.f632a + ", jobId=" + this.f633b + ", jobName=" + this.f634c + ")";
    }
}
