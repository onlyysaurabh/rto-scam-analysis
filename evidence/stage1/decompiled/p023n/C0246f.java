package p023n;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005c0.C0050a;
import p006d.C0060e0;
import p006d.C0094v0;
import p006d.EnumC0051a;
import p012g.C0111a;
import p014h.C0141s;
import p027p.C0268e;
import p027p.C0270g;
import p030q0.AbstractC0293k;
import p039v.C0424e;
import p040w.C0432a;

/* JADX INFO: renamed from: n.f */
/* JADX INFO: loaded from: classes.dex */
public final class C0246f {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f501a;

    public C0246f(Context context, int i2) {
        switch (i2) {
            case 1:
                this.f501a = context.getApplicationContext().getSharedPreferences("shell_stats_reporter", 0);
                break;
            case 2:
                this.f501a = context.getSharedPreferences("shell_stats_outbox", 0);
                break;
            default:
                this.f501a = context.getApplicationContext().getSharedPreferences("shell_install_operation", 0);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:6:0x001b  */
    /* JADX INFO: renamed from: b */
    public static C0060e0 m256b(JSONObject jSONObject) throws JSONException {
        String string;
        Object next;
        String str;
        int i2 = jSONObject.getInt("schemaVersion");
        if (i2 != 2) {
            throw new IllegalArgumentException(("安装任务版本不兼容：" + i2).toString());
        }
        String string2 = jSONObject.getString("packageName");
        string2.getClass();
        if (jSONObject.isNull("launcherActivity")) {
            string = null;
        } else {
            String strOptString = jSONObject.optString("launcherActivity");
            strOptString.getClass();
            string = AbstractC0293k.m322t0(strOptString).toString();
            if (string.length() <= 0) {
                string = null;
            }
        }
        String string3 = jSONObject.getString("apkPath");
        string3.getClass();
        String strOptString2 = jSONObject.optString("completionPolicy");
        EnumC0051a.f119c.getClass();
        C0050a c0050a = EnumC0051a.f122f;
        c0050a.getClass();
        C0432a c0432a = new C0432a(c0050a);
        do {
            if (!c0432a.hasNext()) {
                next = null;
                break;
            }
            next = c0432a.next();
        } while (!((EnumC0051a) next).f123b.equals(strOptString2));
        EnumC0051a enumC0051a = (EnumC0051a) next;
        if (enumC0051a == null) {
            enumC0051a = EnumC0051a.STAY_ON_PAGE;
        }
        C0094v0 c0094v0 = new C0094v0(string2, string, string3, enumC0051a);
        int iOptInt = jSONObject.optInt("sessionId", -1);
        Integer numValueOf = iOptInt != -1 ? Integer.valueOf(iOptInt) : null;
        String string4 = jSONObject.getString("operationId");
        string4.getClass();
        boolean zOptBoolean = jSONObject.optBoolean("baselineInstalled");
        long jOptLong = jSONObject.optLong("baselineUpdateTime");
        long j2 = jSONObject.getLong("createdAt");
        if (jSONObject.isNull("ownerId")) {
            str = null;
        } else {
            String strOptString3 = jSONObject.optString("ownerId");
            strOptString3.getClass();
            String string5 = AbstractC0293k.m322t0(strOptString3).toString();
            if (string5.length() > 0) {
                str = string5;
            } else {
                str = null;
            }
        }
        return new C0060e0(i2, string4, c0094v0, zOptBoolean, jOptLong, numValueOf, j2, str);
    }

    /* JADX INFO: renamed from: c */
    public static JSONObject m257c(C0060e0 c0060e0) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("schemaVersion", c0060e0.f145a);
        jSONObject.put("operationId", c0060e0.f146b);
        C0094v0 c0094v0 = c0060e0.f147c;
        jSONObject.put("packageName", c0094v0.f197a);
        Object obj = c0094v0.f198b;
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        jSONObject.put("launcherActivity", obj);
        jSONObject.put("apkPath", c0094v0.f199c);
        jSONObject.put("completionPolicy", c0094v0.f200d.f123b);
        jSONObject.put("baselineInstalled", c0060e0.f148d);
        jSONObject.put("baselineUpdateTime", c0060e0.f149e);
        Object obj2 = c0060e0.f150f;
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        jSONObject.put("sessionId", obj2);
        jSONObject.put("createdAt", c0060e0.f151g);
        Object obj3 = c0060e0.f152h;
        if (obj3 == null) {
            obj3 = JSONObject.NULL;
        }
        jSONObject.put("ownerId", obj3);
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m258a() {
        if (!this.f501a.edit().remove("operation").commit()) {
            throw new IllegalStateException("无法清理安装任务");
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized C0060e0 m259d() {
        C0060e0 c0060e0M256b = null;
        String string = this.f501a.getString("operation", null);
        if (string == null) {
            return null;
        }
        try {
            c0060e0M256b = m256b(new JSONObject(string));
        } catch (Exception e2) {
            Log.w("InstallOperationStore", "读取安装任务失败，清理损坏或不兼容状态", e2);
            m258a();
        }
        return c0060e0M256b;
    }

    /* JADX INFO: renamed from: e */
    public C0111a m260e() {
        Object c0424e;
        try {
            C0270g c0270gM264i = m264i();
            c0424e = new C0111a(c0270gM264i.f632a, c0270gM264i.f633b, c0270gM264i.f634c);
        } catch (Throwable th) {
            c0424e = new C0424e(th);
        }
        if (c0424e instanceof C0424e) {
            c0424e = null;
        }
        return (C0111a) c0424e;
    }

    /* JADX INFO: renamed from: f */
    public JSONArray m261f(String str) {
        Object c0424e;
        try {
            c0424e = new JSONArray(this.f501a.getString(str, "[]"));
        } catch (Throwable th) {
            c0424e = new C0424e(th);
        }
        Object jSONArray = new JSONArray();
        if (c0424e instanceof C0424e) {
            c0424e = jSONArray;
        }
        return (JSONArray) c0424e;
    }

    /* JADX INFO: renamed from: g */
    public synchronized ArrayList m262g() {
        ArrayList arrayList;
        C0268e c0268e;
        JSONArray jSONArrayM261f = m261f("pending");
        C0141s c0141s = new C0141s(2);
        arrayList = new ArrayList();
        int length = jSONArrayM261f.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayM261f.optJSONObject(i2);
            if (jSONObjectOptJSONObject != null && (c0268e = (C0268e) c0141s.mo1l(jSONObjectOptJSONObject)) != null) {
                arrayList.add(c0268e);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public synchronized int m263h() {
        return m261f("pending").length();
    }

    /* JADX INFO: renamed from: i */
    public C0270g m264i() {
        SharedPreferences sharedPreferences = this.f501a;
        String string = sharedPreferences.getString("api_url", "");
        if (string == null) {
            string = "";
        }
        String string2 = sharedPreferences.getString("job_id", "");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = sharedPreferences.getString("job_name", "");
        return new C0270g(string, string2, string3 != null ? string3 : "");
    }

    /* JADX INFO: renamed from: j */
    public synchronized void m265j(C0060e0 c0060e0) {
        String string = m257c(c0060e0).toString();
        string.getClass();
        if (!this.f501a.edit().putString("operation", string).commit()) {
            throw new IllegalStateException("无法持久化安装任务");
        }
    }

    /* JADX INFO: renamed from: k */
    public void m266k(String str, String str2, String str3) {
        this.f501a.edit().putString("api_url", AbstractC0293k.m322t0(str).toString()).putString("job_id", AbstractC0293k.m322t0(str2).toString()).putString("job_name", AbstractC0293k.m322t0(str3).toString()).apply();
    }

    /* JADX INFO: renamed from: l */
    public void m267l(String str, JSONArray jSONArray) {
        this.f501a.edit().putString(str, jSONArray.toString()).apply();
    }
}
