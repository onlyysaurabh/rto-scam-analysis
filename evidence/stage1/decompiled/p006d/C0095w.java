package p006d;

import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: d.w */
/* JADX INFO: loaded from: classes.dex */
public final class C0095w implements InterfaceC0054b0 {

    /* JADX INFO: renamed from: a */
    public final Integer f201a;

    public C0095w(Integer num) {
        this.f201a = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0095w) && AbstractC0175g.m137a(this.f201a, ((C0095w) obj).f201a);
    }

    public final int hashCode() {
        Integer num = this.f201a;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        return "UserActionRequired(sessionId=" + this.f201a + ")";
    }
}
