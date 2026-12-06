package p031r;

import p010f.C0108d;
import p014h.C0125c;
import p019l.C0233e;

/* JADX INFO: renamed from: r.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0298e {

    /* JADX INFO: renamed from: a */
    public final C0125c f674a;

    /* JADX INFO: renamed from: b */
    public final C0108d f675b;

    /* JADX INFO: renamed from: c */
    public final C0233e f676c;

    public C0298e(C0125c c0125c, C0108d c0108d, C0233e c0233e) {
        this.f674a = c0125c;
        this.f675b = c0108d;
        this.f676c = c0233e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0298e)) {
            return false;
        }
        C0298e c0298e = (C0298e) obj;
        return this.f674a.equals(c0298e.f674a) && this.f675b.equals(c0298e.f675b) && this.f676c.equals(c0298e.f676c);
    }

    public final int hashCode() {
        return this.f676c.hashCode() + ((this.f675b.hashCode() + (this.f674a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ShellRuntime(vault=" + this.f674a + ", config=" + this.f675b + ", childMetadata=" + this.f676c + ")";
    }
}
