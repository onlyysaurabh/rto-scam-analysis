package p006d;

import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: d.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0086r0 implements InterfaceC0092u0 {

    /* JADX INFO: renamed from: a */
    public final C0094v0 f184a;

    /* JADX INFO: renamed from: b */
    public final int f185b;

    public C0086r0(C0094v0 c0094v0, int i2) {
        c0094v0.getClass();
        this.f184a = c0094v0;
        this.f185b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0086r0)) {
            return false;
        }
        C0086r0 c0086r0 = (C0086r0) obj;
        return AbstractC0175g.m137a(this.f184a, c0086r0.f184a) && this.f185b == c0086r0.f185b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f185b) + (this.f184a.hashCode() * 31);
    }

    public final String toString() {
        return "StartingInstaller(target=" + this.f184a + ", restartAttempts=" + this.f185b + ")";
    }
}
