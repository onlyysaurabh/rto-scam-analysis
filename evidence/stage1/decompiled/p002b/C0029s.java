package p002b;

import android.content.Intent;

/* JADX INFO: renamed from: b.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0029s implements InterfaceC0033w {

    /* JADX INFO: renamed from: a */
    public final Intent f94a;

    public C0029s(Intent intent) {
        this.f94a = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0029s) && this.f94a.equals(((C0029s) obj).f94a);
    }

    public final int hashCode() {
        return this.f94a.hashCode();
    }

    public final String toString() {
        return "RequestExternalInstaller(intent=" + this.f94a + ")";
    }
}
