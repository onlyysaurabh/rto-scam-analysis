package p012g;

import p002b.AbstractC0025o;
import p013g0.C0121j;
import p030q0.AbstractC0293k;

/* JADX INFO: renamed from: g.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0111a {

    /* JADX INFO: renamed from: a */
    public final String f232a;

    /* JADX INFO: renamed from: b */
    public final String f233b;

    /* JADX INFO: renamed from: c */
    public final String f234c;

    public C0111a(String str, String str2, String str3) {
        this.f232a = str;
        this.f233b = str2;
        this.f234c = str3;
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            C0121j.m112e("统计接口必须是 http 或 https URL");
            throw null;
        }
        if (str.length() <= 7 || AbstractC0293k.m318p0(str2) || AbstractC0293k.m318p0(str3)) {
            C0121j.m112e("统计配置不能为空");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0111a)) {
            return false;
        }
        C0111a c0111a = (C0111a) obj;
        return this.f232a.equals(c0111a.f232a) && this.f233b.equals(c0111a.f233b) && this.f234c.equals(c0111a.f234c);
    }

    public final int hashCode() {
        return this.f234c.hashCode() + AbstractC0025o.m83a(this.f233b, this.f232a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "StatsConfig(apiUrl=" + this.f232a + ", jobId=" + this.f233b + ", jobName=" + this.f234c + ")";
    }
}
