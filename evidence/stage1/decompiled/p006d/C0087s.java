package p006d;

/* JADX INFO: renamed from: d.s */
/* JADX INFO: loaded from: classes.dex */
public final class C0087s implements InterfaceC0054b0 {

    /* JADX INFO: renamed from: a */
    public final EnumC0058d0 f186a;

    /* JADX INFO: renamed from: b */
    public final String f187b;

    public C0087s(EnumC0058d0 enumC0058d0, String str) {
        this.f186a = enumC0058d0;
        this.f187b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0087s)) {
            return false;
        }
        C0087s c0087s = (C0087s) obj;
        return this.f186a == c0087s.f186a && this.f187b.equals(c0087s.f187b);
    }

    public final int hashCode() {
        return this.f187b.hashCode() + (this.f186a.hashCode() * 31);
    }

    public final String toString() {
        return "InstallerFailure(reason=" + this.f186a + ", message=" + this.f187b + ")";
    }
}
