package net.cobalt.note.app.rcompat;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.util.TypedValue;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.util.HashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public final class R73426eab {
    private static final String MAP_DATA = "P\tres/9w.png\tcmncmawos/fobcbjluc/qemimifrd/egroivinjlpqr.png\nP\tres/FS.png\tcmncmawos/wwwtxridp/yzjlpeths/xkvovjagqtciv.png\nP\tres/RJ.png\tcmncmawos/aoqyedzca/ieuzmvffx/sdosobbnuahpr.png\nP\tres/o-.png\tcmncmawos/kmsnlnqdu/frijokuww/ptmwwriskabml.png\nP\tres/yn.png\tcmncmawos/vuxtbwuiz/gyxdcsnnq/komsdfjvvhmgs.png\nT\tmipmap/ic_launcher\tr7f010000\nE\tmipmap/ic_launcher\tmipmap/r7f010000\nR\tr7f010000\tic_launcher\nR\tmipmap/r7f010000\tmipmap/ic_launcher\nE\tnet.cobalt.note.app:mipmap/ic_launcher\tnet.cobalt.note.app:mipmap/r7f010000\nR\tnet.cobalt.note.app:mipmap/r7f010000\tnet.cobalt.note.app:mipmap/ic_launcher\nT\tstring/app_name\tr7f020000\nE\tstring/app_name\tstring/r7f020000\nR\tr7f020000\tapp_name\nR\tstring/r7f020000\tstring/app_name\nE\tnet.cobalt.note.app:string/app_name\tnet.cobalt.note.app:string/r7f020000\nR\tnet.cobalt.note.app:string/r7f020000\tnet.cobalt.note.app:string/app_name";
    private static HashMap sExactNameMap;
    private static HashMap sPathMap;
    private static HashMap sReverseNameMap;
    private static HashMap sTypedNameMap;

    private R73426eab() {
    }

    public static InputStream assetManagerOpen(AssetManager assetManager, String str) {
        return assetManager.open(rewritePath(str));
    }

    public static AssetFileDescriptor assetManagerOpenFd(AssetManager assetManager, String str) {
        return assetManager.openFd(rewritePath(str));
    }

    public static InputStream assetManagerOpenNonAsset(AssetManager assetManager, String str) {
        return assetManager.openNonAsset(rewritePath(str));
    }

    public static InputStream assetManagerOpenNonAssetCookie(AssetManager assetManager, int i2, String str) {
        return assetManager.openNonAsset(i2, rewritePath(str));
    }

    public static InputStream assetManagerOpenNonAssetCookieWithMode(AssetManager assetManager, int i2, String str, int i3) {
        return assetManager.openNonAsset(i2, rewritePath(str), i3);
    }

    public static AssetFileDescriptor assetManagerOpenNonAssetFd(AssetManager assetManager, String str) {
        return assetManager.openNonAssetFd(rewritePath(str));
    }

    public static AssetFileDescriptor assetManagerOpenNonAssetFdCookie(AssetManager assetManager, int i2, String str) {
        return assetManager.openNonAssetFd(i2, rewritePath(str));
    }

    public static InputStream assetManagerOpenNonAssetWithMode(AssetManager assetManager, String str, int i2) {
        return assetManager.openNonAsset(rewritePath(str), i2);
    }

    public static InputStream assetManagerOpenWithMode(AssetManager assetManager, String str, int i2) {
        return assetManager.open(rewritePath(str), i2);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static synchronized void ensureMaps() throws IOException {
        if (sPathMap != null) {
            return;
        }
        HashMap map = new HashMap();
        sPathMap = map;
        HashMap map2 = new HashMap();
        sTypedNameMap = map2;
        HashMap map3 = new HashMap();
        sExactNameMap = map3;
        HashMap map4 = new HashMap();
        sReverseNameMap = map4;
        BufferedReader bufferedReader = new BufferedReader(new StringReader(MAP_DATA));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                bufferedReader.close();
                return;
            }
            int iIndexOf = line.indexOf(9);
            if (iIndexOf > 0) {
                String strSubstring = line.substring(0, iIndexOf);
                int i2 = iIndexOf + 1;
                int iIndexOf2 = line.indexOf(9, i2);
                if (iIndexOf2 > 0) {
                    String strSubstring2 = line.substring(i2, iIndexOf2);
                    String strSubstring3 = line.substring(iIndexOf2 + 1);
                    if ("P".equals(strSubstring)) {
                        map.put(strSubstring2, strSubstring3);
                    } else if ("T".equals(strSubstring)) {
                        map2.put(strSubstring2, strSubstring3);
                    } else if ("E".equals(strSubstring)) {
                        map3.put(strSubstring2, strSubstring3);
                    } else if ("R".equals(strSubstring)) {
                        map4.put(strSubstring2, strSubstring3);
                    }
                }
            }
        }
    }

    public static int resourcesGetIdentifier(Resources resources, String str, String str2, String str3) {
        return resources.getIdentifier(rewriteIdentifierName(str, str2), str2, str3);
    }

    public static String resourcesGetResourceEntryName(Resources resources, int i2) {
        return restoreResourceName(resources.getResourceEntryName(i2));
    }

    public static String resourcesGetResourceName(Resources resources, int i2) {
        return restoreResourceName(resources.getResourceName(i2));
    }

    public static void resourcesGetValue(Resources resources, String str, TypedValue typedValue, boolean z2) {
        resources.getValue(rewritePath(str), typedValue, z2);
    }

    private static String restoreResourceName(String str) throws IOException {
        String str2;
        if (str != null) {
            ensureMaps();
            HashMap map = sReverseNameMap;
            if (map != null && (str2 = (String) map.get(str)) != null) {
                return str2;
            }
        }
        return str;
    }

    private static String rewriteIdentifierName(String str, String str2) throws IOException {
        String str3;
        String str4;
        if (str != null) {
            ensureMaps();
            if (str2 != null) {
                String str5 = str2 + "/" + str;
                HashMap map = sTypedNameMap;
                if (map != null && (str4 = (String) map.get(str5)) != null) {
                    return str4;
                }
            }
            HashMap map2 = sExactNameMap;
            if (map2 != null && (str3 = (String) map2.get(str)) != null) {
                return str3;
            }
        }
        return str;
    }

    private static String rewritePath(String str) throws IOException {
        String str2;
        if (str != null) {
            ensureMaps();
            HashMap map = sPathMap;
            if (map != null) {
                String str3 = (String) map.get(str);
                if (str3 != null) {
                    return str3;
                }
                HashMap map2 = sExactNameMap;
                if (map2 != null && (str2 = (String) map2.get(str)) != null) {
                    return str2;
                }
            }
        }
        return str;
    }

    public static ZipEntry zipFileGetEntry(ZipFile zipFile, String str) throws IOException {
        String str2;
        ZipEntry entry;
        ensureMaps();
        HashMap map = sPathMap;
        return (map == null || (str2 = (String) map.get(str)) == null || (entry = zipFile.getEntry(str2)) == null) ? zipFile.getEntry(str) : entry;
    }
}
