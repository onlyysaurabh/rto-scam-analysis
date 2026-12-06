package p006d;

import p002b.AbstractC0025o;
import p013g0.C0121j;
import p018j0.AbstractC0175g;
import p030q0.AbstractC0293k;

/* JADX INFO: renamed from: d.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0060e0 {

    /* JADX INFO: renamed from: a */
    public final int f145a;

    /* JADX INFO: renamed from: b */
    public final String f146b;

    /* JADX INFO: renamed from: c */
    public final C0094v0 f147c;

    /* JADX INFO: renamed from: d */
    public final boolean f148d;

    /* JADX INFO: renamed from: e */
    public final long f149e;

    /* JADX INFO: renamed from: f */
    public final Integer f150f;

    /* JADX INFO: renamed from: g */
    public final long f151g;

    /* JADX INFO: renamed from: h */
    public final String f152h;

    public C0060e0(int i2, String str, C0094v0 c0094v0, boolean z2, long j2, Integer num, long j3, String str2) {
        this.f145a = i2;
        this.f146b = str;
        this.f147c = c0094v0;
        this.f148d = z2;
        this.f149e = j2;
        this.f150f = num;
        this.f151g = j3;
        this.f152h = str2;
        if (i2 != 2) {
            C0121j.m112e("不支持的安装任务版本");
            throw null;
        }
        if (AbstractC0293k.m318p0(str)) {
            C0121j.m112e("安装任务 ID 不能为空");
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0060e0 m103a(C0060e0 c0060e0, Integer num) {
        return new C0060e0(c0060e0.f145a, c0060e0.f146b, c0060e0.f147c, c0060e0.f148d, c0060e0.f149e, num, c0060e0.f151g, c0060e0.f152h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0060e0)) {
            return false;
        }
        C0060e0 c0060e0 = (C0060e0) obj;
        return this.f145a == c0060e0.f145a && this.f146b.equals(c0060e0.f146b) && this.f147c.equals(c0060e0.f147c) && this.f148d == c0060e0.f148d && this.f149e == c0060e0.f149e && AbstractC0175g.m137a(this.f150f, c0060e0.f150f) && this.f151g == c0060e0.f151g && AbstractC0175g.m137a(this.f152h, c0060e0.f152h);
    }

    public final int hashCode() {
        int iHashCode = (Long.hashCode(this.f149e) + ((Boolean.hashCode(this.f148d) + ((this.f147c.hashCode() + AbstractC0025o.m83a(this.f146b, Integer.hashCode(this.f145a) * 31, 31)) * 31)) * 31)) * 31;
        Integer num = this.f150f;
        int iHashCode2 = (Long.hashCode(this.f151g) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31;
        String str = this.f152h;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "InstallOperation(schemaVersion=" + this.f145a + ", operationId=" + this.f146b + ", target=" + this.f147c + ", baselineInstalled=" + this.f148d + ", baselineUpdateTime=" + this.f149e + ", sessionId=" + this.f150f + ", createdAtEpochMillis=" + this.f151g + ", ownerId=" + this.f152h + ")";
    }
}
