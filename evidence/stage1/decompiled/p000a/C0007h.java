package p000a;

import p004c.C0042b;
import p006d.C0060e0;
import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: a.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0007h {

    /* JADX INFO: renamed from: a */
    public final C0060e0 f30a;

    /* JADX INFO: renamed from: b */
    public final boolean f31b;

    /* JADX INFO: renamed from: c */
    public final C0042b f32c;

    public C0007h(C0060e0 c0060e0, boolean z2, C0042b c0042b) {
        this.f30a = c0060e0;
        this.f31b = z2;
        this.f32c = c0042b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0007h)) {
            return false;
        }
        C0007h c0007h = (C0007h) obj;
        return AbstractC0175g.m137a(this.f30a, c0007h.f30a) && this.f31b == c0007h.f31b && AbstractC0175g.m137a(this.f32c, c0007h.f32c);
    }

    public final int hashCode() {
        C0060e0 c0060e0 = this.f30a;
        int iHashCode = (Boolean.hashCode(this.f31b) + ((c0060e0 == null ? 0 : c0060e0.hashCode()) * 31)) * 31;
        C0042b c0042b = this.f32c;
        return iHashCode + (c0042b != null ? c0042b.hashCode() : 0);
    }

    public final String toString() {
        return "RouteSnapshot(pendingOperation=" + this.f30a + ", pendingInstalled=" + this.f31b + ", facts=" + this.f32c + ")";
    }
}
