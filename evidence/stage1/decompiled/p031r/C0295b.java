package p031r;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import net.cobalt.note.app.rcompat.R73426eab;
import p000a.AbstractC0009j;
import p013g0.AbstractC0122k;
import p013g0.C0121j;
import p014h.C0125c;
import p030q0.AbstractC0293k;

/* JADX INFO: renamed from: r.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0295b {

    /* JADX INFO: renamed from: a */
    public static final byte[] f665a = {83, 86, 76, 84};

    /* JADX INFO: renamed from: b */
    public static final byte[] f666b = {67, 82, 76, 88};

    public /* synthetic */ C0295b(Object obj) {
    }

    /* JADX INFO: renamed from: a */
    public static void m323a(File file, File file2, File file3) throws IOException {
        file.getClass();
        file2.getClass();
        file3.getClass();
        AbstractC0122k.m114i0(file3);
        boolean zExists = file.exists();
        if (zExists && !file.renameTo(file3)) {
            throw new IOException("无法切换旧 Vault 缓存");
        }
        if (file2.renameTo(file)) {
            AbstractC0122k.m114i0(file3);
        } else {
            if (zExists) {
                file3.renameTo(file);
            }
            throw new IOException("无法激活新 Vault 缓存");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m324b(File file) throws IOException {
        if (file.isDirectory() || file.mkdirs()) {
            return;
        }
        throw new IOException("无法创建 Vault 目录：" + file);
    }

    /* JADX INFO: renamed from: e */
    public static C0294a m325e(BufferedInputStream bufferedInputStream, byte[] bArr) throws IOException {
        byte[] bArrM326f = m326f(bufferedInputStream, 4);
        if (Arrays.equals(bArrM326f, f666b)) {
            byte b2 = m326f(bufferedInputStream, 1)[0];
            if (b2 != 1) {
                throw new IOException("不支持的 CRLX 版本：" + (b2 & 255));
            }
            int i2 = m326f(bufferedInputStream, 1)[0] & 255;
            if (8 > i2 || i2 >= 65) {
                throw new IOException("CRLX IV 长度无效：" + i2);
            }
            byte[] bArrM326f2 = m326f(bufferedInputStream, i2);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.update(bArr);
                messageDigest.update("|crlx-v1".getBytes());
                bufferedInputStream = new BufferedInputStream(new C0294a(bufferedInputStream, messageDigest.digest(), bArrM326f2), 65536);
                bArrM326f = m326f(bufferedInputStream, 4);
            } catch (NoSuchAlgorithmException unused) {
                throw new IOException("CRLX digest unavailable");
            }
        }
        if (!Arrays.equals(bArrM326f, f665a)) {
            throw new IOException("Vault magic 无效");
        }
        byte b3 = m326f(bufferedInputStream, 1)[0];
        if (b3 != 2) {
            throw new IOException("不支持的 Vault 版本：" + (b3 & 255));
        }
        int i3 = m326f(bufferedInputStream, 1)[0] & 255;
        if (8 <= i3 && i3 < 65) {
            return new C0294a(bufferedInputStream, bArr, m326f(bufferedInputStream, i3));
        }
        throw new IOException("Vault IV 长度无效：" + i3);
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m326f(BufferedInputStream bufferedInputStream, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = bufferedInputStream.read(bArr, i3, i2 - i3);
            if (i4 < 0) {
                throw new EOFException("Vault header 不完整");
            }
            i3 += i4;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public C0125c m327c(Context context, C0296c c0296c, File file) throws IllegalAccessException, IOException, InvocationTargetException {
        context.getClass();
        file.getClass();
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IOException("无法创建 Vault staging 目录");
        }
        File canonicalFile = file.getCanonicalFile();
        HashSet hashSet = new HashSet();
        InputStream inputStreamAssetManagerOpen = R73426eab.assetManagerOpen(context.getAssets(), c0296c.f668b);
        try {
            C0294a c0294aM325e = m325e(new BufferedInputStream(inputStreamAssetManagerOpen, 65536), c0296c.f667a);
            try {
                ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(c0294aM325e, 65536));
                long j2 = 0;
                int i2 = 0;
                while (true) {
                    try {
                        ZipEntry nextEntry = zipInputStream.getNextEntry();
                        if (nextEntry == null) {
                            zipInputStream.close();
                            c0294aM325e.close();
                            AbstractC0009j.m49k(inputStreamAssetManagerOpen, null);
                            if (i2 == 0) {
                                throw new IOException("Vault ZIP 为空");
                            }
                            canonicalFile.getClass();
                            return new C0125c(canonicalFile);
                        }
                        i2++;
                        if (i2 > 1024) {
                            throw new IOException("Vault 文件数量超过限制");
                        }
                        canonicalFile.getClass();
                        String name = nextEntry.getName();
                        if (name == null) {
                            name = "";
                        }
                        File fileM18N = AbstractC0009j.m18N(canonicalFile, name);
                        if (!hashSet.add(fileM18N.getPath())) {
                            throw new IOException("Vault 包含重复 entry：" + nextEntry.getName());
                        }
                        if (!nextEntry.isDirectory()) {
                            File parentFile = fileM18N.getParentFile();
                            if (parentFile == null) {
                                throw new IOException("Vault entry 缺少父目录");
                            }
                            m324b(parentFile);
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileM18N), 65536);
                            try {
                                byte[] bArr = new byte[65536];
                                while (true) {
                                    int i3 = zipInputStream.read(bArr);
                                    if (i3 < 0) {
                                        bufferedOutputStream.close();
                                        break;
                                    }
                                    j2 += (long) i3;
                                    if (j2 > 2147483648L) {
                                        throw new IOException("Vault 解包大小超过限制");
                                    }
                                    bufferedOutputStream.write(bArr, 0, i3);
                                    try {
                                        throw th;
                                    } catch (Throwable th) {
                                        AbstractC0009j.m49k(zipInputStream, th);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    AbstractC0009j.m49k(bufferedOutputStream, th2);
                                    throw th3;
                                }
                            }
                        }
                        m324b(fileM18N);
                        zipInputStream.closeEntry();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                    try {
                        throw th;
                    } catch (Throwable th5) {
                        AbstractC0009j.m49k(c0294aM325e, th);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                throw th6;
            }
        } catch (Throwable th7) {
            try {
                throw th7;
            } catch (Throwable th8) {
                AbstractC0009j.m49k(inputStreamAssetManagerOpen, th7);
                throw th8;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public C0296c m328d(Context context) {
        context.getClass();
        PackageManager packageManager = context.getPackageManager();
        ApplicationInfo applicationInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(128L)) : packageManager.getApplicationInfo(context.getPackageName(), 128);
        applicationInfo.getClass();
        Bundle bundle = applicationInfo.metaData;
        if (bundle == null) {
            C0121j.m108a("AndroidManifest 缺少 application meta-data");
            return null;
        }
        String string = bundle.getString("vault_payload_key");
        String string2 = string != null ? AbstractC0293k.m322t0(string).toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        if (string2.length() <= 0) {
            C0121j.m112e("AndroidManifest 缺少 vault_payload_key");
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(string2, 0);
            bArrDecode.getClass();
            if (bArrDecode.length < 8) {
                throw new IllegalArgumentException("Vault key 至少需要 8 字节");
            }
            String string3 = bundle.getString("vault_payload_asset");
            String string4 = string3 != null ? AbstractC0293k.m322t0(string3).toString() : null;
            String str = string4 != null ? string4 : "";
            if (str.length() == 0) {
                str = "payload.bin";
            }
            if (!AbstractC0293k.m321s0(str, '/') && !AbstractC0293k.m320r0(str, new char[]{'/'}).contains("..")) {
                return new C0296c(bArrDecode, str);
            }
            C0121j.m112e("Vault asset 路径无效");
            return null;
        } catch (IllegalArgumentException e2) {
            throw new IllegalStateException("Vault key 不是合法 Base64", e2);
        }
    }
}
