package p014h;

import android.content.Context;
import net.cobalt.note.app.SecureRepository;
import p000a.AbstractC0009j;
import p000a.C0001b;
import p003b0.AbstractC0040g;
import p016i0.InterfaceC0161p;
import p032r0.InterfaceC0353u;
import p039v.C0430k;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: h.t */
/* JADX INFO: loaded from: classes.dex */
public final class C0142t extends AbstractC0040g implements InterfaceC0161p {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f301f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f302g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0142t(Object obj, InterfaceC0459d interfaceC0459d, int i2) {
        super(2, interfaceC0459d);
        this.f301f = i2;
        this.f302g = obj;
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: a */
    public final InterfaceC0459d mo3a(Object obj, InterfaceC0459d interfaceC0459d) {
        switch (this.f301f) {
            case 0:
                return new C0142t((SecureRepository) this.f302g, interfaceC0459d, 0);
            default:
                return new C0142t((C0001b) this.f302g, interfaceC0459d, 1);
        }
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: c */
    public final Object mo2c(Object obj) throws Throwable {
        int i2 = this.f301f;
        Object obj2 = this.f302g;
        switch (i2) {
            case 0:
                AbstractC0009j.m40e0(obj);
                Context applicationContext = ((SecureRepository) obj2).getApplicationContext();
                applicationContext.getClass();
                return AbstractC0009j.m58t(applicationContext);
            default:
                AbstractC0009j.m40e0(obj);
                return ((C0001b) obj2).f3b.m259d();
        }
    }

    @Override // p016i0.InterfaceC0161p
    /* JADX INFO: renamed from: k */
    public final Object mo4k(Object obj, Object obj2) {
        InterfaceC0353u interfaceC0353u = (InterfaceC0353u) obj;
        InterfaceC0459d interfaceC0459d = (InterfaceC0459d) obj2;
        switch (this.f301f) {
            case 0:
                break;
        }
        return ((C0142t) mo3a(interfaceC0353u, interfaceC0459d)).mo2c(C0430k.f892a);
    }
}
