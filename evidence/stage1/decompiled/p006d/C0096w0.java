package p006d;

import java.util.List;
import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: d.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0096w0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0092u0 f202a;

    /* JADX INFO: renamed from: b */
    public final List f203b;

    public C0096w0(InterfaceC0092u0 interfaceC0092u0, List list) {
        interfaceC0092u0.getClass();
        list.getClass();
        this.f202a = interfaceC0092u0;
        this.f203b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0096w0)) {
            return false;
        }
        C0096w0 c0096w0 = (C0096w0) obj;
        return AbstractC0175g.m137a(this.f202a, c0096w0.f202a) && AbstractC0175g.m137a(this.f203b, c0096w0.f203b);
    }

    public final int hashCode() {
        return this.f203b.hashCode() + (this.f202a.hashCode() * 31);
    }

    public final String toString() {
        return "InstallTransition(state=" + this.f202a + ", effects=" + this.f203b + ")";
    }
}
