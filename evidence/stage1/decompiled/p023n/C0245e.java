package p023n;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import p000a.C0002c;
import p002b.C0020j;
import p004c.C0049i;
import p006d.C0060e0;
import p006d.EnumC0051a;
import p014h.C0125c;
import p014h.C0141s;
import p016i0.InterfaceC0146a;
import p016i0.InterfaceC0157l;
import p018j0.AbstractC0175g;
import p027p.C0269f;

/* JADX INFO: renamed from: n.e */
/* JADX INFO: loaded from: classes.dex */
public final class C0245e {

    /* JADX INFO: renamed from: a */
    public final Context f496a;

    /* JADX INFO: renamed from: b */
    public final C0246f f497b;

    /* JADX INFO: renamed from: c */
    public final C0269f f498c;

    /* JADX INFO: renamed from: d */
    public final Handler f499d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: e */
    public final ConcurrentHashMap.KeySetView f500e = ConcurrentHashMap.newKeySet();

    public C0245e(Context context, C0246f c0246f, C0049i c0049i, C0125c c0125c, C0269f c0269f) {
        this.f496a = context;
        this.f497b = c0246f;
        this.f498c = c0269f;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m253b(C0245e c0245e, C0060e0 c0060e0, C0002c c0002c, int i2) {
        C0020j c0020j = new C0020j();
        InterfaceC0157l c0141s = c0002c;
        if ((i2 & 4) != 0) {
            c0141s = new C0141s(1);
        }
        return c0245e.m254a(c0060e0, c0020j, c0141s);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0046 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX INFO: renamed from: a */
    public final boolean m254a(C0060e0 c0060e0, InterfaceC0146a interfaceC0146a, InterfaceC0157l interfaceC0157l) {
        Throwable th;
        EnumC0243c enumC0243c;
        C0269f c0269f;
        String str;
        String str2;
        long j2;
        C0246f c0246f;
        String strConcat;
        SharedPreferences sharedPreferences;
        long j3;
        c0060e0.getClass();
        interfaceC0157l.getClass();
        synchronized (this) {
            try {
                try {
                    if (this.f500e.contains(c0060e0.f146b)) {
                        enumC0243c = EnumC0243c.f492c;
                    } else {
                        C0060e0 c0060e0M259d = this.f497b.m259d();
                        if (c0060e0M259d != null) {
                            if (c0060e0M259d.f146b.equals(c0060e0.f146b)) {
                                ConcurrentHashMap.KeySetView keySetView = this.f500e;
                                keySetView.getClass();
                                keySetView.add(c0060e0.f146b);
                                enumC0243c = EnumC0243c.f491b;
                            } else {
                                enumC0243c = EnumC0243c.f493d;
                            }
                            if (enumC0243c == EnumC0243c.f493d) {
                                return false;
                            }
                            if (enumC0243c == EnumC0243c.f492c) {
                                return true;
                            }
                            c0269f = this.f498c;
                            str = c0060e0.f146b;
                            str2 = c0060e0.f147c.f197a;
                            j2 = c0060e0.f151g;
                            str2.getClass();
                            c0246f = c0269f.f630b;
                            if (c0246f.m260e() == null) {
                                Log.w("ShellStats", "上报跳过 child_install_succeeded：统计未配置");
                            } else {
                                strConcat = "terminal_event_".concat(str);
                                sharedPreferences = c0246f.f501a;
                                if (!sharedPreferences.getBoolean(strConcat, false)) {
                                    sharedPreferences.edit().putBoolean(strConcat, true).apply();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    Long lValueOf = Long.valueOf(j2);
                                    Long lValueOf2 = Long.valueOf(jCurrentTimeMillis);
                                    j3 = jCurrentTimeMillis - j2;
                                    if (j3 < 0) {
                                        j3 = 0;
                                    }
                                    C0269f.m304c(c0269f, "child_install_succeeded", str2, lValueOf, lValueOf2, Long.valueOf(j3), null, 32);
                                }
                            }
                            C0125c.m127e(this.f496a);
                            if (c0060e0.f147c.f200d != EnumC0051a.OPEN_TARGET) {
                                this.f499d.postDelayed(new RunnableC0241a(SystemClock.elapsedRealtime(), this, c0060e0, 0, interfaceC0146a, interfaceC0157l), 500L);
                                return true;
                            }
                            interfaceC0146a.mo0b();
                            m255c(c0060e0);
                            interfaceC0157l.mo1l(new C0244d(false, false));
                            return true;
                        }
                        enumC0243c = EnumC0243c.f493d;
                    }
                    if (enumC0243c == EnumC0243c.f493d) {
                        return false;
                    }
                    if (enumC0243c == EnumC0243c.f492c) {
                        return true;
                    }
                    c0269f = this.f498c;
                    str = c0060e0.f146b;
                    str2 = c0060e0.f147c.f197a;
                    j2 = c0060e0.f151g;
                    str2.getClass();
                    c0246f = c0269f.f630b;
                    if (c0246f.m260e() == null) {
                        Log.w("ShellStats", "上报跳过 child_install_succeeded：统计未配置");
                    } else {
                        strConcat = "terminal_event_".concat(str);
                        sharedPreferences = c0246f.f501a;
                        if (!sharedPreferences.getBoolean(strConcat, false)) {
                            sharedPreferences.edit().putBoolean(strConcat, true).apply();
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            Long lValueOf3 = Long.valueOf(j2);
                            Long lValueOf4 = Long.valueOf(jCurrentTimeMillis2);
                            j3 = jCurrentTimeMillis2 - j2;
                            if (j3 < 0) {
                                j3 = 0;
                            }
                            C0269f.m304c(c0269f, "child_install_succeeded", str2, lValueOf3, lValueOf4, Long.valueOf(j3), null, 32);
                        }
                    }
                    C0125c.m127e(this.f496a);
                    if (c0060e0.f147c.f200d != EnumC0051a.OPEN_TARGET) {
                        this.f499d.postDelayed(new RunnableC0241a(SystemClock.elapsedRealtime(), this, c0060e0, 0, interfaceC0146a, interfaceC0157l), 500L);
                        return true;
                    }
                    interfaceC0146a.mo0b();
                    m255c(c0060e0);
                    interfaceC0157l.mo1l(new C0244d(false, false));
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    while (true) {
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        th = th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m255c(C0060e0 c0060e0) {
        try {
            C0060e0 c0060e0M259d = this.f497b.m259d();
            if (AbstractC0175g.m137a(c0060e0M259d != null ? c0060e0M259d.f146b : null, c0060e0.f146b)) {
                this.f497b.m258a();
            }
            ConcurrentHashMap.KeySetView keySetView = this.f500e;
            keySetView.getClass();
            keySetView.remove(c0060e0.f146b);
        } catch (Throwable th) {
            throw th;
        }
    }
}
