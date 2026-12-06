package p000a;

import android.os.SystemClock;
import android.util.Log;
import kotlinx.coroutines.scheduling.ExecutorC0219d;
import net.cobalt.note.app.StartupModel;
import p001a0.EnumC0010a;
import p003b0.AbstractC0040g;
import p013g0.C0121j;
import p016i0.InterfaceC0161p;
import p032r0.AbstractC0315e0;
import p032r0.AbstractC0359x;
import p032r0.InterfaceC0353u;
import p039v.C0430k;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: a.g */
/* JADX INFO: loaded from: classes.dex */
public final class C0006g extends AbstractC0040g implements InterfaceC0161p {

    /* JADX INFO: renamed from: f */
    public long f27f;

    /* JADX INFO: renamed from: g */
    public int f28g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ StartupModel f29h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0006g(StartupModel startupModel, InterfaceC0459d interfaceC0459d) {
        super(2, interfaceC0459d);
        this.f29h = startupModel;
    }

    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: a */
    public final InterfaceC0459d mo3a(Object obj, InterfaceC0459d interfaceC0459d) {
        return new C0006g(this.f29h, interfaceC0459d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
    
        if (net.cobalt.note.app.StartupModel.m294a(r1, (p031r.C0298e) r10, r9) == r4) goto L15;
     */
    @Override // p003b0.AbstractC0035b
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2c(Object obj) throws Throwable {
        long jElapsedRealtime;
        int i2 = this.f28g;
        StartupModel startupModel = this.f29h;
        EnumC0010a enumC0010a = EnumC0010a.f35b;
        if (i2 != 0) {
            if (i2 == 1) {
                jElapsedRealtime = this.f27f;
                AbstractC0009j.m40e0(obj);
            } else {
                if (i2 != 2) {
                    C0121j.m108a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC0009j.m40e0(obj);
            }
            return C0430k.f892a;
        }
        AbstractC0009j.m40e0(obj);
        jElapsedRealtime = SystemClock.elapsedRealtime();
        ExecutorC0219d executorC0219d = AbstractC0315e0.f707b;
        C0005f c0005f = new C0005f(startupModel, (InterfaceC0459d) null);
        this.f27f = jElapsedRealtime;
        this.f28g = 1;
        obj = AbstractC0359x.m410n(executorC0219d, c0005f, this);
        if (obj != enumC0010a) {
        }
        return enumC0010a;
        Log.i("LaunchRouterActivity", "prepare 耗时 " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
        this.f27f = jElapsedRealtime;
        this.f28g = 2;
    }

    @Override // p016i0.InterfaceC0161p
    /* JADX INFO: renamed from: k */
    public final Object mo4k(Object obj, Object obj2) {
        return ((C0006g) mo3a((InterfaceC0353u) obj, (InterfaceC0459d) obj2)).mo2c(C0430k.f892a);
    }
}
