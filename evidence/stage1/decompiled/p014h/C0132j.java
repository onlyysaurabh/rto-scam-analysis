package p014h;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p000a.AbstractC0009j;

/* JADX INFO: renamed from: h.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0132j {

    /* JADX INFO: renamed from: a */
    public final File f273a;

    public C0132j(File file) {
        this.f273a = file;
    }

    /* JADX INFO: renamed from: a */
    public final File m132a(InputStream inputStream) throws Exception {
        File file = this.f273a;
        if (!file.isDirectory() && !file.mkdirs()) {
            throw new IOException("无法创建 APK 缓存目录");
        }
        File file2 = new File(file, "selected.apk");
        File file3 = new File(file, "selected.apk.part");
        if (file3.exists() && !file3.delete()) {
            throw new IOException("无法覆盖临时 APK 文件");
        }
        try {
            if (inputStream == null) {
                throw new IOException("无法读取所选 APK");
            }
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 65536);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file3), 65536);
                try {
                    AbstractC0009j.m53o(bufferedInputStream, bufferedOutputStream);
                    bufferedOutputStream.close();
                    bufferedInputStream.close();
                    if (file3.length() <= 0) {
                        throw new IOException("所选 APK 为空文件");
                    }
                    if (file2.exists() && !file2.delete()) {
                        throw new IOException("无法替换 APK 缓存");
                    }
                    if (file3.renameTo(file2)) {
                        return file2;
                    }
                    throw new IOException("无法保存所选 APK");
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC0009j.m49k(bufferedOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC0009j.m49k(bufferedInputStream, th3);
                    throw th4;
                }
            }
        } catch (Exception e2) {
            file3.delete();
            throw e2;
        }
    }
}
