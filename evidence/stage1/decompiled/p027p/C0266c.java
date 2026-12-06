package p027p;

import p002b.AbstractC0025o;

/* JADX INFO: renamed from: p.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0266c {

    /* JADX INFO: renamed from: a */
    public final String f617a;

    /* JADX INFO: renamed from: b */
    public final String f618b;

    /* JADX INFO: renamed from: c */
    public final String f619c;

    /* JADX INFO: renamed from: d */
    public final String f620d;

    /* JADX INFO: renamed from: e */
    public final boolean f621e;

    /* JADX INFO: renamed from: f */
    public final int f622f;

    /* JADX INFO: renamed from: g */
    public final int f623g;

    public C0266c(String str, String str2, String str3, String str4, boolean z2, int i2, int i3) {
        this.f617a = str;
        this.f618b = str2;
        this.f619c = str3;
        this.f620d = str4;
        this.f621e = z2;
        this.f622f = i2;
        this.f623g = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0266c)) {
            return false;
        }
        C0266c c0266c = (C0266c) obj;
        return this.f617a.equals(c0266c.f617a) && this.f618b.equals(c0266c.f618b) && this.f619c.equals(c0266c.f619c) && this.f620d.equals(c0266c.f620d) && this.f621e == c0266c.f621e && this.f622f == c0266c.f622f && this.f623g == c0266c.f623g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f623g) + ((Integer.hashCode(this.f622f) + ((Boolean.hashCode(this.f621e) + AbstractC0025o.m83a(this.f620d, AbstractC0025o.m83a(this.f619c, AbstractC0025o.m83a(this.f618b, this.f617a.hashCode() * 31, 31), 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        return "StatsDebugSnapshot(apiUrl=" + this.f617a + ", jobId=" + this.f618b + ", jobName=" + this.f619c + ", deviceId=" + this.f620d + ", shellOpenedReported=" + this.f621e + ", pendingCount=" + this.f622f + ", failedCount=" + this.f623g + ")";
    }
}
