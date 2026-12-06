package p023n;

import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: n.k */
/* JADX INFO: loaded from: classes.dex */
public final class C0251k implements InterfaceC0252l {

    /* JADX INFO: renamed from: a */
    public final String f512a;

    /* JADX INFO: renamed from: b */
    public final Integer f513b;

    public C0251k(String str, Integer num) {
        this.f512a = str;
        this.f513b = num;
    }

    @Override // p023n.InterfaceC0252l
    /* JADX INFO: renamed from: a */
    public final Integer mo269a() {
        return this.f513b;
    }

    @Override // p023n.InterfaceC0252l
    /* JADX INFO: renamed from: b */
    public final String mo270b() {
        return this.f512a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0251k)) {
            return false;
        }
        C0251k c0251k = (C0251k) obj;
        return this.f512a.equals(c0251k.f512a) && AbstractC0175g.m137a(this.f513b, c0251k.f513b);
    }

    public final int hashCode() {
        int iHashCode = this.f512a.hashCode() * 31;
        Integer num = this.f513b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Success(operationId=" + this.f512a + ", sessionId=" + this.f513b + ")";
    }
}
