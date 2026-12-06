package p006d;

import p002b.AbstractC0025o;
import p013g0.C0121j;
import p018j0.AbstractC0175g;
import p030q0.AbstractC0293k;

/* JADX INFO: renamed from: d.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0094v0 {

    /* JADX INFO: renamed from: a */
    public final String f197a;

    /* JADX INFO: renamed from: b */
    public final String f198b;

    /* JADX INFO: renamed from: c */
    public final String f199c;

    /* JADX INFO: renamed from: d */
    public final EnumC0051a f200d;

    public C0094v0(String str, String str2, String str3, EnumC0051a enumC0051a) {
        str.getClass();
        this.f197a = str;
        this.f198b = str2;
        this.f199c = str3;
        this.f200d = enumC0051a;
        if (AbstractC0293k.m318p0(str)) {
            C0121j.m112e("安装目标包名不能为空");
            throw null;
        }
        if (AbstractC0293k.m318p0(str3)) {
            C0121j.m112e("安装目标 APK 路径不能为空");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0094v0)) {
            return false;
        }
        C0094v0 c0094v0 = (C0094v0) obj;
        return AbstractC0175g.m137a(this.f197a, c0094v0.f197a) && AbstractC0175g.m137a(this.f198b, c0094v0.f198b) && this.f199c.equals(c0094v0.f199c) && this.f200d == c0094v0.f200d;
    }

    public final int hashCode() {
        int iHashCode = this.f197a.hashCode() * 31;
        String str = this.f198b;
        return this.f200d.hashCode() + AbstractC0025o.m83a(this.f199c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "InstallTarget(packageName=" + this.f197a + ", launcherActivity=" + this.f198b + ", apkPath=" + this.f199c + ", completionPolicy=" + this.f200d + ")";
    }
}
