package p004c;

/* JADX INFO: renamed from: c.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0043c implements InterfaceC0047g {

    /* JADX INFO: renamed from: a */
    public final EnumC0041a f113a;

    public C0043c(EnumC0041a enumC0041a) {
        enumC0041a.getClass();
        this.f113a = enumC0041a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0043c) && this.f113a == ((C0043c) obj).f113a;
    }

    public final int hashCode() {
        return this.f113a.hashCode();
    }

    public final String toString() {
        return "ChildLaunchFailed(failure=" + this.f113a + ")";
    }
}
