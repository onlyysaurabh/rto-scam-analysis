package p027p;

import android.app.ActivityManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.util.DisplayMetrics;
import android.util.Log;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import net.cobalt.note.app.SystemFactory;
import org.json.JSONArray;
import org.json.JSONObject;
import p000a.AbstractC0009j;
import p012g.C0111a;
import p023n.C0246f;
import p039v.C0424e;
import p039v.C0425f;
import p040w.AbstractC0449r;

/* JADX INFO: renamed from: p.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0269f {

    /* JADX INFO: renamed from: d */
    public static final Set f628d = AbstractC0449r.m500e("shell_opened", "child_install_succeeded", "child_install_failed", "child_install_cancelled");

    /* JADX INFO: renamed from: a */
    public final Context f629a;

    /* JADX INFO: renamed from: b */
    public final C0246f f630b;

    /* JADX INFO: renamed from: c */
    public final C0246f f631c;

    public C0269f(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f629a = applicationContext;
        applicationContext.getClass();
        this.f630b = new C0246f(applicationContext, 1);
        this.f631c = new C0246f(applicationContext, 2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c */
    public static boolean m304c(C0269f c0269f, String str, String str2, Long l2, Long l3, Long l4, String str3, int i2) {
        Long l5 = (i2 & 4) != 0 ? null : l2;
        Long l6 = (i2 & 8) != 0 ? null : l3;
        Long l7 = (i2 & 16) != 0 ? null : l4;
        String str4 = (i2 & 32) != 0 ? null : str3;
        c0269f.getClass();
        Log.i("ShellStats", "入队事件：" + str + "，childPackageName=" + str2);
        C0111a c0111aM260e = c0269f.f630b.m260e();
        if (c0111aM260e == null) {
            Log.w("ShellStats", "storedConfig 为空，事件 " + str + " 无法入队");
            return false;
        }
        Context context = c0269f.f629a;
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        DisplayMetrics displayMetrics = applicationContext.getResources().getDisplayMetrics();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) applicationContext.getSystemService(ActivityManager.class);
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        String str5 = Build.BRAND;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = Build.MODEL;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = Build.VERSION.RELEASE;
        String str8 = str7 == null ? "" : str7;
        int i3 = Build.VERSION.SDK_INT;
        String str9 = Build.MANUFACTURER;
        Long l8 = l5;
        String str10 = str9 == null ? "" : str9;
        String str11 = Build.PRODUCT;
        Long l9 = l6;
        String str12 = str11 == null ? "" : str11;
        String str13 = Build.HARDWARE;
        Long l10 = l7;
        String str14 = str13 == null ? "" : str13;
        String[] strArr = Build.SUPPORTED_ABIS;
        strArr.getClass();
        String str15 = str4;
        String str16 = str14;
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        String str17 = str12;
        int length = strArr.length;
        String str18 = str10;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int i6 = length;
            String str19 = strArr[i4];
            int i7 = i4;
            int i8 = i5 + 1;
            if (i8 > 1) {
                sb.append((CharSequence) ",");
            }
            AbstractC0009j.m37d(sb, str19, null);
            i5 = i8;
            i4 = i7 + 1;
            length = i6;
        }
        sb.append((CharSequence) "");
        String string = sb.toString();
        String str20 = Build.VERSION.SECURITY_PATCH;
        String str21 = str20 != null ? str20 : "";
        String strM303a = C0267d.m303a(context);
        String languageTag = Locale.getDefault().toLanguageTag();
        languageTag.getClass();
        String id = TimeZone.getDefault().getID();
        id.getClass();
        long j2 = memoryInfo.totalMem / 1048576;
        long totalBytes = new StatFs(Environment.getDataDirectory().getPath()).getTotalBytes() / 1048576;
        int i9 = displayMetrics.widthPixels;
        int i10 = displayMetrics.heightPixels;
        int i11 = displayMetrics.densityDpi;
        String string2 = UUID.randomUUID().toString();
        string2.getClass();
        String str22 = c0111aM260e.f233b;
        String str23 = c0111aM260e.f234c;
        String strM42f0 = AbstractC0009j.m42f0(System.currentTimeMillis());
        String strM42f1 = l8 != null ? AbstractC0009j.m42f0(l8.longValue()) : null;
        String strM42f2 = l9 != null ? AbstractC0009j.m42f0(l9.longValue()) : null;
        str2.getClass();
        Log.i("ShellStats", "事件已写入 outbox：eventId=" + string2 + "，apiUrl=" + c0111aM260e.f232a);
        C0246f c0246f = c0269f.f631c;
        String str24 = c0111aM260e.f232a;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("schemaVersion", 1);
        jSONObject.put("eventId", string2);
        jSONObject.put("event", str);
        jSONObject.put("jobId", str22);
        jSONObject.put("jobName", str23);
        jSONObject.put("deviceId", strM303a);
        jSONObject.put("childPackageName", str2);
        jSONObject.put("occurredAt", strM42f0);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("brand", str5);
        jSONObject2.put("model", str6);
        jSONObject2.put("androidVersion", str8);
        jSONObject2.put("sdkInt", i3);
        jSONObject2.put("manufacturer", str18);
        jSONObject2.put("product", str17);
        jSONObject2.put("hardware", str16);
        jSONObject2.put("abis", string);
        jSONObject2.put("securityPatch", str21);
        jSONObject2.put("androidId", strM303a);
        jSONObject2.put("language", languageTag);
        jSONObject2.put("timezone", id);
        jSONObject2.put("totalMemMb", j2);
        jSONObject2.put("storageCapacityMb", totalBytes);
        jSONObject2.put("screenWidthPx", i9);
        jSONObject2.put("screenHeightPx", i10);
        jSONObject2.put("densityDpi", i11);
        jSONObject.put("device", jSONObject2);
        String str25 = strM42f1;
        if (str25 != null) {
            jSONObject.put("installStartedAt", str25);
        }
        if (strM42f2 != null) {
            jSONObject.put("installedAt", strM42f2);
        }
        if (l10 != null) {
            jSONObject.put("installDurationMs", l10.longValue());
        }
        if (str15 != null) {
            jSONObject.put("failureReason", str15);
        }
        String string3 = jSONObject.toString();
        string3.getClass();
        synchronized (c0246f) {
            JSONArray jSONArrayM261f = c0246f.m261f("pending");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("eventId", string2);
            jSONObject3.put("apiUrl", str24);
            jSONObject3.put("body", string3);
            jSONArrayM261f.put(jSONObject3);
            c0246f.m267l("pending", jSONArrayM261f);
        }
        Log.i("ShellStats", "outbox 待发送数量=" + c0269f.f631c.m263h());
        c0269f.m307d();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m305a(C0111a c0111a, String str) {
        str.getClass();
        Log.i("ShellStats", "configure 开始：childPackageName=".concat(str));
        if (c0111a == null) {
            Log.w("ShellStats", "configure 跳过：vault-config.json 未配置 stats（检查工单是否填写 compose.config.stats.apiUrl）");
            return;
        }
        String str2 = c0111a.f234c;
        String str3 = c0111a.f233b;
        String str4 = c0111a.f232a;
        Log.i("ShellStats", "configure 收到 stats：apiUrl=" + str4 + "，jobId=" + str3 + "，jobName=" + str2);
        C0246f c0246f = this.f630b;
        c0246f.getClass();
        SharedPreferences sharedPreferences = c0246f.f501a;
        c0246f.m266k(str4, str3, str2);
        if (!sharedPreferences.getBoolean("shell_opened_reported", false)) {
            Log.i("ShellStats", "首次启动：开始上报 shell_opened");
            if (m304c(this, "shell_opened", str, null, null, null, null, 60)) {
                sharedPreferences.edit().putBoolean("shell_opened_reported", true).apply();
                return;
            }
            return;
        }
        Log.i("ShellStats", "shell_opened 已上报过（flag=true），本次跳过");
        int iM263h = this.f631c.m263h();
        if (iM263h > 0) {
            Log.i("ShellStats", "outbox 存在滞留事件 " + iM263h + " 条，补发一次调度");
            m307d();
        }
    }

    /* JADX INFO: renamed from: b */
    public final C0266c m306b() {
        int length;
        C0270g c0270gM264i = this.f630b.m264i();
        String str = c0270gM264i.f632a;
        String str2 = c0270gM264i.f633b;
        String str3 = c0270gM264i.f634c;
        Context context = this.f629a;
        context.getClass();
        String strM303a = C0267d.m303a(context);
        boolean z2 = this.f630b.f501a.getBoolean("shell_opened_reported", false);
        int iM263h = this.f631c.m263h();
        C0246f c0246f = this.f631c;
        synchronized (c0246f) {
            length = c0246f.m261f("failed").length();
        }
        return new C0266c(str, str2, str3, strM303a, z2, iM263h, length);
    }

    /* JADX INFO: renamed from: d */
    public final void m307d() {
        Object c0424e;
        Log.i("ShellStats", "scheduleUpload 开始");
        Context context = this.f629a;
        context.getClass();
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService(JobScheduler.class);
        if (jobScheduler == null) {
            Log.w("ShellStats", "JobScheduler 不可用，事件留在 outbox 等待下次启动补发");
        } else {
            try {
                c0424e = Integer.valueOf(jobScheduler.schedule(new JobInfo.Builder(7101, new ComponentName(context, (Class<?>) SystemFactory.class)).setRequiredNetworkType(0).setBackoffCriteria(30000L, 1).setPersisted(true).build()));
            } catch (Throwable th) {
                c0424e = new C0424e(th);
            }
            Throwable thM486a = C0425f.m486a(c0424e);
            if (thM486a == null) {
                int iIntValue = ((Number) c0424e).intValue();
                if (iIntValue != 1) {
                    Log.w("ShellStats", "统计任务调度被系统拒绝：result=" + iIntValue);
                }
            } else {
                Log.w("ShellStats", "统计任务调度失败", thM486a);
            }
        }
        Log.i("ShellStats", "已提交后台任务，由 JobService 自行判网后执行");
    }
}
