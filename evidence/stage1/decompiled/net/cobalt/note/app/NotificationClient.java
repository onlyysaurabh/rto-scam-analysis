package net.cobalt.note.app;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p018j0.AbstractC0175g;
import p030q0.AbstractC0293k;
import p040w.AbstractC0449r;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationClient extends ContentProvider {

    /* JADX INFO: renamed from: a */
    public static final Set f557a = AbstractC0449r.m500e("shell-runtime", "debug-install");

    /* JADX INFO: renamed from: a */
    public final File m283a(Uri uri) throws IOException {
        File cacheDir;
        Context context = getContext();
        if (context == null) {
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() < 2) {
            return null;
        }
        if (pathSegments.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        if (!f557a.contains(pathSegments.get(0)) || (cacheDir = context.getCacheDir()) == null) {
            return null;
        }
        Iterator<T> it = pathSegments.iterator();
        File file = cacheDir;
        while (it.hasNext()) {
            file = new File(file, (String) it.next());
        }
        String str = cacheDir.getCanonicalPath() + File.separator;
        String canonicalPath = file.getCanonicalPath();
        canonicalPath.getClass();
        if (canonicalPath.startsWith(str) && file.isFile()) {
            return file;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        uri.getClass();
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) throws IOException {
        String name;
        uri.getClass();
        File fileM283a = m283a(uri);
        if (fileM283a == null || (name = fileM283a.getName()) == null || !AbstractC0293k.m313k0(name, ".apk")) {
            return null;
        }
        return "application/vnd.android.package-archive";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        uri.getClass();
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) throws IOException {
        uri.getClass();
        str.getClass();
        if (!str.equals("r")) {
            throw new FileNotFoundException("只允许读取：".concat(str));
        }
        File fileM283a = m283a(uri);
        if (fileM283a != null) {
            ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(fileM283a, 268435456);
            parcelFileDescriptorOpen.getClass();
            return parcelFileDescriptorOpen;
        }
        throw new FileNotFoundException("无法解析 URI：" + uri);
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) throws IOException {
        uri.getClass();
        File fileM283a = m283a(uri);
        if (fileM283a == null) {
            return null;
        }
        if (strArr == null) {
            strArr = new String[]{"_display_name", "_size"};
        }
        int length = strArr.length;
        Object[] objArr = new Object[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str3 = strArr[i2];
            objArr[i2] = AbstractC0175g.m137a(str3, "_display_name") ? fileM283a.getName() : AbstractC0175g.m137a(str3, "_size") ? Long.valueOf(fileM283a.length()) : null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        uri.getClass();
        return 0;
    }
}
