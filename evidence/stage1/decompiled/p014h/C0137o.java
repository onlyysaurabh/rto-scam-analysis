package p014h;

import android.app.job.JobParameters;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import net.cobalt.note.app.CalendarProvider;
import net.cobalt.note.app.SearchMessageUtils;
import net.cobalt.note.app.SystemFactory;
import p000a.AbstractC0009j;
import p000a.C0001b;
import p003b0.AbstractC0040g;
import p004c.C0049i;
import p010f.C0108d;
import p016i0.InterfaceC0161p;
import p027p.C0264a;
import p027p.EnumC0265b;
import p032r0.InterfaceC0353u;
import p039v.C0424e;
import p039v.C0425f;
import p039v.C0430k;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: h.o */
/* JADX INFO: loaded from: classes.dex */
public final class C0137o extends AbstractC0040g implements InterfaceC0161p {

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f285f;

    /* JADX INFO: renamed from: g */
    public /* synthetic */ Object f286g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ ContextWrapper f287h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ Object f288i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0137o(C0001b c0001b, SearchMessageUtils searchMessageUtils, C0108d c0108d, InterfaceC0459d interfaceC0459d) {
        super(2, interfaceC0459d);
        this.f285f = 2;
        this.f286g = c0001b;
        this.f287h = searchMessageUtils;
        this.f288i = c0108d;
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: a */
    public final InterfaceC0459d mo3a(Object obj, InterfaceC0459d interfaceC0459d) {
        switch (this.f285f) {
            case 0:
                C0137o c0137o = new C0137o((CalendarProvider) this.f287h, (Uri) this.f288i, interfaceC0459d, 0);
                c0137o.f286g = obj;
                return c0137o;
            case 1:
                C0137o c0137o2 = new C0137o((CalendarProvider) this.f287h, (File) this.f288i, interfaceC0459d, 1);
                c0137o2.f286g = obj;
                return c0137o2;
            case 2:
                return new C0137o((C0001b) this.f286g, (SearchMessageUtils) this.f287h, (C0108d) this.f288i, interfaceC0459d);
            default:
                C0137o c0137o3 = new C0137o((SystemFactory) this.f287h, (JobParameters) this.f288i, interfaceC0459d, 3);
                c0137o3.f286g = obj;
                return c0137o3;
        }
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: c */
    public final Object mo2c(Object obj) throws Throwable {
        Object c0424e;
        Object c0424e2;
        Object c0424e3;
        boolean z2;
        int i2;
        int i3 = this.f285f;
        Object obj2 = this.f288i;
        ContextWrapper contextWrapper = this.f287h;
        switch (i3) {
            case 0:
                AbstractC0009j.m40e0(obj);
                CalendarProvider calendarProvider = (CalendarProvider) contextWrapper;
                Uri uri = (Uri) obj2;
                try {
                    int i4 = CalendarProvider.f535u;
                    File fileM132a = ((C0132j) calendarProvider.f538c.getValue()).m132a(calendarProvider.getContentResolver().openInputStream(uri));
                    calendarProvider.f537b.getClass();
                    c0424e = C0049i.m97g(calendarProvider, fileM132a);
                    break;
                } catch (Throwable th) {
                    c0424e = new C0424e(th);
                }
                return new C0425f(c0424e);
            case 1:
                AbstractC0009j.m40e0(obj);
                CalendarProvider calendarProvider2 = (CalendarProvider) contextWrapper;
                File file = (File) obj2;
                try {
                    calendarProvider2.f537b.getClass();
                    c0424e2 = C0049i.m97g(calendarProvider2, file);
                    break;
                } catch (Throwable th2) {
                    c0424e2 = new C0424e(th2);
                }
                if (c0424e2 instanceof C0424e) {
                    return null;
                }
                return c0424e2;
            case 2:
                AbstractC0009j.m40e0(obj);
                return ((C0001b) this.f286g).f6e.m100f((SearchMessageUtils) contextWrapper, (C0108d) obj2);
            default:
                AbstractC0009j.m40e0(obj);
                SystemFactory systemFactory = (SystemFactory) contextWrapper;
                try {
                    int i5 = SystemFactory.f594b;
                    Object systemService = systemFactory.getSystemService("connectivity");
                    ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                    boolean z3 = false;
                    if (connectivityManager != null && connectivityManager.getActiveNetwork() == null) {
                        Log.w("ShellStats", "任务启动但当前无活动网络，退避后重试");
                    } else {
                        Context applicationContext = systemFactory.getApplicationContext();
                        applicationContext.getClass();
                        ArrayList arrayListM58t = AbstractC0009j.m58t(applicationContext);
                        if (arrayListM58t.isEmpty()) {
                            z2 = false;
                        } else {
                            int size = arrayListM58t.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size) {
                                    Object obj3 = arrayListM58t.get(i6);
                                    i6++;
                                    if (((C0264a) obj3).f613c == EnumC0265b.f615c) {
                                        z2 = true;
                                    }
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                        if (arrayListM58t.isEmpty()) {
                            i2 = 0;
                        } else {
                            int size2 = arrayListM58t.size();
                            i2 = 0;
                            int i7 = 0;
                            while (i7 < size2) {
                                Object obj4 = arrayListM58t.get(i7);
                                i7++;
                                if (((C0264a) obj4).f613c == EnumC0265b.f614b && (i2 = i2 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                            }
                        }
                        Log.i("ShellStats", "统计任务执行结束：成功上报 " + i2 + " 个事件，可重试 " + z2);
                        if (!z2) {
                            z3 = true;
                        }
                    }
                    c0424e3 = Boolean.valueOf(z3);
                } catch (Throwable th3) {
                    c0424e3 = new C0424e(th3);
                }
                Throwable thM486a = C0425f.m486a(c0424e3);
                if (thM486a != null) {
                    Log.w("ShellStats", "统计任务执行异常，等待重试", thM486a);
                    c0424e3 = Boolean.FALSE;
                }
                systemFactory.jobFinished((JobParameters) obj2, true ^ ((Boolean) c0424e3).booleanValue());
                return C0430k.f892a;
        }
    }

    @Override // p016i0.InterfaceC0161p
    /* JADX INFO: renamed from: k */
    public final Object mo4k(Object obj, Object obj2) throws Throwable {
        InterfaceC0353u interfaceC0353u = (InterfaceC0353u) obj;
        InterfaceC0459d interfaceC0459d = (InterfaceC0459d) obj2;
        switch (this.f285f) {
            case 0:
                return ((C0137o) mo3a(interfaceC0353u, interfaceC0459d)).mo2c(C0430k.f892a);
            case 1:
                return ((C0137o) mo3a(interfaceC0353u, interfaceC0459d)).mo2c(C0430k.f892a);
            case 2:
                return ((C0137o) mo3a(interfaceC0353u, interfaceC0459d)).mo2c(C0430k.f892a);
            default:
                C0137o c0137o = (C0137o) mo3a(interfaceC0353u, interfaceC0459d);
                C0430k c0430k = C0430k.f892a;
                c0137o.mo2c(c0430k);
                return c0430k;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0137o(ContextWrapper contextWrapper, Object obj, InterfaceC0459d interfaceC0459d, int i2) {
        super(2, interfaceC0459d);
        this.f285f = i2;
        this.f287h = contextWrapper;
        this.f288i = obj;
    }
}
