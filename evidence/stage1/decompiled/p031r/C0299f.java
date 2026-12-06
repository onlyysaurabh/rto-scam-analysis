package p031r;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;
import p000a.AbstractC0009j;
import p002b.C0018h;
import p004c.C0049i;
import p010f.C0105a;
import p010f.C0107c;
import p010f.C0108d;
import p010f.EnumC0106b;
import p010f.EnumC0109e;
import p012g.C0111a;
import p013g0.AbstractC0122k;
import p013g0.C0119h;
import p013g0.C0121j;
import p014h.C0125c;
import p018j0.AbstractC0175g;
import p019l.C0230b;
import p019l.C0233e;
import p028p0.AbstractC0276c;
import p030q0.AbstractC0283a;

/* JADX INFO: renamed from: r.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0299f {

    /* JADX INFO: renamed from: a */
    public final C0295b f677a;

    /* JADX INFO: renamed from: b */
    public final C0295b f678b;

    /* JADX INFO: renamed from: c */
    public final C0297d f679c;

    /* JADX INFO: renamed from: d */
    public final C0295b f680d;

    /* JADX INFO: renamed from: e */
    public final C0295b f681e;

    /* JADX INFO: renamed from: f */
    public final Context f682f;

    /* JADX INFO: renamed from: g */
    public final File f683g;

    /* JADX INFO: renamed from: h */
    public final File f684h;

    /* JADX INFO: renamed from: i */
    public final File f685i;

    /* JADX INFO: renamed from: j */
    public final File f686j;

    /* JADX INFO: renamed from: k */
    public volatile C0298e f687k;

    /* JADX INFO: renamed from: l */
    public volatile C0301h f688l;

    public C0299f(Context context, C0295b c0295b, C0295b c0295b2, C0297d c0297d) {
        C0295b c0295b3 = new C0295b();
        C0295b c0295b4 = new C0295b();
        this.f677a = c0295b;
        this.f678b = c0295b2;
        this.f679c = c0297d;
        this.f680d = c0295b3;
        this.f681e = c0295b4;
        Context applicationContext = context.getApplicationContext();
        this.f682f = applicationContext;
        File file = new File(applicationContext.getCacheDir(), "shell-runtime");
        this.f683g = file;
        this.f684h = new File(file, "active");
        this.f685i = new File(file, "staging");
        this.f686j = new File(file, "obsolete");
    }

    /* JADX INFO: renamed from: a */
    public static void m330a(File file) throws IOException {
        if (file.isDirectory() || file.mkdirs()) {
            return;
        }
        throw new IOException("无法创建运行目录：" + file);
    }

    /* JADX INFO: renamed from: b */
    public final C0298e m331b(String str) {
        File file = this.f684h;
        if (file.isDirectory()) {
            try {
                File file2 = new File(file, ".payload-id");
                if (file2.isFile() && AbstractC0122k.m116k0(file2, AbstractC0283a.f653b).equals(str)) {
                    return m332c(new C0125c(file));
                }
            } catch (Exception e2) {
                Log.w("ShellRuntimeRepository", "现有 Vault 缓存无效，将重新解包", e2);
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final C0298e m332c(C0125c c0125c) throws IOException {
        EnumC0109e enumC0109eM94c;
        C0105a c0105a;
        EnumC0106b enumC0106b;
        C0107c c0107c;
        C0111a c0111a;
        c0125c.m131d("vault-config.json");
        c0125c.m131d("upgrade-template/index.html");
        c0125c.m131d("payload/sad2s.apk");
        this.f679c.getClass();
        JSONObject jSONObject = new JSONObject(c0125c.m130c("vault-config.json"));
        Iterator<String> itKeys = jSONObject.keys();
        itKeys.getClass();
        List listM309j0 = AbstractC0276c.m309j0(new C0119h(AbstractC0276c.m308i0(itKeys), new C0018h(1, C0297d.f669a, Set.class, "contains", "contains(Ljava/lang/Object;)Z", 6)));
        if (!listM309j0.isEmpty()) {
            C0121j.m111d("vault-config.json 包含未知字段：", listM309j0);
            return null;
        }
        String strM329a = C0297d.m329a("childPackageName", jSONObject);
        if (strM329a == null) {
            C0121j.m112e("childPackageName 必须是字符串");
            return null;
        }
        String strM329a2 = C0297d.m329a("childLauncherActivity", jSONObject);
        if (jSONObject.isNull("vpn")) {
            enumC0109eM94c = EnumC0109e.OFF;
        } else {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("vpn");
            if (jSONObjectOptJSONObject == null) {
                C0121j.m112e("vpn 必须是对象");
                return null;
            }
            Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
            itKeys2.getClass();
            List listM309j1 = AbstractC0276c.m309j0(new C0119h(AbstractC0276c.m308i0(itKeys2), new C0018h(1, C0297d.f670b, Set.class, "contains", "contains(Ljava/lang/Object;)Z", 9)));
            if (!listM309j1.isEmpty()) {
                C0121j.m111d("vpn 包含未知字段：", listM309j1);
                return null;
            }
            String strM329a3 = C0297d.m329a("mode", jSONObjectOptJSONObject);
            EnumC0109e.f226c.getClass();
            enumC0109eM94c = C0049i.m94c(strM329a3);
            if (enumC0109eM94c == null) {
                C0121j.m112e("vpn.mode 必须是 off/global/blacklist");
                return null;
            }
        }
        if (jSONObject.isNull("install")) {
            c0105a = new C0105a(true);
        } else {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("install");
            if (jSONObjectOptJSONObject2 == null) {
                C0121j.m112e("install 必须是对象");
                return null;
            }
            Iterator<String> itKeys3 = jSONObjectOptJSONObject2.keys();
            itKeys3.getClass();
            List listM309j2 = AbstractC0276c.m309j0(new C0119h(AbstractC0276c.m308i0(itKeys3), new C0018h(1, C0297d.f671c, Set.class, "contains", "contains(Ljava/lang/Object;)Z", 7)));
            if (!listM309j2.isEmpty()) {
                C0121j.m111d("install 包含未知字段：", listM309j2);
                return null;
            }
            Object objOpt = jSONObjectOptJSONObject2.opt("spoofStore");
            if (!(objOpt instanceof Boolean)) {
                C0121j.m112e("install.spoofStore 必须为布尔值");
                return null;
            }
            c0105a = new C0105a(((Boolean) objOpt).booleanValue());
        }
        if (jSONObject.isNull("launch")) {
            c0107c = new C0107c();
        } else {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("launch");
            if (jSONObjectOptJSONObject3 == null) {
                C0121j.m112e("launch 必须是对象");
                return null;
            }
            Iterator<String> itKeys4 = jSONObjectOptJSONObject3.keys();
            itKeys4.getClass();
            List listM309j3 = AbstractC0276c.m309j0(new C0119h(AbstractC0276c.m308i0(itKeys4), new C0018h(1, C0297d.f672d, Set.class, "contains", "contains(Ljava/lang/Object;)Z", 8)));
            if (!listM309j3.isEmpty()) {
                C0121j.m111d("launch 包含未知字段：", listM309j3);
                return null;
            }
            String strM329a4 = C0297d.m329a("mode", jSONObjectOptJSONObject3);
            EnumC0106b.f213b.getClass();
            if (AbstractC0175g.m137a(strM329a4, "child")) {
                enumC0106b = EnumC0106b.f214c;
            } else {
                enumC0106b = AbstractC0175g.m137a(strM329a4, "accessibility-web") ? EnumC0106b.f215d : null;
            }
            if (enumC0106b == null) {
                C0121j.m112e("launch.mode 必须是 child/accessibility-web");
                return null;
            }
            c0107c = new C0107c(enumC0106b, C0297d.m329a("webUrl", jSONObjectOptJSONObject3));
        }
        if (jSONObject.isNull("stats")) {
            c0111a = null;
        } else {
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("stats");
            if (jSONObjectOptJSONObject4 == null) {
                C0121j.m112e("stats 必须是对象");
                return null;
            }
            Iterator<String> itKeys5 = jSONObjectOptJSONObject4.keys();
            itKeys5.getClass();
            List listM309j4 = AbstractC0276c.m309j0(new C0119h(AbstractC0276c.m308i0(itKeys5), new C0018h(1, C0297d.f673e, Set.class, "contains", "contains(Ljava/lang/Object;)Z", 5)));
            if (!listM309j4.isEmpty()) {
                C0121j.m111d("stats 包含未知字段：", listM309j4);
                return null;
            }
            String strM329a5 = C0297d.m329a("apiUrl", jSONObjectOptJSONObject4);
            if (strM329a5 == null) {
                C0121j.m112e("stats.apiUrl 必须是字符串");
                return null;
            }
            String strM329a6 = C0297d.m329a("jobId", jSONObjectOptJSONObject4);
            if (strM329a6 == null) {
                C0121j.m112e("stats.jobId 必须是字符串");
                return null;
            }
            String strM329a7 = C0297d.m329a("jobName", jSONObjectOptJSONObject4);
            if (strM329a7 == null) {
                C0121j.m112e("stats.jobName 必须是字符串");
                return null;
            }
            c0111a = new C0111a(strM329a5, strM329a6, strM329a7);
        }
        C0108d c0108d = new C0108d(strM329a, strM329a2, enumC0109eM94c, c0105a, c0107c, c0111a);
        Context context = this.f682f;
        context.getClass();
        this.f680d.getClass();
        C0230b c0230bM97g = C0049i.m97g(context, c0125c.m131d("payload/sad2s.apk"));
        String str = c0230bM97g.f466c;
        String str2 = c0230bM97g.f465b;
        String str3 = c0230bM97g.f467d;
        String str4 = str3.length() == 0 ? null : str3;
        long j2 = c0230bM97g.f468e;
        C0233e c0233e = new C0233e(str, str2, str4, j2 > 0 ? Long.valueOf(j2) : null, c0230bM97g.f471h);
        if (str.equals(strM329a)) {
            return new C0298e(c0125c, c0108d, c0233e);
        }
        C0121j.m112e("Vault 配置与 child.apk 包名不一致");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized C0298e m333d() {
        C0298e c0298e = this.f687k;
        if (c0298e != null) {
            return c0298e;
        }
        C0301h c0301h = this.f688l;
        if (c0301h != null) {
            throw c0301h;
        }
        try {
            return m334e();
        } catch (Exception e2) {
            C0301h c0301h2 = e2 instanceof C0301h ? (C0301h) e2 : null;
            if (c0301h2 == null) {
                c0301h2 = new C0301h(EnumC0300g.f691d, e2);
            }
            this.f688l = c0301h2;
            throw c0301h2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final C0298e m334e() throws Exception {
        EnumC0300g enumC0300g = EnumC0300g.f691d;
        m330a(this.f683g);
        File file = new File(this.f682f.getCacheDir(), "payload-vault");
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    String name = file2.getName();
                    name.getClass();
                    if (name.startsWith("vault-")) {
                        arrayList.add(file2);
                    }
                }
            }
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                File file3 = (File) obj;
                file3.getClass();
                AbstractC0122k.m114i0(file3);
            }
        }
        AbstractC0122k.m114i0(new File(file, "debug-install"));
        file.delete();
        EnumC0300g enumC0300g2 = EnumC0300g.f689b;
        try {
            C0295b c0295b = this.f677a;
            Context context = this.f682f;
            context.getClass();
            C0296c c0296cM328d = c0295b.m328d(context);
            String strM335f = m335f(c0296cM328d);
            C0298e c0298eM331b = m331b(strM335f);
            if (c0298eM331b != null) {
                this.f687k = c0298eM331b;
                return c0298eM331b;
            }
            AbstractC0122k.m114i0(this.f685i);
            m330a(this.f685i);
            try {
                try {
                    C0295b c0295b2 = this.f678b;
                    Context context2 = this.f682f;
                    context2.getClass();
                    try {
                        C0298e c0298eM332c = m332c(c0295b2.m327c(context2, c0296cM328d, this.f685i));
                        File file4 = new File(this.f685i, ".payload-id");
                        Charset charset = AbstractC0283a.f653b;
                        charset.getClass();
                        FileOutputStream fileOutputStream = new FileOutputStream(file4);
                        try {
                            AbstractC0122k.m118m0(fileOutputStream, strM335f, charset);
                            fileOutputStream.close();
                            C0295b c0295b3 = this.f681e;
                            File file5 = this.f684h;
                            File file6 = this.f685i;
                            File file7 = this.f686j;
                            c0295b3.getClass();
                            C0295b.m323a(file5, file6, file7);
                            C0298e c0298e = new C0298e(new C0125c(this.f684h), c0298eM332c.f675b, c0298eM332c.f676c);
                            this.f687k = c0298e;
                            return c0298e;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC0009j.m49k(fileOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Exception e2) {
                        throw new C0301h(enumC0300g, e2);
                    }
                } catch (Exception e3) {
                    AbstractC0122k.m114i0(this.f685i);
                    throw e3;
                }
            } catch (FileNotFoundException e4) {
                throw new C0301h(enumC0300g, e4);
            } catch (Exception e5) {
                throw new C0301h(EnumC0300g.f690c, e5);
            }
        } catch (C0301h e6) {
            throw e6;
        } catch (Exception e7) {
            throw new C0301h(enumC0300g2, e7);
        }
    }

    /* JADX INFO: renamed from: f */
    public final String m335f(C0296c c0296c) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(c0296c.f667a);
        byte[] bytes = c0296c.f668b.getBytes(AbstractC0283a.f652a);
        bytes.getClass();
        messageDigest.update(bytes);
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.f682f;
        byte[] bytes2 = String.valueOf(i2 >= 33 ? context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L)).lastUpdateTime : context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime).getBytes(AbstractC0283a.f653b);
        bytes2.getClass();
        messageDigest.update(bytes2);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i3 = 0;
        for (byte b2 : bArrDigest) {
            i3++;
            if (i3 > 1) {
                sb.append((CharSequence) "");
            }
            sb.append((CharSequence) String.format("%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b2 & 255)}, 1)));
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }
}
