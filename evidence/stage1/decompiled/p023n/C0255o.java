package p023n;

import net.cobalt.note.app.WidgetFragment;
import p003b0.AbstractC0040g;
import p016i0.InterfaceC0161p;
import p032r0.InterfaceC0353u;
import p039v.C0430k;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: n.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0255o extends AbstractC0040g implements InterfaceC0161p {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f518f;

    /* JADX INFO: renamed from: g */
    public int f519g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ WidgetFragment f520h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0255o(WidgetFragment widgetFragment, InterfaceC0459d interfaceC0459d, int i2) {
        super(2, interfaceC0459d);
        this.f518f = i2;
        this.f520h = widgetFragment;
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: a */
    public final InterfaceC0459d mo3a(Object obj, InterfaceC0459d interfaceC0459d) {
        switch (this.f518f) {
            case 0:
                return new C0255o(this.f520h, interfaceC0459d, 0);
            case 1:
                return new C0255o(this.f520h, interfaceC0459d, 1);
            default:
                return new C0255o(this.f520h, interfaceC0459d, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0030 -> B:15:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: c */
    public final java.lang.Object mo2c(java.lang.Object r8) {
        /*
            r7 = this;
            int r0 = r7.f518f
            r1 = 0
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            a0.a r3 = p001a0.EnumC0010a.f35b
            net.cobalt.note.app.WidgetFragment r4 = r7.f520h
            r5 = 1
            v.k r6 = p039v.C0430k.f892a
            switch(r0) {
                case 0: goto L65;
                case 1: goto L41;
                default: goto Lf;
            }
        Lf:
            int r0 = r7.f519g
            if (r0 == 0) goto L1d
            if (r0 != r5) goto L19
            p000a.AbstractC0009j.m40e0(r8)
            goto L34
        L19:
            p013g0.C0121j.m108a(r2)
            goto L40
        L1d:
            p000a.AbstractC0009j.m40e0(r8)
        L20:
            java.util.concurrent.atomic.AtomicBoolean r8 = r4.f605b
            boolean r8 = r8.get()
            if (r8 != 0) goto L3f
            r7.f519g = r5
            r0 = 300(0x12c, double:1.48E-321)
            java.lang.Object r8 = p032r0.AbstractC0359x.m399c(r0, r7)
            if (r8 != r3) goto L34
            r1 = r3
            goto L40
        L34:
            int r8 = net.cobalt.note.app.WidgetFragment.f603d
            boolean r8 = r4.m301b()
            if (r8 == 0) goto L20
            r4.m300a()
        L3f:
            r1 = r6
        L40:
            return r1
        L41:
            int r0 = r7.f519g
            if (r0 == 0) goto L4f
            if (r0 != r5) goto L4b
            p000a.AbstractC0009j.m40e0(r8)
            goto L5e
        L4b:
            p013g0.C0121j.m108a(r2)
            goto L64
        L4f:
            p000a.AbstractC0009j.m40e0(r8)
            r7.f519g = r5
            r0 = 200(0xc8, double:9.9E-322)
            java.lang.Object r8 = p032r0.AbstractC0359x.m399c(r0, r7)
            if (r8 != r3) goto L5e
            r1 = r3
            goto L64
        L5e:
            int r8 = net.cobalt.note.app.WidgetFragment.f603d
            r4.m302c()
            r1 = r6
        L64:
            return r1
        L65:
            int r0 = r7.f519g
            if (r0 == 0) goto L73
            if (r0 != r5) goto L6f
            p000a.AbstractC0009j.m40e0(r8)
            goto L82
        L6f:
            p013g0.C0121j.m108a(r2)
            goto L8a
        L73:
            p000a.AbstractC0009j.m40e0(r8)
            r7.f519g = r5
            r0 = 150(0x96, double:7.4E-322)
            java.lang.Object r8 = p032r0.AbstractC0359x.m399c(r0, r7)
            if (r8 != r3) goto L82
            r1 = r3
            goto L8a
        L82:
            r8 = -1
            r4.setResult(r8)
            r4.finish()
            r1 = r6
        L8a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p023n.C0255o.mo2c(java.lang.Object):java.lang.Object");
    }

    @Override // p016i0.InterfaceC0161p
    /* JADX INFO: renamed from: k */
    public final Object mo4k(Object obj, Object obj2) {
        InterfaceC0353u interfaceC0353u = (InterfaceC0353u) obj;
        InterfaceC0459d interfaceC0459d = (InterfaceC0459d) obj2;
        switch (this.f518f) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((C0255o) mo3a(interfaceC0353u, interfaceC0459d)).mo2c(C0430k.f892a);
    }
}
