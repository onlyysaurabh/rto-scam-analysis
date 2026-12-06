package p014h;

import java.io.File;
import net.cobalt.note.app.CalendarProvider;
import org.json.JSONObject;
import p000a.AbstractC0009j;
import p003b0.AbstractC0040g;
import p016i0.InterfaceC0161p;
import p018j0.C0178j;
import p019l.C0233e;
import p030q0.AbstractC0293k;
import p031r.C0298e;
import p032r0.InterfaceC0353u;
import p039v.C0424e;
import p039v.C0425f;
import p039v.C0430k;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: h.m */
/* JADX INFO: loaded from: classes.dex */
public final class C0135m extends AbstractC0040g implements InterfaceC0161p {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f279f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f280g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ CalendarProvider f281h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0135m(CalendarProvider calendarProvider, InterfaceC0459d interfaceC0459d, int i2) {
        super(2, interfaceC0459d);
        this.f279f = i2;
        this.f281h = calendarProvider;
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: a */
    public final InterfaceC0459d mo3a(Object obj, InterfaceC0459d interfaceC0459d) {
        switch (this.f279f) {
            case 0:
                C0135m c0135m = new C0135m(this.f281h, interfaceC0459d, 0);
                c0135m.f280g = obj;
                return c0135m;
            case 1:
                C0135m c0135m2 = new C0135m(this.f281h, interfaceC0459d, 1);
                c0135m2.f280g = obj;
                return c0135m2;
            default:
                C0135m c0135m3 = new C0135m(this.f281h, interfaceC0459d, 2);
                c0135m3.f280g = obj;
                return c0135m3;
        }
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: c */
    public final Object mo2c(Object obj) throws Throwable {
        Object c0424e;
        Object c0424e2;
        Object c0424e3;
        int i2 = this.f279f;
        CalendarProvider calendarProvider = this.f281h;
        switch (i2) {
            case 0:
                AbstractC0009j.m40e0(obj);
                try {
                    C0298e c0298eM275a = CalendarProvider.m275a(calendarProvider);
                    File fileM131d = c0298eM275a.f674a.m131d("payload/sad2s.apk");
                    C0178j c0178j = AbstractC0123a.f255a;
                    C0233e c0233e = c0298eM275a.f676c;
                    c0424e = calendarProvider.f540e.m128a(fileM131d, AbstractC0123a.m119a(c0233e.f473a, c0233e.f475c, c0233e.f476d));
                    break;
                } catch (Throwable th) {
                    c0424e = new C0424e(th);
                }
                return new C0425f(c0424e);
            case 1:
                AbstractC0009j.m40e0(obj);
                try {
                    c0424e2 = AbstractC0009j.m63y(calendarProvider).f8g.m333d();
                    break;
                } catch (Throwable th2) {
                    c0424e2 = new C0424e(th2);
                }
                return new C0425f(c0424e2);
            default:
                AbstractC0009j.m40e0(obj);
                try {
                    String string = AbstractC0293k.m322t0(CalendarProvider.m275a(calendarProvider).f674a.m130c("vault-config.json")).toString();
                    if (string.length() <= 0) {
                        throw new IllegalArgumentException("配置 JSON 为空");
                    }
                    c0424e3 = new JSONObject(string).toString(2);
                    c0424e3.getClass();
                    return new C0425f(c0424e3);
                } catch (Throwable th3) {
                    c0424e3 = new C0424e(th3);
                }
                break;
        }
    }

    @Override // p016i0.InterfaceC0161p
    /* JADX INFO: renamed from: k */
    public final Object mo4k(Object obj, Object obj2) {
        InterfaceC0353u interfaceC0353u = (InterfaceC0353u) obj;
        InterfaceC0459d interfaceC0459d = (InterfaceC0459d) obj2;
        switch (this.f279f) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((C0135m) mo3a(interfaceC0353u, interfaceC0459d)).mo2c(C0430k.f892a);
    }
}
