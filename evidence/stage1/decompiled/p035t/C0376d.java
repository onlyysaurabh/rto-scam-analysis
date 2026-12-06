package p035t;

import org.json.JSONObject;
import p018j0.AbstractC0175g;

/* JADX INFO: renamed from: t.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0376d {

    /* JADX INFO: renamed from: a */
    public final String f797a;

    /* JADX INFO: renamed from: b */
    public final JSONObject f798b;

    public C0376d(String str, JSONObject jSONObject) {
        str.getClass();
        this.f797a = str;
        this.f798b = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0376d)) {
            return false;
        }
        C0376d c0376d = (C0376d) obj;
        return AbstractC0175g.m137a(this.f797a, c0376d.f797a) && this.f798b.equals(c0376d.f798b);
    }

    public final int hashCode() {
        return this.f798b.hashCode() + (this.f797a.hashCode() * 31);
    }

    public final String toString() {
        return "ShellWebMessage(type=" + this.f797a + ", payload=" + this.f798b + ")";
    }
}
