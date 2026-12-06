package p004c;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import android.view.accessibility.AccessibilityManager;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import net.cobalt.note.app.NotificationClient;
import p000a.AbstractC0009j;
import p005c0.C0050a;
import p006d.C0094v0;
import p008e.C0101a;
import p008e.C0102b;
import p008e.C0103c;
import p010f.C0107c;
import p010f.C0108d;
import p010f.EnumC0106b;
import p010f.EnumC0109e;
import p013g0.AbstractC0122k;
import p013g0.C0121j;
import p014h.C0130h;
import p014h.C0131i;
import p018j0.AbstractC0175g;
import p019l.C0229a;
import p019l.C0230b;
import p025o.C0258a;
import p025o.C0259b;
import p025o.C0260c;
import p025o.C0262e;
import p025o.InterfaceC0261d;
import p030q0.AbstractC0293k;
import p032r0.C0337m;
import p039v.C0424e;
import p039v.C0425f;
import p040w.AbstractC0438g;
import p040w.C0432a;
import p040w.C0446o;

/* JADX INFO: renamed from: c.i */
/* JADX INFO: loaded from: classes.dex */
public final class C0049i {
    /* JADX INFO: renamed from: a */
    public static String m92a(Drawable drawable) {
        Drawable drawableMutate;
        Drawable drawableNewDrawable;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(192, 192, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null || (drawableNewDrawable = constantState.newDrawable()) == null || (drawableMutate = drawableNewDrawable.mutate()) == null) {
                drawableMutate = drawable.mutate();
                drawableMutate.getClass();
            }
            drawableMutate.setBounds(0, 0, 192, 192);
            drawableMutate.draw(new Canvas(bitmapCreateBitmap));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                if (!bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream)) {
                    throw new IllegalStateException("无法编码 APK 图标");
                }
                String str = "data:image/png;base64," + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                byteArrayOutputStream.close();
                bitmapCreateBitmap.recycle();
                return str;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC0009j.m49k(byteArrayOutputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            bitmapCreateBitmap.recycle();
            throw th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Intent m93b(Context context, C0094v0 c0094v0) throws IOException {
        Object c0424e;
        String str;
        String str2 = c0094v0.f199c;
        File file = new File(str2);
        if (!file.isFile() || !file.canRead() || file.length() <= 0) {
            throw new IOException("APK 文件为空或不可读取：".concat(str2));
        }
        Context applicationContext = context.getApplicationContext();
        Set set = NotificationClient.f557a;
        applicationContext.getClass();
        File canonicalFile = applicationContext.getCacheDir().getCanonicalFile();
        File canonicalFile2 = file.getCanonicalFile();
        try {
            canonicalFile2.getClass();
            canonicalFile.getClass();
            c0424e = AbstractC0122k.m117l0(canonicalFile2, canonicalFile).getPath();
        } catch (Throwable th) {
            c0424e = new C0424e(th);
        }
        if (c0424e instanceof C0424e) {
            c0424e = "";
        }
        String str3 = (String) c0424e;
        str3.getClass();
        List listM320r0 = AbstractC0293k.m320r0(str3, new char[]{File.separatorChar});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM320r0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() >= 2) {
            Set set2 = NotificationClient.f557a;
            if (arrayList.isEmpty()) {
                throw new NoSuchElementException("List is empty.");
            }
            if (set2.contains(arrayList.get(0))) {
                Uri.Builder builderAuthority = new Uri.Builder().scheme("content").authority(applicationContext.getPackageName() + ".shell.fileprovider");
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    builderAuthority.appendPath((String) obj2);
                }
                Uri uriBuild = builderAuthority.build();
                uriBuild.getClass();
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(uriBuild, "application/vnd.android.package-archive");
                intent.putExtra("android.intent.extra.RETURN_RESULT", true);
                intent.addFlags(67108865);
                List<ResolveInfo> listQueryIntentActivities = applicationContext.getPackageManager().queryIntentActivities(intent, 0);
                listQueryIntentActivities.getClass();
                Iterator<T> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
                    if (activityInfo != null && (str = activityInfo.packageName) != null) {
                        applicationContext.grantUriPermission(str, uriBuild, 1);
                    }
                }
                return intent;
            }
        }
        C0121j.m111d("共享文件必须位于 cacheDir 的可共享目录：", file.getAbsolutePath());
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static EnumC0109e m94c(String str) {
        Object lowerCase;
        Object next;
        String str2;
        String string;
        C0050a c0050a = EnumC0109e.f229f;
        c0050a.getClass();
        C0432a c0432a = new C0432a(c0050a);
        do {
            lowerCase = null;
            if (c0432a.hasNext()) {
                next = c0432a.next();
                str2 = ((EnumC0109e) next).f230b;
                if (str != null && (string = AbstractC0293k.m322t0(str).toString()) != null) {
                    Locale locale = Locale.US;
                    locale.getClass();
                    lowerCase = string.toLowerCase(locale);
                    lowerCase.getClass();
                }
            }
            return (EnumC0109e) lowerCase;
        } while (!str2.equals(lowerCase));
        lowerCase = next;
        return (EnumC0109e) lowerCase;
    }

    /* JADX INFO: renamed from: d */
    public static C0262e m95d(Context context, String str) {
        PackageInfo packageInfo;
        context.getClass();
        str.getClass();
        try {
            PackageManager packageManager = context.getPackageManager();
            packageManager.getClass();
            if (Build.VERSION.SDK_INT >= 33) {
                packageInfo = packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L));
                packageInfo.getClass();
            } else {
                packageInfo = packageManager.getPackageInfo(str, 0);
                packageInfo.getClass();
            }
            return new C0262e(packageInfo.lastUpdateTime);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m96e(Context context, String str, C0262e c0262e) {
        context.getClass();
        str.getClass();
        C0262e c0262eM95d = m95d(context, str);
        if (c0262eM95d == null) {
            return false;
        }
        return c0262e == null || c0262eM95d.f610a != c0262e.f610a;
    }

    /* JADX INFO: renamed from: g */
    public static C0230b m97g(Context context, File file) throws IOException {
        Object c0424e;
        Object c0424e2;
        Object c0424e3;
        String str;
        C0229a c0229a;
        context.getClass();
        if (!file.isFile() || !file.canRead() || file.length() <= 0) {
            throw new IOException("APK 文件为空或不可读取");
        }
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        PackageInfo packageArchiveInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageArchiveInfo(absolutePath, PackageManager.PackageInfoFlags.of(513L)) : packageManager.getPackageArchiveInfo(absolutePath, (int) 513);
        if (packageArchiveInfo == null) {
            throw new IOException("无法解析 APK 信息");
        }
        ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
        if (applicationInfo == null) {
            throw new IOException("APK 缺少 application 信息");
        }
        String[] strArr = packageArchiveInfo.splitNames;
        if (strArr != null && strArr.length != 0) {
            throw new IOException("仅支持可独立安装的单体 APK");
        }
        applicationInfo.sourceDir = file.getAbsolutePath();
        applicationInfo.publicSourceDir = file.getAbsolutePath();
        String str2 = packageArchiveInfo.packageName;
        String string = str2 != null ? AbstractC0293k.m322t0(str2).toString() : null;
        String str3 = string == null ? "" : string;
        if (str3.length() == 0) {
            throw new IOException("APK 缺少包名");
        }
        try {
            c0424e = AbstractC0293k.m322t0(packageManager.getApplicationLabel(applicationInfo).toString()).toString();
        } catch (Throwable th) {
            c0424e = new C0424e(th);
        }
        if (c0424e instanceof C0424e) {
            c0424e = "";
        }
        CharSequence charSequence = (CharSequence) c0424e;
        if (charSequence.length() == 0) {
            charSequence = str3;
        }
        String str4 = (String) charSequence;
        try {
            c0424e2 = applicationInfo.loadIcon(packageManager);
        } catch (Throwable th2) {
            c0424e2 = new C0424e(th2);
        }
        Drawable drawable = (Drawable) (C0425f.m486a(c0424e2) == null ? c0424e2 : packageManager.getDefaultActivityIcon());
        if (c0424e2 instanceof C0424e) {
            c0424e2 = null;
        }
        Drawable drawable2 = (Drawable) c0424e2;
        if (drawable2 != null) {
            try {
                c0424e3 = m92a(drawable2);
            } catch (Throwable th3) {
                c0424e3 = new C0424e(th3);
            }
            if (c0424e3 instanceof C0424e) {
                c0424e3 = "";
            }
            str = (String) c0424e3;
        } else {
            str = null;
        }
        String str5 = str == null ? "" : str;
        String str6 = packageArchiveInfo.versionName;
        String string2 = str6 != null ? AbstractC0293k.m322t0(str6).toString() : null;
        String str7 = string2 == null ? "" : string2;
        long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageArchiveInfo.getLongVersionCode() : packageArchiveInfo.versionCode;
        long length = file.length();
        drawable.getClass();
        ActivityInfo[] activityInfoArr = packageArchiveInfo.activities;
        int i2 = 0;
        if (activityInfoArr == null) {
            activityInfoArr = new ActivityInfo[0];
        }
        ArrayList arrayList = new ArrayList();
        int length2 = activityInfoArr.length;
        while (i2 < length2) {
            ActivityInfo activityInfo = activityInfoArr[i2];
            String str8 = activityInfo.name;
            String string3 = str8 != null ? AbstractC0293k.m322t0(str8).toString() : null;
            if (string3 == null) {
                string3 = "";
            }
            if (string3.length() == 0) {
                i2 = i2;
                c0229a = null;
            } else {
                String string4 = AbstractC0293k.m322t0(string3).toString();
                if (AbstractC0293k.m321s0(string4, '.')) {
                    string4 = str3.concat(string4);
                } else {
                    if (!AbstractC0293k.m311i0(string4, '.')) {
                        string4 = str3 + "." + string4;
                    }
                    c0229a = new C0229a(string4, activityInfo.exported, activityInfo.enabled);
                }
                c0229a = new C0229a(string4, activityInfo.exported, activityInfo.enabled);
            }
            if (c0229a != null) {
                arrayList.add(c0229a);
            }
            i2++;
            activityInfoArr = activityInfoArr;
        }
        return new C0230b(file, str4, str3, str7, longVersionCode, length, drawable, str5, AbstractC0438g.m491m0(arrayList, new C0131i(new C0131i(new C0130h(1), 2), 1)));
    }

    /* JADX INFO: renamed from: h */
    public static InterfaceC0261d m98h(Context context, C0108d c0108d) {
        c0108d.getClass();
        String str = c0108d.f220a;
        Intent intentM99i = m99i(context, c0108d);
        if (intentM99i == null) {
            Log.w("TargetAppLauncher", "无法解析目标包启动 Intent：" + str);
            return C0260c.f609a;
        }
        try {
            context.startActivity(intentM99i);
            return C0259b.f608a;
        } catch (Exception e2) {
            Log.w("TargetAppLauncher", "拉起目标包失败：" + str, e2);
            return new C0258a(e2);
        }
    }

    /* JADX INFO: renamed from: i */
    public static Intent m99i(Context context, C0108d c0108d) {
        Intent intentAddFlags;
        List<ResolveInfo> listQueryIntentActivities;
        ActivityInfo activityInfo;
        c0108d.getClass();
        String str = c0108d.f220a;
        String str2 = c0108d.f221b;
        String string = str2 != null ? AbstractC0293k.m322t0(str2).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            intentAddFlags = null;
        } else {
            Intent intentAddCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER");
            if (AbstractC0293k.m321s0(string, '.')) {
                string = str + string;
            } else if (!AbstractC0293k.m311i0(string, '.')) {
                string = str + "." + string;
            }
            intentAddFlags = intentAddCategory.setClassName(str, string).addFlags(268435456);
        }
        if (intentAddFlags != null) {
            if (intentAddFlags.resolveActivity(context.getPackageManager()) == null) {
                intentAddFlags = null;
            }
            if (intentAddFlags != null) {
                return intentAddFlags;
            }
        }
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage != null) {
            return launchIntentForPackage.addFlags(268435456);
        }
        Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(str);
        intent.getClass();
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        try {
            listQueryIntentActivities = Build.VERSION.SDK_INT >= 33 ? packageManager.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0L)) : packageManager.queryIntentActivities(intent, 0);
            listQueryIntentActivities.getClass();
        } catch (RuntimeException e2) {
            Log.w("TargetAppLauncher", "查询目标包启动 Activity 失败", e2);
            listQueryIntentActivities = C0446o.f902b;
        }
        ResolveInfo resolveInfo = listQueryIntentActivities.isEmpty() ? null : listQueryIntentActivities.get(0);
        if (resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null) {
            return null;
        }
        return new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setClassName(activityInfo.packageName, activityInfo.name).addFlags(268435456);
    }

    /* JADX INFO: renamed from: f */
    public C0042b m100f(Context context, C0108d c0108d) {
        ResolveInfo resolveInfo;
        ServiceInfo serviceInfo;
        c0108d.getClass();
        String str = c0108d.f220a;
        str.getClass();
        boolean z2 = false;
        boolean z3 = m95d(context, str) != null;
        if (z3 && c0108d.f224e.f217a == EnumC0106b.f215d) {
            AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService(AccessibilityManager.class);
            if (accessibilityManager == null) {
                Log.w("AccessibilityProbe", "无障碍服务不可用，按未启用处理");
            } else {
                try {
                    List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
                    enabledAccessibilityServiceList.getClass();
                    if (!enabledAccessibilityServiceList.isEmpty()) {
                        for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                            if (AbstractC0175g.m137a((accessibilityServiceInfo == null || (resolveInfo = accessibilityServiceInfo.getResolveInfo()) == null || (serviceInfo = resolveInfo.serviceInfo) == null) ? null : serviceInfo.packageName, str)) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                } catch (RuntimeException e2) {
                    Log.w("AccessibilityProbe", "读取已启用无障碍服务失败，按未启用处理", e2);
                }
            }
        }
        return new C0042b(z3, z2);
    }

    /* JADX INFO: renamed from: j */
    public InterfaceC0047g m101j(Activity activity, C0108d c0108d, C0042b c0042b) {
        Object c0103c;
        EnumC0041a enumC0041a;
        c0108d.getClass();
        c0042b.getClass();
        C0107c c0107c = c0108d.f224e;
        boolean z2 = c0042b.f111a;
        boolean z3 = c0042b.f112b;
        c0107c.getClass();
        C0102b c0102b = C0102b.f209a;
        C0101a c0101a = C0101a.f208a;
        if (!z2) {
            c0103c = c0102b;
        } else if (c0107c.f217a != EnumC0106b.f214c && z3) {
            String str = c0107c.f218b;
            if (str == null) {
                C0121j.m108a("launch.mode=accessibility-web 缺少 webUrl");
                return null;
            }
            c0103c = new C0103c(str);
        } else {
            c0103c = c0101a;
        }
        if (c0103c.equals(c0102b)) {
            return C0045e.f115a;
        }
        if (!c0103c.equals(c0101a)) {
            if (c0103c instanceof C0103c) {
                return new C0046f(((C0103c) c0103c).f210a);
            }
            throw new C0337m();
        }
        InterfaceC0261d interfaceC0261dM98h = m98h(activity, c0108d);
        if (interfaceC0261dM98h.equals(C0259b.f608a)) {
            enumC0041a = null;
        } else if (interfaceC0261dM98h.equals(C0260c.f609a)) {
            enumC0041a = EnumC0041a.f108b;
        } else {
            if (!(interfaceC0261dM98h instanceof C0258a)) {
                throw new C0337m();
            }
            enumC0041a = EnumC0041a.f109c;
        }
        return (enumC0041a == null ? -1 : AbstractC0048h.f117a[enumC0041a.ordinal()]) == -1 ? C0044d.f114a : new C0043c(enumC0041a);
    }
}
