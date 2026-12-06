package p014h;

import android.app.Dialog;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import kotlinx.coroutines.scheduling.ExecutorC0219d;
import net.cobalt.note.app.CalendarProvider;
import p000a.AbstractC0009j;
import p001a0.EnumC0010a;
import p003b0.AbstractC0040g;
import p013g0.C0121j;
import p016i0.InterfaceC0161p;
import p019l.C0230b;
import p029q.C0280a;
import p029q.EnumC0281b;
import p030q0.AbstractC0293k;
import p032r0.AbstractC0315e0;
import p032r0.AbstractC0359x;
import p032r0.InterfaceC0353u;
import p039v.C0424e;
import p039v.C0425f;
import p039v.C0430k;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: h.n */
/* JADX INFO: loaded from: classes.dex */
public final class C0136n extends AbstractC0040g implements InterfaceC0161p {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f282f;

    /* JADX INFO: renamed from: g */
    public int f283g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ CalendarProvider f284h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0136n(CalendarProvider calendarProvider, InterfaceC0459d interfaceC0459d, int i2) {
        super(2, interfaceC0459d);
        this.f282f = i2;
        this.f284h = calendarProvider;
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: a */
    public final InterfaceC0459d mo3a(Object obj, InterfaceC0459d interfaceC0459d) {
        switch (this.f282f) {
            case 0:
                return new C0136n(this.f284h, interfaceC0459d, 0);
            default:
                return new C0136n(this.f284h, interfaceC0459d, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x018e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0209  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: c */
    public final Object mo2c(Object obj) throws Throwable {
        Object objM410n;
        String str;
        Object objM410n2;
        String str2;
        String str3;
        switch (this.f282f) {
            case 0:
                int i2 = this.f283g;
                Object[] objArr = 0;
                CalendarProvider calendarProvider = this.f284h;
                if (i2 == 0) {
                    AbstractC0009j.m40e0(obj);
                    ExecutorC0219d executorC0219d = AbstractC0315e0.f707b;
                    C0135m c0135m = new C0135m(calendarProvider, objArr == true ? 1 : 0, 0);
                    this.f283g = 1;
                    objM410n = AbstractC0359x.m410n(executorC0219d, c0135m, this);
                    EnumC0010a enumC0010a = EnumC0010a.f35b;
                    if (objM410n == enumC0010a) {
                        return enumC0010a;
                    }
                } else {
                    if (i2 != 1) {
                        C0121j.m108a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC0009j.m40e0(obj);
                    objM410n = obj;
                }
                Object obj2 = ((C0425f) objM410n).f881b;
                boolean zIsFinishing = calendarProvider.isFinishing();
                C0430k c0430k = C0430k.f892a;
                if (!zIsFinishing && !calendarProvider.isDestroyed()) {
                    calendarProvider.m280f(false, null);
                    if (!(obj2 instanceof C0424e)) {
                        calendarProvider.m277c(EnumC0139q.f295d, "已保存到系统下载：".concat((String) obj2));
                    }
                    Throwable thM486a = C0425f.m486a(obj2);
                    if (thM486a != null) {
                        String message = thM486a.getMessage();
                        if (message == null) {
                            str = "未知原因";
                        } else {
                            str = AbstractC0293k.m318p0(message) ? null : message;
                            if (str == null) {
                                str = "未知原因";
                            }
                        }
                        calendarProvider.m277c(EnumC0139q.f296e, "导出子包失败：".concat(str));
                    }
                }
                return c0430k;
            default:
                int i3 = this.f283g;
                InterfaceC0459d interfaceC0459d = null;
                CalendarProvider calendarProvider2 = this.f284h;
                if (i3 == 0) {
                    AbstractC0009j.m40e0(obj);
                    ExecutorC0219d executorC0219d2 = AbstractC0315e0.f707b;
                    C0135m c0135m2 = new C0135m(calendarProvider2, interfaceC0459d, 2);
                    this.f283g = 1;
                    objM410n2 = AbstractC0359x.m410n(executorC0219d2, c0135m2, this);
                    EnumC0010a enumC0010a2 = EnumC0010a.f35b;
                    if (objM410n2 == enumC0010a2) {
                        return enumC0010a2;
                    }
                } else {
                    if (i3 != 1) {
                        C0121j.m108a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    AbstractC0009j.m40e0(obj);
                    objM410n2 = obj;
                }
                Object obj3 = ((C0425f) objM410n2).f881b;
                boolean zIsFinishing2 = calendarProvider2.isFinishing();
                C0430k c0430k2 = C0430k.f892a;
                if (!zIsFinishing2 && !calendarProvider2.isDestroyed()) {
                    calendarProvider2.m280f(false, null);
                    if (obj3 instanceof C0424e) {
                        str2 = null;
                    } else {
                        String str4 = (String) obj3;
                        C0230b c0230b = calendarProvider2.f554s;
                        EnumC0139q enumC0139q = EnumC0139q.f293b;
                        if (c0230b != null) {
                            calendarProvider2.m277c(enumC0139q, "APK 已就绪，可安装或启动 Activity");
                        } else {
                            calendarProvider2.m277c(enumC0139q, "尚未选择 APK，点下方按钮开始");
                        }
                        C0125c c0125c = new C0125c(1, calendarProvider2);
                        LinearLayout linearLayoutM54p = AbstractC0009j.m54p(calendarProvider2);
                        linearLayoutM54p.addView(AbstractC0009j.m26V(calendarProvider2));
                        LinearLayout linearLayoutM23S = AbstractC0009j.m23S(calendarProvider2);
                        linearLayoutM23S.setPadding(AbstractC0009j.m56r(calendarProvider2, 20), 0, AbstractC0009j.m56r(calendarProvider2, 12), AbstractC0009j.m56r(calendarProvider2, 12));
                        LinearLayout linearLayoutM51m = AbstractC0009j.m51m(calendarProvider2, 0, 3);
                        AbstractC0009j.m31a(linearLayoutM51m, AbstractC0009j.m38d0(calendarProvider2, "配置 JSON", 20.0f, -460036, 16), 0, 6);
                        AbstractC0009j.m31a(linearLayoutM51m, AbstractC0009j.m38d0(calendarProvider2, "vault-config.json · 可全选或点右上角复制", 13.0f, -7035976, 24), 4, 4);
                        AbstractC0009j.m35c(linearLayoutM23S, linearLayoutM51m, 0);
                        C0280a c0280aM52n = AbstractC0009j.m52n(calendarProvider2, "复制", false, EnumC0281b.f648i);
                        c0280aM52n.setTextColor(-13058568);
                        c0280aM52n.setOnClickListener(new ViewOnClickListenerC0127e(c0125c, str4, 2));
                        linearLayoutM23S.addView(c0280aM52n);
                        linearLayoutM54p.addView(linearLayoutM23S, new LinearLayout.LayoutParams(-1, -2));
                        TextView textViewM38d0 = AbstractC0009j.m38d0(calendarProvider2, str4, 12.0f, -460036, 8);
                        textViewM38d0.setTextIsSelectable(true);
                        textViewM38d0.setLineSpacing(AbstractC0009j.m57s(calendarProvider2, 2.0f), 1.0f);
                        textViewM38d0.setPadding(AbstractC0009j.m56r(calendarProvider2, 14), AbstractC0009j.m56r(calendarProvider2, 14), AbstractC0009j.m56r(calendarProvider2, 14), AbstractC0009j.m56r(calendarProvider2, 14));
                        LinearLayout linearLayoutM47i = AbstractC0009j.m47i(calendarProvider2, 0);
                        linearLayoutM47i.addView(textViewM38d0);
                        ScrollView scrollView = new ScrollView(calendarProvider2);
                        scrollView.setOverScrollMode(1);
                        scrollView.setFillViewport(true);
                        scrollView.setPadding(AbstractC0009j.m56r(calendarProvider2, 16), 0, AbstractC0009j.m56r(calendarProvider2, 16), 0);
                        scrollView.addView(linearLayoutM47i);
                        linearLayoutM54p.addView(scrollView, new LinearLayout.LayoutParams(-1, 0, 1.0f));
                        str2 = null;
                        C0280a c0280aM34b0 = AbstractC0009j.m34b0(calendarProvider2, "关闭", null);
                        c0280aM34b0.setGravity(17);
                        c0280aM34b0.setTextColor(-7035976);
                        c0280aM34b0.setOnClickListener(new ViewOnClickListenerC0126d(1, dialogArr));
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, AbstractC0009j.m56r(calendarProvider2, 48));
                        layoutParams.setMargins(AbstractC0009j.m56r(calendarProvider2, 12), AbstractC0009j.m56r(calendarProvider2, 8), AbstractC0009j.m56r(calendarProvider2, 12), AbstractC0009j.m56r(calendarProvider2, 8));
                        linearLayoutM54p.addView(c0280aM34b0, layoutParams);
                        Dialog[] dialogArr = {AbstractC0009j.m27W(calendarProvider2, linearLayoutM54p)};
                    }
                    Throwable thM486a2 = C0425f.m486a(obj3);
                    if (thM486a2 != null) {
                        String message2 = thM486a2.getMessage();
                        if (message2 == null) {
                            str3 = "未知原因";
                        } else {
                            str3 = !AbstractC0293k.m318p0(message2) ? message2 : str2;
                            if (str3 == null) {
                                str3 = "未知原因";
                            }
                        }
                        calendarProvider2.m277c(EnumC0139q.f296e, "无法读取配置：".concat(str3));
                    }
                }
                return c0430k2;
        }
    }

    @Override // p016i0.InterfaceC0161p
    /* JADX INFO: renamed from: k */
    public final Object mo4k(Object obj, Object obj2) {
        InterfaceC0353u interfaceC0353u = (InterfaceC0353u) obj;
        InterfaceC0459d interfaceC0459d = (InterfaceC0459d) obj2;
        switch (this.f282f) {
            case 0:
                break;
        }
        return ((C0136n) mo3a(interfaceC0353u, interfaceC0459d)).mo2c(C0430k.f892a);
    }
}
