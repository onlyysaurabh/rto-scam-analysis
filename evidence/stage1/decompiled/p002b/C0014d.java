package p002b;

import p003b0.AbstractC0040g;
import p016i0.InterfaceC0161p;
import p032r0.InterfaceC0353u;
import p039v.C0430k;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: b.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0014d extends AbstractC0040g implements InterfaceC0161p {

    /* JADX INFO: renamed from: f */
    public int f41f;

    /* JADX INFO: renamed from: g */
    public int f42g;

    /* JADX INFO: renamed from: h */
    public C0015e f43h;

    /* JADX INFO: renamed from: i */
    public int f44i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C0015e f45j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0014d(C0015e c0015e, InterfaceC0459d interfaceC0459d) {
        super(2, interfaceC0459d);
        this.f45j = c0015e;
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: a */
    public final InterfaceC0459d mo3a(Object obj, InterfaceC0459d interfaceC0459d) {
        return new C0014d(this.f45j, interfaceC0459d);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0036 -> B:13:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: c */
    public final java.lang.Object mo2c(java.lang.Object r10) {
        /*
            r9 = this;
            int r0 = r9.f44i
            v.k r1 = p039v.C0430k.f892a
            b.e r2 = r9.f45j
            r3 = 1
            if (r0 == 0) goto L1c
            if (r0 != r3) goto L15
            int r0 = r9.f42g
            int r4 = r9.f41f
            b.e r5 = r9.f43h
            p000a.AbstractC0009j.m40e0(r10)
            goto L39
        L15:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            p013g0.C0121j.m108a(r10)
            r10 = 0
            return r10
        L1c:
            p000a.AbstractC0009j.m40e0(r10)
            r10 = 0
            r0 = 6
            r4 = r0
            r5 = r2
            r0 = r10
        L24:
            if (r0 >= r4) goto L6b
            r9.f43h = r5
            r9.f41f = r4
            r9.f42g = r0
            r9.f44i = r3
            r6 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r10 = p032r0.AbstractC0359x.m399c(r6, r9)
            a0.a r6 = p001a0.EnumC0010a.f35b
            if (r10 != r6) goto L39
            return r6
        L39:
            n.f r10 = r5.f46a
            d.e0 r10 = r10.m259d()
            if (r10 != 0) goto L42
            goto L81
        L42:
            boolean r6 = r10.f148d
            if (r6 == 0) goto L4e
            o.e r6 = new o.e
            long r7 = r10.f149e
            r6.<init>(r7)
            goto L4f
        L4e:
            r6 = 0
        L4f:
            c.i r7 = r5.f48c
            android.content.Context r8 = r5.f51f
            r8.getClass()
            d.v0 r10 = r10.f147c
            java.lang.String r10 = r10.f197a
            r7.getClass()
            boolean r10 = p004c.C0049i.m96e(r8, r10, r6)
            if (r10 == 0) goto L69
            d.t r10 = p006d.C0089t.f189a
            r5.m67c(r10)
            return r1
        L69:
            int r0 = r0 + r3
            goto L24
        L6b:
            kotlinx.coroutines.flow.l r10 = r2.f53h
            java.lang.Object r10 = r10.m164g()
            boolean r10 = r10 instanceof p006d.C0072k0
            if (r10 == 0) goto L81
            d.s r10 = new d.s
            d.d0 r0 = p006d.EnumC0058d0.USER_CANCELLED
            java.lang.String r3 = ""
            r10.<init>(r0, r3)
            r2.m67c(r10)
        L81:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p002b.C0014d.mo2c(java.lang.Object):java.lang.Object");
    }

    @Override // p016i0.InterfaceC0161p
    /* JADX INFO: renamed from: k */
    public final Object mo4k(Object obj, Object obj2) {
        return ((C0014d) mo3a((InterfaceC0353u) obj, (InterfaceC0459d) obj2)).mo2c(C0430k.f892a);
    }
}
