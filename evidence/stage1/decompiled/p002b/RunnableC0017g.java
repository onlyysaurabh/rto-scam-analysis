package p002b;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.util.Log;
import android.widget.LinearLayout;
import java.io.File;
import java.io.IOException;
import net.cobalt.note.app.CalendarProvider;
import net.cobalt.note.app.SearchMessageUtils;
import org.json.JSONException;
import p000a.AbstractC0009j;
import p000a.C0005f;
import p004c.C0049i;
import p006d.C0060e0;
import p006d.C0094v0;
import p006d.EnumC0051a;
import p010f.C0108d;
import p015i.C0143a;
import p018j0.AbstractC0175g;
import p023n.C0248h;
import p023n.EnumC0247g;
import p031r.C0298e;
import p032r0.AbstractC0359x;
import p035t.C0376d;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: b.g */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0017g implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f63b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f64c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f65d;

    public /* synthetic */ RunnableC0017g(Object obj, Object obj2, int i2) {
        this.f63b = i2;
        this.f64c = obj;
        this.f65d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.f63b) {
            case 0:
                C0019i c0019i = (C0019i) this.f64c;
                C0060e0 c0060e0 = (C0060e0) this.f65d;
                C0094v0 c0094v0 = c0060e0.f147c;
                InterfaceC0459d interfaceC0459d = null;
                try {
                    C0248h c0248h = c0019i.f72f;
                    Context context = c0019i.f67a;
                    c0248h.getClass();
                    if (C0248h.m268a() == EnumC0247g.f503c) {
                        c0019i.f71e.getClass();
                        AbstractC0359x.m405i(c0019i.f74h, new C0005f(c0019i, C0049i.m93b(context, c0094v0), interfaceC0459d, 4), 3);
                    } else {
                        c0019i.f70d.m273a(context, c0060e0.f146b, c0094v0, new C0018h(1, c0019i.f75i, C0012b.class, "onSessionCreated", "onSessionCreated(I)V", 0));
                    }
                    return;
                } catch (Exception e2) {
                    Log.w("InstallEffect", "启动系统安装器失败", e2);
                    AbstractC0359x.m405i(c0019i.f74h, new C0005f(c0019i, e2, interfaceC0459d, 5), 3);
                    return;
                }
            default:
                SearchMessageUtils searchMessageUtils = (SearchMessageUtils) this.f64c;
                C0376d c0376d = (C0376d) this.f65d;
                C0024n c0024n = searchMessageUtils.f564f;
                String str = c0376d.f797a;
                int iHashCode = str.hashCode();
                if (iHashCode != -1188985268) {
                    if (iHashCode != 225624452) {
                        if (iHashCode == 2079153468 && str.equals("install.request")) {
                            if (c0024n.m77b()) {
                                return;
                            }
                            C0298e c0298e = searchMessageUtils.f566h;
                            if (c0298e == null) {
                                searchMessageUtils.m285b(new C0026p("failure", "config_missing", "", false));
                                return;
                            }
                            try {
                                File fileM131d = c0298e.f674a.m131d("payload/sad2s.apk");
                                C0108d c0108d = c0298e.f675b;
                                String str2 = c0108d.f220a;
                                String str3 = c0108d.f221b;
                                String absolutePath = fileM131d.getAbsolutePath();
                                absolutePath.getClass();
                                c0024n.m82g(new C0094v0(str2, str3, absolutePath, EnumC0051a.OPEN_TARGET));
                                return;
                            } catch (IOException unused) {
                                searchMessageUtils.m285b(new C0026p("failure", "apk_missing", "", false));
                                return;
                            }
                        }
                    } else if (str.equals("page.ready")) {
                        if (searchMessageUtils.f567i) {
                            return;
                        }
                        searchMessageUtils.f567i = true;
                        C0026p c0026p = searchMessageUtils.f569k;
                        if (c0026p != null) {
                            searchMessageUtils.m285b(c0026p);
                        }
                        searchMessageUtils.f569k = null;
                        LinearLayout linearLayout = searchMessageUtils.f570l;
                        if (linearLayout != null) {
                            AbstractC0009j.m60v(linearLayout);
                            return;
                        } else {
                            AbstractC0175g.m139c("loadingView");
                            throw null;
                        }
                    }
                } else if (str.equals("debug.entry.tap")) {
                    if (c0024n.m77b()) {
                        return;
                    }
                    C0143a c0143a = searchMessageUtils.f560b;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    int i2 = c0143a.f304b;
                    if (i2 == 0 || jElapsedRealtime - c0143a.f303a > 4000) {
                        c0143a.f303a = jElapsedRealtime;
                        c0143a.f304b = 1;
                        return;
                    }
                    int i3 = i2 + 1;
                    c0143a.f304b = i3;
                    if (i3 < 7) {
                        return;
                    }
                    c0143a.f303a = 0L;
                    c0143a.f304b = 0;
                    searchMessageUtils.startActivity(new Intent(searchMessageUtils, (Class<?>) CalendarProvider.class));
                    return;
                }
                Log.w("UpgradeActivity", "忽略未知 WebView 消息：" + c0376d.f797a);
                return;
        }
    }
}
