package p002b;

import android.widget.ProgressBar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.scheduling.ExecutorC0219d;
import net.cobalt.note.app.SearchMessageUtils;
import net.cobalt.note.app.SecureRepository;
import p000a.AbstractC0009j;
import p001a0.EnumC0010a;
import p003b0.AbstractC0040g;
import p003b0.C0038e;
import p013g0.C0121j;
import p014h.C0141s;
import p014h.C0142t;
import p014h.EnumC0139q;
import p016i0.InterfaceC0161p;
import p018j0.AbstractC0175g;
import p027p.C0264a;
import p027p.EnumC0265b;
import p032r0.AbstractC0315e0;
import p032r0.AbstractC0359x;
import p032r0.InterfaceC0353u;
import p039v.C0430k;
import p040w.AbstractC0438g;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: b.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0013c extends AbstractC0040g implements InterfaceC0161p {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f38f;

    /* JADX INFO: renamed from: g */
    public int f39g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f40h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0013c(Object obj, InterfaceC0459d interfaceC0459d, int i2) {
        super(2, interfaceC0459d);
        this.f38f = i2;
        this.f40h = obj;
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: a */
    public final InterfaceC0459d mo3a(Object obj, InterfaceC0459d interfaceC0459d) {
        switch (this.f38f) {
            case 0:
                return new C0013c((C0015e) this.f40h, interfaceC0459d, 0);
            case 1:
                return new C0013c((SecureRepository) this.f40h, interfaceC0459d, 1);
            default:
                return new C0013c((SearchMessageUtils) this.f40h, interfaceC0459d, 2);
        }
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: c */
    public final Object mo2c(Object obj) throws Throwable {
        int i2;
        switch (this.f38f) {
            case 0:
                int i3 = this.f39g;
                if (i3 == 0) {
                    AbstractC0009j.m40e0(obj);
                    this.f39g = 1;
                    Object objM399c = AbstractC0359x.m399c(500L, this);
                    EnumC0010a enumC0010a = EnumC0010a.f35b;
                    if (objM399c == enumC0010a) {
                        return enumC0010a;
                    }
                } else {
                    if (i3 != 1) {
                        C0121j.m108a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC0009j.m40e0(obj);
                }
                C0015e.m65a((C0015e) this.f40h);
                return C0430k.f892a;
            case 1:
                SecureRepository secureRepository = (SecureRepository) this.f40h;
                int i4 = this.f39g;
                InterfaceC0459d interfaceC0459d = null;
                if (i4 == 0) {
                    AbstractC0009j.m40e0(obj);
                    ExecutorC0219d executorC0219d = AbstractC0315e0.f707b;
                    C0142t c0142t = new C0142t(secureRepository, interfaceC0459d, 0);
                    this.f39g = 1;
                    obj = AbstractC0359x.m410n(executorC0219d, c0142t, this);
                    EnumC0010a enumC0010a2 = EnumC0010a.f35b;
                    if (obj == enumC0010a2) {
                        return enumC0010a2;
                    }
                } else {
                    if (i4 != 1) {
                        C0121j.m108a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC0009j.m40e0(obj);
                }
                List list = (List) obj;
                int i5 = 0;
                secureRepository.f587p = false;
                ProgressBar progressBar = secureRepository.f575d;
                if (progressBar == null) {
                    AbstractC0175g.m139c("progressBar");
                    throw null;
                }
                progressBar.setVisibility(8);
                if (list.isEmpty()) {
                    secureRepository.m292f("没有待发送事件");
                    C0038e c0038e = secureRepository.f574c;
                    if (c0038e == null) {
                        AbstractC0175g.m139c("statusBanner");
                        throw null;
                    }
                    AbstractC0009j.m39e(c0038e, EnumC0139q.f293b, "没有待发送事件");
                } else {
                    if (list.isEmpty()) {
                        i2 = 0;
                    } else {
                        Iterator it = list.iterator();
                        i2 = 0;
                        while (it.hasNext()) {
                            if (((C0264a) it.next()).f613c == EnumC0265b.f614b && (i2 = i2 + 1) < 0) {
                                throw new ArithmeticException("Count overflow has happened.");
                            }
                        }
                    }
                    if (!list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (((C0264a) it2.next()).f613c == EnumC0265b.f615c && (i5 = i5 + 1) < 0) {
                                throw new ArithmeticException("Count overflow has happened.");
                            }
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (((C0264a) obj2).f613c == EnumC0265b.f616d) {
                            arrayList.add(obj2);
                        }
                    }
                    EnumC0139q enumC0139q = i5 > 0 ? EnumC0139q.f297f : !arrayList.isEmpty() ? EnumC0139q.f296e : EnumC0139q.f295d;
                    String str = arrayList.isEmpty() ? "发送完成：成功 " + i2 + "，可重试 " + i5 : "发送完成：成功 " + i2 + "，可重试 " + i5 + "，失败 " + AbstractC0438g.m490l0(arrayList, new C0141s(0), 30);
                    secureRepository.m292f(str);
                    C0038e c0038e2 = secureRepository.f574c;
                    if (c0038e2 == null) {
                        AbstractC0175g.m139c("statusBanner");
                        throw null;
                    }
                    AbstractC0009j.m39e(c0038e2, enumC0139q, str);
                }
                secureRepository.m290d();
                return C0430k.f892a;
            default:
                int i6 = this.f39g;
                if (i6 == 0) {
                    AbstractC0009j.m40e0(obj);
                    SearchMessageUtils searchMessageUtils = (SearchMessageUtils) this.f40h;
                    this.f39g = 1;
                    Object objM284a = SearchMessageUtils.m284a(searchMessageUtils, this);
                    EnumC0010a enumC0010a3 = EnumC0010a.f35b;
                    if (objM284a == enumC0010a3) {
                        return enumC0010a3;
                    }
                } else {
                    if (i6 != 1) {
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
        switch (this.f38f) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((C0013c) mo3a(interfaceC0353u, interfaceC0459d)).mo2c(C0430k.f892a);
    }
}
