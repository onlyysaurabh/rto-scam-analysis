package p000a;

import p010f.C0105a;
import p010f.EnumC0109e;
import p016i0.InterfaceC0146a;
import p031r.C0298e;

/* JADX INFO: renamed from: a.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0000a implements InterfaceC0146a {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f0b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0001b f1c;

    public /* synthetic */ C0000a(C0001b c0001b, int i2) {
        this.f0b = i2;
        this.f1c = c0001b;
    }

    @Override // p016i0.InterfaceC0146a
    /* JADX INFO: renamed from: b */
    public final Object mo0b() {
        EnumC0109e enumC0109e;
        C0105a c0105a;
        switch (this.f0b) {
            case 0:
                C0298e c0298e = this.f1c.f8g.f687k;
                return (c0298e == null || (enumC0109e = c0298e.f675b.f222c) == null) ? EnumC0109e.OFF : enumC0109e;
            default:
                C0298e c0298e2 = this.f1c.f8g.f687k;
                return (c0298e2 == null || (c0105a = c0298e2.f675b.f223d) == null) ? new C0105a(true) : c0105a;
        }
    }
}
