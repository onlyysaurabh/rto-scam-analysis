package p006d;

import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: d.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0072k0 implements InterfaceC0092u0 {

    /* JADX INFO: renamed from: a */
    public final C0094v0 f164a;

    /* JADX INFO: renamed from: b */
    public final Integer f165b;

    /* JADX INFO: renamed from: c */
    public final int f166c;

    /* JADX INFO: renamed from: d */
    public final int f167d;

    public C0072k0(C0094v0 c0094v0, Integer num, int i2, int i3) {
        c0094v0.getClass();
        this.f164a = c0094v0;
        this.f165b = num;
        this.f166c = i2;
        this.f167d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0072k0)) {
            return false;
        }
        C0072k0 c0072k0 = (C0072k0) obj;
        return AbstractC0175g.m137a(this.f164a, c0072k0.f164a) && AbstractC0175g.m137a(this.f165b, c0072k0.f165b) && this.f166c == c0072k0.f166c && this.f167d == c0072k0.f167d;
    }

    public final int hashCode() {
        int iHashCode = this.f164a.hashCode() * 31;
        Integer num = this.f165b;
        return Integer.hashCode(this.f167d) + ((Integer.hashCode(this.f166c) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "AwaitingResult(target=" + this.f164a + ", sessionId=" + this.f165b + ", verificationAttempts=" + this.f166c + ", restartAttempts=" + this.f167d + ")";
    }
}
