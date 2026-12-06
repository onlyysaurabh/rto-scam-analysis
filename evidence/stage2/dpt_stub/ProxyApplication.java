package ayc.npxpndk.oyjnxuesz.shell;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ProxyApplication extends Application {

    /* JADX INFO: renamed from: a */
    public String f0a = "";

    /* JADX INFO: renamed from: b */
    public Application f1b = null;

    /* JADX INFO: renamed from: a */
    public final void m3a() {
        if (!AbstractC0000a.f4b || TextUtils.isEmpty(this.f0a)) {
            return;
        }
        Application application = (Application) JniBridge.m2ra(this.f0a);
        this.f1b = application;
        application.getClass();
        JniBridge.craoc(this.f0a);
        AbstractC0000a.f4b = false;
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        Objects.toString(context.getClassLoader());
        if (!AbstractC0000a.f3a) {
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            if (applicationInfo == null) {
                throw new NullPointerException("application info is null");
            }
            AbstractC0000a.m7c(applicationInfo.sourceDir, applicationInfo.dataDir);
            JniBridge.m0a(applicationInfo.dataDir);
            JniBridge.m1ia();
            JniBridge.cbde(context.getClassLoader());
            AbstractC0000a.f3a = true;
        }
        this.f0a = JniBridge.rapn();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createPackageContext(String str, int i) {
        if (TextUtils.isEmpty(this.f0a)) {
            return super.createPackageContext(str, i);
        }
        m3a();
        return this.f1b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getPackageName() {
        return !TextUtils.isEmpty(this.f0a) ? "" : super.getPackageName();
    }

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        m3a();
    }
}
