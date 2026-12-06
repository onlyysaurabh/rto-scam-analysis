package p002b;

import kotlinx.coroutines.flow.AbstractC0190i;
import p000a.AbstractC0009j;
import p001a0.EnumC0010a;
import p003b0.AbstractC0040g;
import p013g0.C0121j;
import p014h.C0125c;
import p016i0.InterfaceC0161p;
import p018j0.AbstractC0174f;
import p032r0.InterfaceC0353u;
import p039v.C0430k;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: b.l */
/* JADX INFO: loaded from: classes.dex */
public final class C0022l extends AbstractC0040g implements InterfaceC0161p {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f78f;

    /* JADX INFO: renamed from: g */
    public int f79g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C0024n f80h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0022l(C0024n c0024n, InterfaceC0459d interfaceC0459d, int i2) {
        super(2, interfaceC0459d);
        this.f78f = i2;
        this.f80h = c0024n;
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: a */
    public final InterfaceC0459d mo3a(Object obj, InterfaceC0459d interfaceC0459d) {
        switch (this.f78f) {
            case 0:
                return new C0022l(this.f80h, interfaceC0459d, 0);
            default:
                return new C0022l(this.f80h, interfaceC0459d, 1);
        }
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: c */
    public final Object mo2c(Object obj) throws Throwable {
        switch (this.f78f) {
            case 0:
                int i2 = this.f79g;
                if (i2 == 0) {
                    AbstractC0009j.m40e0(obj);
                    C0024n c0024n = this.f80h;
                    C0125c c0125c = c0024n.m76a().f60o;
                    C0021k c0021k = new C0021k(c0024n);
                    this.f79g = 1;
                    Object objM160b = AbstractC0190i.m160b(c0125c, c0021k, this);
                    EnumC0010a enumC0010a = EnumC0010a.f35b;
                    if (objM160b == enumC0010a) {
                        return enumC0010a;
                    }
                } else {
                    if (i2 != 1) {
                        C0121j.m108a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC0009j.m40e0(obj);
                }
                return C0430k.f892a;
            default:
                int i3 = this.f79g;
                if (i3 == 0) {
                    AbstractC0009j.m40e0(obj);
                    C0024n c0024n2 = this.f80h;
                    C0125c c0125c2 = c0024n2.m76a().f59n;
                    C0023m c0023m = new C0023m(2, c0024n2.f82b, AbstractC0174f.class, "suspendConversion0", "invokeSuspend$suspendConversion0(Lkotlin/jvm/functions/Function1;Lcom/shell/template/core/install/InstallState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
                    this.f79g = 1;
                    Object objM160b2 = AbstractC0190i.m160b(c0125c2, c0023m, this);
                    EnumC0010a enumC0010a2 = EnumC0010a.f35b;
                    if (objM160b2 == enumC0010a2) {
                        return enumC0010a2;
                    }
                } else {
                    if (i3 != 1) {
                        C0121j.m108a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC0009j.m40e0(obj);
                }
                return C0430k.f892a;
        }
    }

    @Override // p016i0.InterfaceC0161p
    /* JADX INFO: renamed from: k */
    public final Object mo4k(Object obj, Object obj2) {
        InterfaceC0353u interfaceC0353u = (InterfaceC0353u) obj;
        InterfaceC0459d interfaceC0459d = (InterfaceC0459d) obj2;
        switch (this.f78f) {
            case 0:
                break;
        }
        return ((C0022l) mo3a(interfaceC0353u, interfaceC0459d)).mo2c(C0430k.f892a);
    }
}
