package p002b;

import android.content.Intent;

/* JADX INFO: renamed from: b.v */
/* JADX INFO: loaded from: classes.dex */
public final class C0032v implements InterfaceC0033w {

    /* JADX INFO: renamed from: a */
    public final Intent f97a;

    public C0032v(Intent intent) {
        this.f97a = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0032v) && this.f97a.equals(((C0032v) obj).f97a);
    }

    public final int hashCode() {
        return this.f97a.hashCode();
    }

    public final String toString() {
        return "RequestVpnPermission(intent=" + this.f97a + ")";
    }
}
