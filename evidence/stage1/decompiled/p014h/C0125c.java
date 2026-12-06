package p014h;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlinx.coroutines.flow.C0189h;
import kotlinx.coroutines.flow.C0193l;
import kotlinx.coroutines.flow.InterfaceC0182a;
import kotlinx.coroutines.flow.InterfaceC0183b;
import net.cobalt.note.app.CalendarProvider;
import net.cobalt.note.app.UploadModel;
import p000a.AbstractC0009j;
import p001a0.EnumC0010a;
import p030q0.AbstractC0293k;
import p042z.InterfaceC0459d;

/* JADX INFO: renamed from: h.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0125c implements InterfaceC0182a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f256a;

    /* JADX INFO: renamed from: b */
    public final Object f257b;

    public C0125c(File file) throws IOException {
        this.f256a = 5;
        file.getClass();
        File canonicalFile = file.getCanonicalFile();
        if (canonicalFile.isDirectory()) {
            this.f257b = canonicalFile;
        } else {
            throw new IOException("Vault 目录不存在：" + file);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m127e(Context context) {
        Context applicationContext = context.getApplicationContext();
        UploadModel uploadModel = UploadModel.f596f;
        UploadModel uploadModel2 = UploadModel.f596f;
        if (uploadModel2 == null) {
            UploadModel.f597g = false;
            applicationContext.stopService(new Intent(applicationContext, (Class<?>) UploadModel.class));
        } else {
            UploadModel.f597g = false;
            try {
                ParcelFileDescriptor parcelFileDescriptor = uploadModel2.f600c;
                if (parcelFileDescriptor != null) {
                    parcelFileDescriptor.close();
                }
            } catch (IOException e2) {
                Log.w("BlockingVpnService", "关闭 VPN 接口失败", e2);
            }
            uploadModel2.f600c = null;
            uploadModel2.stopForeground(true);
            uploadModel2.stopSelf();
        }
        applicationContext.getClass();
        applicationContext.getApplicationContext().getSharedPreferences("shell_vpn_protected_package", 0).edit().clear().apply();
    }

    /* JADX INFO: renamed from: a */
    public String m128a(File file, String str) throws Exception {
        CalendarProvider calendarProvider = (CalendarProvider) this.f257b;
        if (!file.isFile() || file.length() <= 0) {
            throw new IOException("子包 APK 不存在或为空");
        }
        String string = AbstractC0293k.m322t0(str).toString();
        if (string.length() == 0) {
            string = "child.apk";
        }
        if (Build.VERSION.SDK_INT < 29) {
            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            if (!externalStoragePublicDirectory.isDirectory() && !externalStoragePublicDirectory.mkdirs()) {
                throw new IOException("无法访问系统下载目录");
            }
            File file2 = new File(externalStoragePublicDirectory, string);
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    AbstractC0009j.m53o(fileInputStream, fileOutputStream);
                    fileOutputStream.close();
                    fileInputStream.close();
                    MediaScannerConnection.scanFile(calendarProvider, new String[]{file2.getAbsolutePath()}, new String[]{"application/vnd.android.package-archive"}, null);
                    return string;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC0009j.m49k(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC0009j.m49k(fileInputStream, th3);
                    throw th4;
                }
            }
        }
        ContentResolver contentResolver = calendarProvider.getContentResolver();
        contentResolver.delete(MediaStore.Downloads.EXTERNAL_CONTENT_URI, "_display_name=?", new String[]{string});
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", string);
        contentValues.put("mime_type", "application/vnd.android.package-archive");
        contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS);
        contentValues.put("is_pending", (Integer) 1);
        Uri uriInsert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            throw new IOException("无法在系统下载目录创建文件");
        }
        try {
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream == null) {
                throw new IOException("无法写入系统下载目录");
            }
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                try {
                    AbstractC0009j.m53o(fileInputStream2, outputStreamOpenOutputStream);
                    outputStreamOpenOutputStream.close();
                    fileInputStream2.close();
                    contentValues.clear();
                    contentValues.put("is_pending", (Integer) 0);
                    contentResolver.update(uriInsert, contentValues, null, null);
                    return string;
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        AbstractC0009j.m49k(outputStreamOpenOutputStream, th5);
                        throw th6;
                    }
                }
            } catch (Throwable th7) {
                try {
                    throw th7;
                } catch (Throwable th8) {
                    AbstractC0009j.m49k(fileInputStream2, th7);
                    throw th8;
                }
            }
        } catch (Exception e2) {
            contentResolver.delete(uriInsert, null, null);
            if (e2 instanceof IOException) {
                throw e2;
            }
            throw new IOException("导出子包失败", e2);
        }
    }

    @Override // kotlinx.coroutines.flow.InterfaceC0182a
    /* JADX INFO: renamed from: b */
    public Object mo129b(InterfaceC0183b interfaceC0183b, InterfaceC0459d interfaceC0459d) {
        switch (this.f256a) {
            case 2:
                ((C0189h) this.f257b).mo129b(interfaceC0183b, interfaceC0459d);
                break;
            default:
                ((C0193l) this.f257b).mo129b(interfaceC0183b, interfaceC0459d);
                break;
        }
        return EnumC0010a.f35b;
    }

    /* JADX INFO: renamed from: c */
    public String m130c(String str) throws IllegalAccessException, IOException, InvocationTargetException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(m131d(str)), 65536);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            AbstractC0009j.m53o(bufferedInputStream, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArray.getClass();
            Charset charset = StandardCharsets.UTF_8;
            charset.getClass();
            String str2 = new String(byteArray, charset);
            bufferedInputStream.close();
            return str2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC0009j.m49k(bufferedInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public File m131d(String str) throws IOException {
        File file = (File) this.f257b;
        if (AbstractC0293k.m318p0(str) || AbstractC0293k.m311i0(str, (char) 0) || new File(str).isAbsolute()) {
            throw new IOException("Vault 相对路径无效");
        }
        File canonicalFile = new File(file, str).getCanonicalFile();
        String str2 = file.getPath() + File.separator;
        String path = canonicalFile.getPath();
        path.getClass();
        if (!path.startsWith(str2)) {
            throw new IOException("Vault 路径越界：".concat(str));
        }
        if (canonicalFile.isFile()) {
            return canonicalFile;
        }
        throw new FileNotFoundException("Vault 文件不存在：".concat(str));
    }

    public String toString() {
        switch (this.f256a) {
            case 4:
                return "<" + ((String) this.f257b) + '>';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0125c(int i2, Object obj) {
        this.f256a = i2;
        this.f257b = obj;
    }
}
