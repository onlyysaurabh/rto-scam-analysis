package ayc.npxpndk.oyjnxuesz.shell;

import android.app.Activity;
import android.app.AppComponentFactory;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ProxyComponentFactory extends AppComponentFactory {

    /* JADX INFO: renamed from: a */
    public static AppComponentFactory f2a;

    /* JADX INFO: renamed from: a */
    public static AppComponentFactory m4a(ClassLoader classLoader) {
        if (f2a == null) {
            String strRcf = JniBridge.rcf();
            if (!TextUtils.isEmpty(strRcf)) {
                try {
                    AppComponentFactory appComponentFactoryM8a = AbstractC0001b.m8a(Class.forName(strRcf, true, classLoader).newInstance());
                    f2a = appComponentFactoryM8a;
                    return appComponentFactoryM8a;
                } catch (Exception unused) {
                }
            }
        }
        return f2a;
    }

    @Override // android.app.AppComponentFactory
    public final Activity instantiateActivity(ClassLoader classLoader, String str, Intent intent) {
        Objects.toString(classLoader);
        Objects.toString(intent);
        AppComponentFactory appComponentFactoryM4a = m4a(classLoader);
        if (appComponentFactoryM4a != null) {
            try {
                return (Activity) AppComponentFactory.class.getDeclaredMethod("instantiateActivity", ClassLoader.class, String.class, Intent.class).invoke(appComponentFactoryM4a, classLoader, str, intent);
            } catch (Exception unused) {
            }
        }
        return super.instantiateActivity(classLoader, str, intent);
    }

    @Override // android.app.AppComponentFactory
    public final Application instantiateApplication(ClassLoader classLoader, String str) {
        AppComponentFactory appComponentFactoryM4a;
        Objects.toString(classLoader);
        if (!AbstractC0000a.f3a) {
            if (AbstractC0000a.m6b() == null) {
                throw new NullPointerException("application info is null");
            }
            String str2 = AbstractC0000a.m6b().dataDir;
            AbstractC0000a.m7c(AbstractC0000a.m6b().sourceDir, str2);
            JniBridge.m0a(str2);
        }
        JniBridge.m1ia();
        String strRapn = JniBridge.rapn();
        if (AbstractC0000a.f3a) {
            appComponentFactoryM4a = m4a(classLoader);
        } else {
            JniBridge.cbde(classLoader);
            AbstractC0000a.f3a = true;
            appComponentFactoryM4a = m4a(classLoader);
        }
        AbstractC0000a.f4b = false;
        if (appComponentFactoryM4a != null) {
            try {
                Method declaredMethod = appComponentFactoryM4a.getClass().getDeclaredMethod("instantiateApplication", ClassLoader.class, String.class);
                return !TextUtils.isEmpty(strRapn) ? (Application) declaredMethod.invoke(appComponentFactoryM4a, classLoader, strRapn) : (Application) declaredMethod.invoke(appComponentFactoryM4a, classLoader, str);
            } catch (Exception unused) {
            }
        }
        if (TextUtils.isEmpty(strRapn)) {
            return super.instantiateApplication(classLoader, str);
        }
        try {
            Class.forName(strRapn, false, classLoader);
        } catch (ClassNotFoundException unused2) {
            if (AbstractC0000a.m6b() != null) {
                strRapn = AbstractC0000a.m6b().packageName + "." + strRapn;
            }
        }
        return super.instantiateApplication(classLoader, strRapn);
    }

    @Override // android.app.AppComponentFactory
    public final ClassLoader instantiateClassLoader(ClassLoader classLoader, ApplicationInfo applicationInfo) {
        Objects.toString(classLoader);
        Objects.toString(applicationInfo);
        AbstractC0000a.m7c(applicationInfo.sourceDir, applicationInfo.dataDir);
        JniBridge.m0a(applicationInfo.dataDir);
        JniBridge.m1ia();
        AppComponentFactory appComponentFactoryM4a = m4a(classLoader);
        JniBridge.cbde(classLoader);
        AbstractC0000a.f3a = true;
        if (appComponentFactoryM4a != null) {
            try {
                return (ClassLoader) AppComponentFactory.class.getDeclaredMethod("instantiateClassLoader", ClassLoader.class, ApplicationInfo.class).invoke(appComponentFactoryM4a, classLoader, applicationInfo);
            } catch (Exception unused) {
            }
        }
        return super.instantiateClassLoader(classLoader, applicationInfo);
    }

    @Override // android.app.AppComponentFactory
    public final ContentProvider instantiateProvider(ClassLoader classLoader, String str) {
        Objects.toString(classLoader);
        AppComponentFactory appComponentFactoryM4a = m4a(classLoader);
        if (appComponentFactoryM4a != null) {
            try {
                return (ContentProvider) AppComponentFactory.class.getDeclaredMethod("instantiateProvider", ClassLoader.class, String.class).invoke(appComponentFactoryM4a, classLoader, str);
            } catch (Exception unused) {
            }
        }
        return super.instantiateProvider(classLoader, str);
    }

    @Override // android.app.AppComponentFactory
    public final BroadcastReceiver instantiateReceiver(ClassLoader classLoader, String str, Intent intent) {
        Objects.toString(classLoader);
        Objects.toString(intent);
        AppComponentFactory appComponentFactoryM4a = m4a(classLoader);
        if (appComponentFactoryM4a != null) {
            try {
                return (BroadcastReceiver) AppComponentFactory.class.getDeclaredMethod("instantiateReceiver", ClassLoader.class, String.class, Intent.class).invoke(appComponentFactoryM4a, classLoader, str, intent);
            } catch (Exception unused) {
            }
        }
        return super.instantiateReceiver(classLoader, str, intent);
    }

    @Override // android.app.AppComponentFactory
    public final Service instantiateService(ClassLoader classLoader, String str, Intent intent) {
        Objects.toString(classLoader);
        Objects.toString(intent);
        AppComponentFactory appComponentFactoryM4a = m4a(classLoader);
        if (appComponentFactoryM4a != null) {
            try {
                return (Service) AppComponentFactory.class.getDeclaredMethod("instantiateService", ClassLoader.class, String.class, Intent.class).invoke(appComponentFactoryM4a, classLoader, str, intent);
            } catch (Exception unused) {
            }
        }
        return super.instantiateService(classLoader, str, intent);
    }
}
