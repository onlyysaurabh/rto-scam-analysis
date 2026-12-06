package p023n;

import p006d.EnumC0058d0;
import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: n.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0249i implements InterfaceC0252l {

    /* JADX INFO: renamed from: a */
    public final String f505a;

    /* JADX INFO: renamed from: b */
    public final Integer f506b;

    /* JADX INFO: renamed from: c */
    public final EnumC0058d0 f507c;

    /* JADX INFO: renamed from: d */
    public final String f508d;

    public C0249i(String str, Integer num, EnumC0058d0 enumC0058d0, String str2) {
        this.f505a = str;
        this.f506b = num;
        this.f507c = enumC0058d0;
        this.f508d = str2;
    }

    @Override // p023n.InterfaceC0252l
    /* JADX INFO: renamed from: a */
    public final Integer mo269a() {
        return this.f506b;
    }

    @Override // p023n.InterfaceC0252l
    /* JADX INFO: renamed from: b */
    public final String mo270b() {
        return this.f505a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0249i)) {
            return false;
        }
        C0249i c0249i = (C0249i) obj;
        return this.f505a.equals(c0249i.f505a) && AbstractC0175g.m137a(this.f506b, c0249i.f506b) && this.f507c == c0249i.f507c && this.f508d.equals(c0249i.f508d);
    }

    public final int hashCode() {
        int iHashCode = this.f505a.hashCode() * 31;
        Integer num = this.f506b;
        return this.f508d.hashCode() + ((this.f507c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "Failure(operationId=" + this.f505a + ", sessionId=" + this.f506b + ", reason=" + this.f507c + ", message=" + this.f508d + ")";
    }
}
