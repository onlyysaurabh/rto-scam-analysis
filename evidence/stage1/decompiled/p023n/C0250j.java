package p023n;

import android.content.Intent;
import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: n.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0250j implements InterfaceC0252l {

    /* JADX INFO: renamed from: a */
    public final String f509a;

    /* JADX INFO: renamed from: b */
    public final Integer f510b;

    /* JADX INFO: renamed from: c */
    public final Intent f511c;

    public C0250j(String str, Integer num, Intent intent) {
        this.f509a = str;
        this.f510b = num;
        this.f511c = intent;
    }

    @Override // p023n.InterfaceC0252l
    /* JADX INFO: renamed from: a */
    public final Integer mo269a() {
        return this.f510b;
    }

    @Override // p023n.InterfaceC0252l
    /* JADX INFO: renamed from: b */
    public final String mo270b() {
        return this.f509a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0250j)) {
            return false;
        }
        C0250j c0250j = (C0250j) obj;
        return this.f509a.equals(c0250j.f509a) && AbstractC0175g.m137a(this.f510b, c0250j.f510b) && this.f511c.equals(c0250j.f511c);
    }

    public final int hashCode() {
        int iHashCode = this.f509a.hashCode() * 31;
        Integer num = this.f510b;
        return this.f511c.hashCode() + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        return "PendingUserAction(operationId=" + this.f509a + ", sessionId=" + this.f510b + ", confirmIntent=" + this.f511c + ")";
    }
}
