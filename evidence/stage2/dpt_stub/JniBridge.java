package ayc.npxpndk.oyjnxuesz.shell;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class JniBridge {
    /* JADX INFO: renamed from: a */
    public static void m0a(String str) {
        String[] strArr = {"lib830f622c2304076e.so"};
        try {
            String strM5a = AbstractC0000a.m5a();
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            String str2 = File.separator;
            sb.append(str2);
            sb.append("dpt-libs");
            sb.append(str2);
            sb.append(strM5a);
            File[] fileArrListFiles = new File(sb.toString()).listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    String absolutePath = file.getAbsolutePath();
                    if (absolutePath.endsWith(File.separator + strArr[0])) {
                        System.load(absolutePath);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static native void cbde(ClassLoader classLoader);

    public static native void clinit();

    public static native void craoc(String str);

    public static native String gap();

    public static native String gdp();

    /* JADX INFO: renamed from: ia */
    public static native void m1ia();

    /* JADX INFO: renamed from: ra */
    public static native Object m2ra(String str);

    public static native String rapn();

    public static native String rcf();

    public static native void rde(ClassLoader classLoader, String str);
}
