package p027p;

import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: p.h */
/* JADX INFO: loaded from: classes.dex */
public final class C0271h {

    /* JADX INFO: renamed from: a */
    public final Integer f635a;

    public C0271h(Integer num) {
        this.f635a = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0271h) && AbstractC0175g.m137a(this.f635a, ((C0271h) obj).f635a);
    }

    public final int hashCode() {
        Integer num = this.f635a;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        return "PermanentFailure(statusCode=" + this.f635a + ")";
    }
}
