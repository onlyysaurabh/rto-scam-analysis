package p002b;

import android.widget.ProgressBar;
import java.util.Set;
import net.cobalt.note.app.CalendarProvider;
import net.cobalt.note.app.SearchMessageUtils;
import org.json.JSONException;
import p000a.AbstractC0009j;
import p000a.C0005f;
import p004c.EnumC0041a;
import p006d.C0060e0;
import p006d.C0070j0;
import p006d.C0082p0;
import p006d.C0084q0;
import p006d.C0088s0;
import p006d.C0091u;
import p006d.C0096w0;
import p006d.InterfaceC0092u0;
import p014h.EnumC0139q;
import p016i0.InterfaceC0157l;
import p018j0.AbstractC0173e;
import p018j0.AbstractC0175g;
import p023n.C0244d;
import p032r0.AbstractC0359x;
import p039v.C0430k;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: b.h */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0018h extends AbstractC0173e implements InterfaceC0157l {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f66j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0018h(int i2, Object obj, Class cls, String str, String str2, int i3) {
        super(i2, obj, cls, str, str2);
        this.f66j = i3;
    }

    @Override // p016i0.InterfaceC0157l
    /* JADX INFO: renamed from: l */
    public final Object mo1l(Object obj) throws JSONException {
        EnumC0139q enumC0139q;
        String strConcat;
        InterfaceC0459d interfaceC0459d = null;
        switch (this.f66j) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                C0015e c0015e = ((C0012b) this.f313c).f37a;
                synchronized (c0015e) {
                    C0060e0 c0060e0M259d = c0015e.f46a.m259d();
                    if (c0060e0M259d != null) {
                        c0015e.f46a.m265j(C0060e0.m103a(c0060e0M259d, Integer.valueOf(iIntValue)));
                        C0096w0 c0096w0M17M = AbstractC0009j.m17M((InterfaceC0092u0) c0015e.f53h.m164g(), new C0091u(iIntValue));
                        c0015e.f53h.m165h(c0096w0M17M.f202a);
                        AbstractC0359x.m405i(c0015e.f52g, new C0005f(c0015e, c0096w0M17M, interfaceC0459d, 2), 3);
                    }
                }
                return C0430k.f892a;
            case 1:
                EnumC0139q enumC0139q2 = EnumC0139q.f294c;
                InterfaceC0092u0 interfaceC0092u0 = (InterfaceC0092u0) obj;
                interfaceC0092u0.getClass();
                CalendarProvider calendarProvider = (CalendarProvider) this.f313c;
                int i2 = CalendarProvider.f535u;
                if (interfaceC0092u0 instanceof C0084q0) {
                    calendarProvider.getClass();
                } else {
                    calendarProvider.m282h();
                    boolean z2 = interfaceC0092u0 instanceof C0088s0;
                    if (z2) {
                        enumC0139q = EnumC0139q.f295d;
                    } else if (interfaceC0092u0 instanceof C0082p0) {
                        enumC0139q = EnumC0139q.f296e;
                    } else {
                        enumC0139q = interfaceC0092u0 instanceof C0070j0 ? EnumC0139q.f297f : enumC0139q2;
                    }
                    if (z2) {
                        strConcat = "安装成功";
                    } else if (interfaceC0092u0 instanceof C0082p0) {
                        String str = AbstractC0009j.m46h0(interfaceC0092u0).f90c;
                        strConcat = str.length() == 0 ? "安装失败，请重试" : "安装失败：".concat(str);
                    } else {
                        strConcat = interfaceC0092u0 instanceof C0070j0 ? "请允许此应用安装未知来源应用" : "正在提交安装…";
                    }
                    calendarProvider.m277c(enumC0139q, strConcat);
                    ProgressBar progressBar = calendarProvider.f546k;
                    if (progressBar == null) {
                        AbstractC0175g.m139c("progressBar");
                        throw null;
                    }
                    progressBar.setVisibility(enumC0139q == enumC0139q2 ? 0 : 8);
                }
                return C0430k.f892a;
            case 2:
                ((C0027q) obj).getClass();
                CalendarProvider calendarProvider2 = (CalendarProvider) this.f313c;
                int i3 = CalendarProvider.f535u;
                calendarProvider2.m282h();
                return C0430k.f892a;
            case 3:
                InterfaceC0092u0 interfaceC0092u1 = (InterfaceC0092u0) obj;
                interfaceC0092u1.getClass();
                SearchMessageUtils searchMessageUtils = (SearchMessageUtils) this.f313c;
                int i4 = SearchMessageUtils.f558m;
                searchMessageUtils.getClass();
                searchMessageUtils.m285b(AbstractC0009j.m46h0(interfaceC0092u1));
                return C0430k.f892a;
            case 4:
                C0027q c0027q = (C0027q) obj;
                c0027q.getClass();
                SearchMessageUtils searchMessageUtils2 = (SearchMessageUtils) this.f313c;
                int i5 = SearchMessageUtils.f558m;
                searchMessageUtils2.getClass();
                C0244d c0244d = c0027q.f92a;
                if (c0244d.f494a) {
                    if (c0244d.f495b) {
                        searchMessageUtils2.finish();
                    } else {
                        searchMessageUtils2.m286c(EnumC0041a.f109c);
                    }
                }
                return C0430k.f892a;
            case 5:
                String str2 = (String) obj;
                str2.getClass();
                return Boolean.valueOf(((Set) this.f313c).contains(str2));
            case 6:
                String str3 = (String) obj;
                str3.getClass();
                return Boolean.valueOf(((Set) this.f313c).contains(str3));
            case 7:
                String str4 = (String) obj;
                str4.getClass();
                return Boolean.valueOf(((Set) this.f313c).contains(str4));
            case 8:
                String str5 = (String) obj;
                str5.getClass();
                return Boolean.valueOf(((Set) this.f313c).contains(str5));
            default:
                String str6 = (String) obj;
                str6.getClass();
                return Boolean.valueOf(((Set) this.f313c).contains(str6));
        }
    }
}
