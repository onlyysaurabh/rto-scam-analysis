package p006d;

import p002b.AbstractC0025o;
import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: d.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0090t0 implements InterfaceC0092u0 {

    /* JADX INFO: renamed from: a */
    public final C0094v0 f190a;

    /* JADX INFO: renamed from: b */
    public final Integer f191b;

    /* JADX INFO: renamed from: c */
    public final EnumC0058d0 f192c;

    /* JADX INFO: renamed from: d */
    public final String f193d;

    /* JADX INFO: renamed from: e */
    public final int f194e;

    public C0090t0(C0094v0 c0094v0, Integer num, EnumC0058d0 enumC0058d0, String str, int i2) {
        c0094v0.getClass();
        this.f190a = c0094v0;
        this.f191b = num;
        this.f192c = enumC0058d0;
        this.f193d = str;
        this.f194e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0090t0)) {
            return false;
        }
        C0090t0 c0090t0 = (C0090t0) obj;
        return AbstractC0175g.m137a(this.f190a, c0090t0.f190a) && AbstractC0175g.m137a(this.f191b, c0090t0.f191b) && this.f192c == c0090t0.f192c && this.f193d.equals(c0090t0.f193d) && this.f194e == c0090t0.f194e;
    }

    public final int hashCode() {
        int iHashCode = this.f190a.hashCode() * 31;
        Integer num = this.f191b;
        return Integer.hashCode(this.f194e) + AbstractC0025o.m83a(this.f193d, (this.f192c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31, 31);
    }

    public final String toString() {
        return "VerifyingFailure(target=" + this.f190a + ", sessionId=" + this.f191b + ", reason=" + this.f192c + ", message=" + this.f193d + ", verificationAttempts=" + this.f194e + ")";
    }
}
