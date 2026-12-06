package net.cobalt.note.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.Toast;
import kotlinx.coroutines.internal.C0198d;
import kotlinx.coroutines.scheduling.ExecutorC0219d;
import p000a.AbstractC0009j;
import p000a.C0001b;
import p000a.C0002c;
import p000a.C0003d;
import p000a.C0004e;
import p000a.C0005f;
import p000a.C0006g;
import p000a.C0007h;
import p001a0.EnumC0010a;
import p003b0.AbstractC0035b;
import p004c.C0042b;
import p004c.C0043c;
import p004c.C0044d;
import p004c.C0045e;
import p004c.C0046f;
import p004c.EnumC0041a;
import p004c.InterfaceC0047g;
import p006d.C0060e0;
import p006d.EnumC0051a;
import p010f.C0108d;
import p013g0.C0121j;
import p021m.C0239a;
import p023n.C0245e;
import p031r.C0298e;
import p032r0.AbstractC0315e0;
import p032r0.AbstractC0359x;
import p032r0.C0322g1;
import p032r0.C0337m;
import p039v.C0430k;
import p040w.AbstractC0449r;
import p042z.InterfaceC0459d;

/* JADX INFO: loaded from: classes.dex */
public final class StartupModel extends Activity {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f590d = 0;

    /* JADX INFO: renamed from: a */
    public final C0198d f591a = AbstractC0359x.m397a(AbstractC0449r.m498c(new C0322g1(), C0239a.f480d));

    /* JADX INFO: renamed from: b */
    public final long f592b = SystemClock.elapsedRealtime();

    /* JADX INFO: renamed from: c */
    public boolean f593c;

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v9, types: [long] */
    /* JADX INFO: renamed from: a */
    public static final Object m294a(StartupModel startupModel, C0298e c0298e, AbstractC0035b abstractC0035b) throws Throwable {
        C0003d c0003d;
        StringBuilder sb;
        long jElapsedRealtime;
        long j2 = startupModel.f592b;
        if (abstractC0035b instanceof C0003d) {
            c0003d = (C0003d) abstractC0035b;
            int i2 = c0003d.f18g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0003d.f18g = i2 - Integer.MIN_VALUE;
            } else {
                c0003d = new C0003d(startupModel, abstractC0035b);
            }
        } else {
            c0003d = new C0003d(startupModel, abstractC0035b);
        }
        Object obj = c0003d.f16e;
        int i3 = c0003d.f18g;
        C0430k c0430k = C0430k.f892a;
        try {
            if (i3 == 0) {
                AbstractC0009j.m40e0(obj);
                if (startupModel.f593c || startupModel.isFinishing() || startupModel.isDestroyed()) {
                    return c0430k;
                }
                startupModel.f593c = true;
                c0003d.f18g = 1;
                Object objM296c = startupModel.m296c(c0298e, c0003d);
                EnumC0010a enumC0010a = EnumC0010a.f35b;
                if (objM296c == enumC0010a) {
                    return enumC0010a;
                }
            } else {
                if (i3 != 1) {
                    C0121j.m108a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC0009j.m40e0(obj);
            }
            startupModel = SystemClock.elapsedRealtime() - j2;
            jElapsedRealtime = startupModel;
            sb = new StringBuilder("路由结束，距页面创建 ");
        } catch (Exception e2) {
            Log.w("LaunchRouterActivity", "启动路由失败", e2);
            startupModel.m295b(EnumC0041a.f110d);
            startupModel.startActivity(new Intent(startupModel, (Class<?>) SearchMessageUtils.class).addFlags(276824064));
            startupModel.finishAndRemoveTask();
            jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
            sb = new StringBuilder("路由结束，距页面创建 ");
        } finally {
            Log.i("LaunchRouterActivity", "路由结束，距页面创建 " + (SystemClock.elapsedRealtime() - j2) + "ms");
        }
        sb.append(jElapsedRealtime);
        sb.append("ms");
        String string = sb.toString();
        return c0430k;
    }

    /* JADX INFO: renamed from: b */
    public final void m295b(EnumC0041a enumC0041a) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        Log.w("LaunchRouterActivity", "子包启动失败：" + enumC0041a.name());
        Toast.makeText(this, AbstractC0009j.m5A(enumC0041a), 1).show();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m296c(C0298e c0298e, AbstractC0035b abstractC0035b) throws Throwable {
        C0004e c0004e;
        C0108d c0108d;
        C0001b c0001b;
        if (abstractC0035b instanceof C0004e) {
            c0004e = (C0004e) abstractC0035b;
            int i2 = c0004e.f23i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0004e.f23i = i2 - Integer.MIN_VALUE;
            } else {
                c0004e = new C0004e(this, abstractC0035b);
            }
        } else {
            c0004e = new C0004e(this, abstractC0035b);
        }
        Object obj = c0004e.f21g;
        int i3 = c0004e.f23i;
        InterfaceC0459d interfaceC0459d = null;
        if (i3 == 0) {
            AbstractC0009j.m40e0(obj);
            C0108d c0108d2 = c0298e != null ? c0298e.f675b : null;
            C0001b c0001bM63y = AbstractC0009j.m63y(this);
            ExecutorC0219d executorC0219d = AbstractC0315e0.f707b;
            C0005f c0005f = new C0005f(this, c0108d2, interfaceC0459d, 0);
            c0004e.f19e = c0108d2;
            c0004e.f20f = c0001bM63y;
            c0004e.f23i = 1;
            Object objM410n = AbstractC0359x.m410n(executorC0219d, c0005f, c0004e);
            EnumC0010a enumC0010a = EnumC0010a.f35b;
            if (objM410n == enumC0010a) {
                return enumC0010a;
            }
            c0108d = c0108d2;
            c0001b = c0001bM63y;
            obj = objM410n;
        } else {
            if (i3 != 1) {
                C0121j.m108a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c0001b = c0004e.f20f;
            c0108d = c0004e.f19e;
            AbstractC0009j.m40e0(obj);
        }
        C0007h c0007h = (C0007h) obj;
        boolean zIsFinishing = isFinishing();
        C0430k c0430k = C0430k.f892a;
        if (!zIsFinishing && !isDestroyed()) {
            C0060e0 c0060e0 = c0007h.f30a;
            boolean z2 = c0007h.f31b;
            if ((c0060e0 != null ? c0060e0.f147c.f200d : null) == EnumC0051a.STAY_ON_PAGE) {
                if (z2) {
                    C0245e.m253b(c0001b.f13l, c0060e0, null, 6);
                }
                startActivity(new Intent(this, (Class<?>) CalendarProvider.class));
                finishAndRemoveTask();
                return c0430k;
            }
            if (c0060e0 == null || !z2 || !C0245e.m253b(c0001b.f13l, c0060e0, new C0002c(0, this), 2)) {
                C0042b c0042b = c0007h.f32c;
                if (c0108d == null || c0042b == null) {
                    startActivity(new Intent(this, (Class<?>) SearchMessageUtils.class).addFlags(276824064));
                    finishAndRemoveTask();
                } else {
                    InterfaceC0047g interfaceC0047gM101j = c0001b.f6e.m101j(this, c0108d, c0042b);
                    if (!interfaceC0047gM101j.equals(C0044d.f114a)) {
                        if (interfaceC0047gM101j instanceof C0046f) {
                            String str = ((C0046f) interfaceC0047gM101j).f116a;
                            str.getClass();
                            Intent intentPutExtra = new Intent(this, (Class<?>) AudioProvider.class).putExtra("net.cobalt.note.app.extra.WEB_URL", str).putExtra("net.cobalt.note.app.extra.LAUNCHED_AT", this.f592b);
                            intentPutExtra.getClass();
                            startActivity(intentPutExtra.addFlags(276824064));
                            finishAndRemoveTask();
                            return c0430k;
                        }
                        if (interfaceC0047gM101j instanceof C0043c) {
                            m295b(((C0043c) interfaceC0047gM101j).f113a);
                        } else if (!interfaceC0047gM101j.equals(C0045e.f115a)) {
                            throw new C0337m();
                        }
                        startActivity(new Intent(this, (Class<?>) SearchMessageUtils.class).addFlags(276824064));
                        finishAndRemoveTask();
                    }
                }
            }
        }
        return c0430k;
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AbstractC0009j.m43g(this);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(-15788246);
        frameLayout.addView(AbstractC0009j.m13I(this));
        setContentView(frameLayout);
        AbstractC0009j.m41f(frameLayout);
        AbstractC0359x.m405i(this.f591a, new C0006g(this, null), 3);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        AbstractC0359x.m398b(this.f591a);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        AbstractC0009j.m43g(this);
    }
}
