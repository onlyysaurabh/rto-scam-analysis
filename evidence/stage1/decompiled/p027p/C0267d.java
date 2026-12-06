package p027p;

import android.content.Context;
import android.content.SharedPreferences;
import android.provider.Settings;
import android.util.Log;
import java.util.UUID;
import p030q0.AbstractC0293k;

/* JADX INFO: renamed from: p.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0267d {

    /* JADX INFO: renamed from: a */
    public static final C0267d f624a = new C0267d();

    /* JADX INFO: renamed from: a */
    public static String m303a(Context context) {
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        String string = Settings.Secure.getString(applicationContext.getContentResolver(), "android_id");
        if (string == null) {
            string = "";
        }
        if (string.length() != 0) {
            return string;
        }
        synchronized (f624a) {
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("shell_stats_device", 0);
            String string2 = sharedPreferences.getString("fallback_android_id", null);
            if (string2 != null) {
                String str = string2.length() > 0 ? string2 : null;
                if (str != null) {
                    return str;
                }
            }
            String string3 = UUID.randomUUID().toString();
            string3.getClass();
            String strConcat = "fallback-".concat(AbstractC0293k.m319q0(string3, "-", ""));
            Log.w("ShellStats", "系统 ANDROID_ID 不可用，生成并持久化替代设备 ID：".concat(strConcat));
            sharedPreferences.edit().putString("fallback_android_id", strConcat).apply();
            return strConcat;
        }
    }
}
