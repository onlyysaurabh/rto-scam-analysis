package p027p;

import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: p.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0264a {

    /* JADX INFO: renamed from: a */
    public final String f611a;

    /* JADX INFO: renamed from: b */
    public final Integer f612b;

    /* JADX INFO: renamed from: c */
    public final EnumC0265b f613c;

    public C0264a(String str, Integer num, EnumC0265b enumC0265b) {
        this.f611a = str;
        this.f612b = num;
        this.f613c = enumC0265b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0264a)) {
            return false;
        }
        C0264a c0264a = (C0264a) obj;
        return this.f611a.equals(c0264a.f611a) && AbstractC0175g.m137a(this.f612b, c0264a.f612b) && this.f613c == c0264a.f613c;
    }

    public final int hashCode() {
        int iHashCode = this.f611a.hashCode() * 31;
        Integer num = this.f612b;
        return this.f613c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        return "DrainEventResult(eventId=" + this.f611a + ", statusCode=" + this.f612b + ", outcome=" + this.f613c + ")";
    }
}
