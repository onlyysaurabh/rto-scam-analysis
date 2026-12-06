package p006d;

import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: d.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0074l0 implements InterfaceC0092u0 {

    /* JADX INFO: renamed from: a */
    public final C0094v0 f169a;

    /* JADX INFO: renamed from: b */
    public final Integer f170b;

    /* JADX INFO: renamed from: c */
    public final int f171c;

    public C0074l0(C0094v0 c0094v0, Integer num, int i2) {
        c0094v0.getClass();
        this.f169a = c0094v0;
        this.f170b = num;
        this.f171c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0074l0)) {
            return false;
        }
        C0074l0 c0074l0 = (C0074l0) obj;
        return AbstractC0175g.m137a(this.f169a, c0074l0.f169a) && AbstractC0175g.m137a(this.f170b, c0074l0.f170b) && this.f171c == c0074l0.f171c;
    }

    public final int hashCode() {
        int iHashCode = this.f169a.hashCode() * 31;
        Integer num = this.f170b;
        return Integer.hashCode(this.f171c) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        return "AwaitingUserAction(target=" + this.f169a + ", sessionId=" + this.f170b + ", restartAttempts=" + this.f171c + ")";
    }
}
