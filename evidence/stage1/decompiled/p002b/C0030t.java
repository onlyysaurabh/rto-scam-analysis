package p002b;

import android.content.Intent;

/* JADX INFO: renamed from: b.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0030t implements InterfaceC0033w {

    /* JADX INFO: renamed from: a */
    public final Intent f95a;

    public C0030t(Intent intent) {
        this.f95a = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0030t) && this.f95a.equals(((C0030t) obj).f95a);
    }

    public final int hashCode() {
        return this.f95a.hashCode();
    }

    public final String toString() {
        return "RequestInstallPermission(intent=" + this.f95a + ")";
    }
}
