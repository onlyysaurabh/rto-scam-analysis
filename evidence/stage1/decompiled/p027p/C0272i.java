package p027p;

import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: p.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0272i {

    /* JADX INFO: renamed from: a */
    public final Integer f636a;

    public C0272i(Integer num) {
        this.f636a = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0272i) && AbstractC0175g.m137a(this.f636a, ((C0272i) obj).f636a);
    }

    public final int hashCode() {
        Integer num = this.f636a;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        return "Retryable(statusCode=" + this.f636a + ")";
    }
}
