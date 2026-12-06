package p010f;

import java.util.regex.Pattern;
import p012g.C0111a;
import p013g0.C0121j;
import p018j0.AbstractC0175g;
import p018j0.C0178j;

/* JADX INFO: renamed from: f.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0108d {

    /* JADX INFO: renamed from: g */
    public static final C0178j f219g = new C0178j("^[A-Za-z][A-Za-z0-9_]*(\\.[A-Za-z][A-Za-z0-9_]*)+$");

    /* JADX INFO: renamed from: a */
    public final String f220a;

    /* JADX INFO: renamed from: b */
    public final String f221b;

    /* JADX INFO: renamed from: c */
    public final EnumC0109e f222c;

    /* JADX INFO: renamed from: d */
    public final C0105a f223d;

    /* JADX INFO: renamed from: e */
    public final C0107c f224e;

    /* JADX INFO: renamed from: f */
    public final C0111a f225f;

    public C0108d(String str, String str2, EnumC0109e enumC0109e, C0105a c0105a, C0107c c0107c, C0111a c0111a) {
        str.getClass();
        this.f220a = str;
        this.f221b = str2;
        this.f222c = enumC0109e;
        this.f223d = c0105a;
        this.f224e = c0107c;
        this.f225f = c0111a;
        C0178j c0178j = f219g;
        c0178j.getClass();
        if (((Pattern) c0178j.f325c).matcher(str).matches()) {
            return;
        }
        C0121j.m112e("childPackageName 格式无效");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0108d)) {
            return false;
        }
        C0108d c0108d = (C0108d) obj;
        return AbstractC0175g.m137a(this.f220a, c0108d.f220a) && AbstractC0175g.m137a(this.f221b, c0108d.f221b) && this.f222c == c0108d.f222c && AbstractC0175g.m137a(this.f223d, c0108d.f223d) && AbstractC0175g.m137a(this.f224e, c0108d.f224e) && AbstractC0175g.m137a(this.f225f, c0108d.f225f);
    }

    public final int hashCode() {
        int iHashCode = this.f220a.hashCode() * 31;
        String str = this.f221b;
        int iHashCode2 = (this.f224e.hashCode() + ((Boolean.hashCode(this.f223d.f212a) + ((this.f222c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31;
        C0111a c0111a = this.f225f;
        return iHashCode2 + (c0111a != null ? c0111a.hashCode() : 0);
    }

    public final String toString() {
        return "ShellConfig(childPackageName=" + this.f220a + ", childLauncherActivity=" + this.f221b + ", vpn=" + this.f222c + ", install=" + this.f223d + ", launch=" + this.f224e + ", stats=" + this.f225f + ")";
    }

    public /* synthetic */ C0108d(String str, String str2) {
        this(str, str2, EnumC0109e.OFF, new C0105a(true), new C0107c(), null);
    }
}
