package ayc.npxpndk.oyjnxuesz.shell;

import android.content.pm.ApplicationInfo;
import android.system.ErrnoException;
import android.system.Os;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.lang.reflect.Field;
import java.util.Enumeration;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: ayc.npxpndk.oyjnxuesz.shell.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0000a {

    /* JADX INFO: renamed from: a */
    public static volatile boolean f3a = false;

    /* JADX INFO: renamed from: b */
    public static volatile boolean f4b = true;

    /* JADX INFO: renamed from: a */
    public static String m5a() {
        try {
            Class<?> cls = Class.forName("dalvik.system.VMRuntime");
            return (String) cls.getDeclaredMethod("vmInstructionSet", null).invoke(cls.getDeclaredMethod("getRuntime", null).invoke(null, null), null);
        } catch (Exception e) {
            e.printStackTrace();
            return "arm64";
        }
    }

    /* JADX INFO: renamed from: b */
    public static ApplicationInfo m6b() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Field declaredField = cls.getDeclaredField("sCurrentActivityThread");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Field declaredField2 = cls.getDeclaredField("mBoundApplication");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Field declaredField3 = obj2.getClass().getDeclaredField("appInfo");
            declaredField3.setAccessible(true);
            return (ApplicationInfo) declaredField3.get(obj2);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m7c(String str, String str2) {
        String strM5a = m5a();
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        String str3 = File.separator;
        sb.append(str3);
        sb.append("dpt-libs");
        sb.append(str3);
        sb.append(strM5a);
        String str4 = "assets/vwwwwwvwww/" + strM5a + "/lib830f622c2304076e.so";
        String absolutePath = new File(sb.toString()).getAbsolutePath();
        System.currentTimeMillis();
        File file = new File(absolutePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(absolutePath + str3 + "lib830f622c2304076e.so");
        long value = 0;
        if (file2.exists()) {
            try {
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    CheckedInputStream checkedInputStream = new CheckedInputStream(fileInputStream, new CRC32());
                    try {
                        while (checkedInputStream.read(new byte[4096]) != -1) {
                        }
                        value = checkedInputStream.getChecksum().getValue();
                        checkedInputStream.close();
                        fileInputStream.close();
                    } catch (Throwable th) {
                        try {
                            checkedInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable unused) {
            }
        }
        try {
            ZipFile zipFile = new ZipFile(str);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                    if (zipEntryNextElement.getName().equals(str4) && value != zipEntryNextElement.getCrc()) {
                        byte[] bArr = new byte[4096];
                        if (file2.exists()) {
                            file2.setWritable(true);
                        }
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        try {
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                            try {
                                BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntryNextElement));
                                while (true) {
                                    try {
                                        int i = bufferedInputStream.read(bArr);
                                        if (i == -1) {
                                            break;
                                        } else {
                                            bufferedOutputStream.write(bArr, 0, i);
                                        }
                                    } catch (Throwable th5) {
                                        try {
                                            bufferedInputStream.close();
                                        } catch (Throwable th6) {
                                            th5.addSuppressed(th6);
                                        }
                                        throw th5;
                                    }
                                    try {
                                        bufferedOutputStream.close();
                                    } catch (Throwable th7) {
                                        th.addSuppressed(th7);
                                    }
                                    throw th;
                                }
                                bufferedInputStream.close();
                                bufferedOutputStream.close();
                                fileOutputStream.close();
                                zipEntryNextElement.getName();
                                zipEntryNextElement.getCrc();
                                break;
                            } catch (Throwable th8) {
                                bufferedOutputStream.close();
                                throw th8;
                            }
                        } catch (Throwable th9) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th10) {
                                th9.addSuppressed(th10);
                            }
                            throw th9;
                        }
                    }
                }
                zipFile.close();
            } catch (Throwable th11) {
                try {
                    zipFile.close();
                } catch (Throwable th12) {
                    th11.addSuppressed(th12);
                }
                throw th11;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (file2.exists()) {
            try {
                Os.chmod(file2.getAbsolutePath(), 292);
            } catch (ErrnoException unused2) {
                file2.getAbsolutePath();
                file2.setReadable(true, false);
                file2.setWritable(false, false);
            }
        }
        System.currentTimeMillis();
    }
}
