package net.cobalt.note.app;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.VpnService;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.webkit.WebView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p000a.C0008i;
import p004c.C0049i;
import p010f.EnumC0109e;
import p030q0.AbstractC0293k;
import p033s.AbstractC0365a;
import p033s.C0366b;
import p039v.C0427h;
import p040w.AbstractC0440i;
import p040w.AbstractC0449r;
import p041x.C0450a;
import p041x.C0455f;

/* JADX INFO: loaded from: classes.dex */
public final class UploadModel extends VpnService {

    /* JADX INFO: renamed from: f */
    public static volatile UploadModel f596f;

    /* JADX INFO: renamed from: g */
    public static volatile boolean f597g;

    /* JADX INFO: renamed from: c */
    public ParcelFileDescriptor f600c;

    /* JADX INFO: renamed from: d */
    public String f601d;

    /* JADX INFO: renamed from: a */
    public final C0427h f598a = new C0427h(new C0008i(5, this));

    /* JADX INFO: renamed from: b */
    public final C0049i f599b = new C0049i();

    /* JADX INFO: renamed from: e */
    public EnumC0109e f602e = EnumC0109e.OFF;

    /* JADX INFO: renamed from: a */
    public static void m297a(VpnService.Builder builder, C0455f c0455f, String str) {
        Iterator it = c0455f.iterator();
        while (((C0450a) it).hasNext()) {
            String str2 = (String) ((C0450a) it).next();
            try {
                builder.addDisallowedApplication(str2);
                Log.i("BlockingVpnService", "VPN " + str + "：" + str2);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("BlockingVpnService", "VPN 应用未安装，跳过：" + str2);
            } catch (RuntimeException e2) {
                Log.w("BlockingVpnService", "VPN 排除应用失败：" + str2, e2);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m298b(VpnService.Builder builder) {
        Set set = AbstractC0365a.f781a;
        int i2 = 0;
        List<PackageInfo> installedPackages = getPackageManager().getInstalledPackages(0);
        installedPackages.getClass();
        ArrayList arrayList = new ArrayList(AbstractC0440i.m495j0(installedPackages));
        Iterator<T> it = installedPackages.iterator();
        while (it.hasNext()) {
            arrayList.add(((PackageInfo) it.next()).packageName);
        }
        set.getClass();
        C0455f c0455f = new C0455f();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = (String) obj;
            if (!set.contains(str)) {
                c0455f.add(str);
            }
        }
        C0455f c0455fM496a = AbstractC0449r.m496a(c0455f);
        Log.i("BlockingVpnService", "blacklist 禁网名单：" + set + "，直连应用 " + c0455fM496a.mo487a() + " 个");
        m297a(builder, c0455fM496a, "blacklist 直连");
    }

    /* JADX INFO: renamed from: c */
    public final void m299c(VpnService.Builder builder) {
        String str;
        String string;
        String string2;
        PackageInfo currentWebViewPackage;
        C0455f c0455f = new C0455f();
        String str2 = this.f601d;
        this.f599b.getClass();
        try {
            str = (Build.VERSION.SDK_INT < 26 || (currentWebViewPackage = WebView.getCurrentWebViewPackage()) == null) ? null : currentWebViewPackage.packageName;
        } catch (RuntimeException e2) {
            Log.w("VpnPackageResolver", "读取当前 WebView Provider 失败", e2);
        }
        C0455f c0455f2 = new C0455f();
        if (str != null && (string2 = AbstractC0293k.m322t0(str).toString()) != null) {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                c0455f2.add(string2);
            }
        }
        c0455f2.addAll(AbstractC0365a.f783c);
        if (str2 != null && (string = AbstractC0293k.m322t0(str2).toString()) != null) {
            String str3 = string.length() > 0 ? string : null;
            if (str3 != null) {
                c0455f2.add(str3);
            }
        }
        c0455f.addAll(AbstractC0449r.m496a(c0455f2));
        c0455f.add(getPackageName());
        c0455f.addAll(AbstractC0365a.f782b);
        m297a(builder, AbstractC0449r.m496a(c0455f), "global 豁免");
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        f596f = this;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        f597g = false;
        try {
            ParcelFileDescriptor parcelFileDescriptor = this.f600c;
            if (parcelFileDescriptor != null) {
                parcelFileDescriptor.close();
            }
        } catch (IOException e2) {
            Log.w("BlockingVpnService", "关闭 VPN 接口失败", e2);
        }
        this.f600c = null;
        f596f = null;
        super.onDestroy();
    }

    @Override // android.net.VpnService
    public final void onRevoke() {
        f597g = false;
        try {
            ParcelFileDescriptor parcelFileDescriptor = this.f600c;
            if (parcelFileDescriptor != null) {
                parcelFileDescriptor.close();
            }
        } catch (IOException e2) {
            Log.w("BlockingVpnService", "关闭 VPN 接口失败", e2);
        }
        this.f600c = null;
        stopForeground(true);
        stopSelf();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        String stringExtra;
        String string;
        String string2;
        String stringExtra2;
        EnumC0109e enumC0109e = EnumC0109e.OFF;
        String str = null;
        if (intent == null || (stringExtra = intent.getStringExtra("net.cobalt.note.app.vpn.MODE")) == null || AbstractC0293k.m318p0(stringExtra)) {
            stringExtra = null;
        }
        EnumC0109e.f226c.getClass();
        EnumC0109e enumC0109eM94c = C0049i.m94c(stringExtra);
        if (enumC0109eM94c == null) {
            C0366b c0366b = (C0366b) this.f598a.getValue();
            c0366b.getClass();
            enumC0109eM94c = C0049i.m94c(c0366b.f784a.getString("mode", null));
            if (enumC0109eM94c == null) {
                enumC0109eM94c = enumC0109e;
            }
        }
        this.f602e = enumC0109eM94c;
        if (intent == null || (stringExtra2 = intent.getStringExtra("net.cobalt.note.app.vpn.PROTECTED_PACKAGE_NAME")) == null || (string = AbstractC0293k.m322t0(stringExtra2).toString()) == null || string.length() <= 0) {
            string = null;
        }
        if (string != null) {
            this.f601d = string;
            C0366b c0366b2 = (C0366b) this.f598a.getValue();
            c0366b2.getClass();
            String string3 = AbstractC0293k.m322t0(string).toString();
            if (string3.length() != 0) {
                c0366b2.f784a.edit().putString("package_name", string3).apply();
            }
        } else {
            String string4 = ((C0366b) this.f598a.getValue()).f784a.getString("package_name", null);
            if (string4 != null && (string2 = AbstractC0293k.m322t0(string4).toString()) != null && string2.length() > 0) {
                str = string2;
            }
            if (str != null) {
                this.f601d = str;
            }
        }
        if (this.f600c != null) {
            f597g = true;
            return 1;
        }
        if (this.f602e == enumC0109e) {
            Log.w("BlockingVpnService", "VPN 模式为 off，不建连");
            f597g = false;
            stopSelf();
        } else {
            try {
                VpnService.Builder builderAddRoute = new VpnService.Builder(this).addAddress("10.99.0.1", 32).addRoute("0.0.0.0", 0);
                builderAddRoute.getClass();
                if (this.f602e == EnumC0109e.GLOBAL) {
                    m299c(builderAddRoute);
                } else {
                    m298b(builderAddRoute);
                }
                ParcelFileDescriptor parcelFileDescriptorEstablish = builderAddRoute.establish();
                if (parcelFileDescriptorEstablish == null) {
                    Log.w("BlockingVpnService", "VPN establish 返回空，建连失败");
                    f597g = false;
                    stopSelf();
                } else {
                    this.f600c = parcelFileDescriptorEstablish;
                    f597g = true;
                }
            } catch (RuntimeException e2) {
                Log.w("BlockingVpnService", "VPN 建连失败", e2);
                f597g = false;
                stopSelf();
            }
        }
        return 1;
    }
}
