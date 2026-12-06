package p010f;

import java.util.regex.Pattern;
import p013g0.C0121j;
import p018j0.AbstractC0175g;
import p018j0.C0178j;
import p030q0.AbstractC0293k;

/* JADX INFO: renamed from: f.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0107c {

    /* JADX INFO: renamed from: c */
    public static final C0178j f216c = new C0178j("^https?://\\S+$");

    /* JADX INFO: renamed from: a */
    public final EnumC0106b f217a;

    /* JADX INFO: renamed from: b */
    public final String f218b;

    public C0107c(EnumC0106b enumC0106b, String str) {
        this.f217a = enumC0106b;
        this.f218b = str;
        if (str != null) {
            if (!str.equals(AbstractC0293k.m322t0(str).toString())) {
                C0121j.m112e("launch.webUrl 不允许首尾空白");
                throw null;
            }
            if (str.length() > 2048) {
                C0121j.m112e("launch.webUrl 超过 2048 字符");
                throw null;
            }
            C0178j c0178j = f216c;
            c0178j.getClass();
            if (!((Pattern) c0178j.f325c).matcher(str).matches()) {
                C0121j.m112e("launch.webUrl 必须是 http(s) 地址");
                throw null;
            }
        }
        if (enumC0106b == EnumC0106b.f215d && str == null) {
            C0121j.m112e("launch.mode=accessibility-web 时 webUrl 不能为空");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0107c)) {
            return false;
        }
        C0107c c0107c = (C0107c) obj;
        return this.f217a == c0107c.f217a && AbstractC0175g.m137a(this.f218b, c0107c.f218b);
    }

    public final int hashCode() {
        int iHashCode = this.f217a.hashCode() * 31;
        String str = this.f218b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "LaunchPolicy(mode=" + this.f217a + ", webUrl=" + this.f218b + ")";
    }

    public /* synthetic */ C0107c() {
        this(EnumC0106b.f214c, null);
    }
}
