package p002b;

import android.content.Intent;
import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: b.u */
/* JADX INFO: loaded from: classes.dex */
public final class C0031u implements InterfaceC0033w {

    /* JADX INFO: renamed from: a */
    public final Intent f96a;

    public C0031u(Intent intent) {
        intent.getClass();
        this.f96a = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0031u) && AbstractC0175g.m137a(this.f96a, ((C0031u) obj).f96a);
    }

    public final int hashCode() {
        return this.f96a.hashCode();
    }

    public final String toString() {
        return "RequestUserAction(intent=" + this.f96a + ")";
    }
}
