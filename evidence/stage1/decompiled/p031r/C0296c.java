package p031r;

import java.util.Arrays;

/* JADX INFO: renamed from: r.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0296c {

    /* JADX INFO: renamed from: a */
    public final byte[] f667a;

    /* JADX INFO: renamed from: b */
    public final String f668b;

    public C0296c(byte[] bArr, String str) {
        this.f667a = bArr;
        this.f668b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0296c)) {
            return false;
        }
        C0296c c0296c = (C0296c) obj;
        return this.f667a.equals(c0296c.f667a) && this.f668b.equals(c0296c.f668b);
    }

    public final int hashCode() {
        return this.f668b.hashCode() + (Arrays.hashCode(this.f667a) * 31);
    }

    public final String toString() {
        return "PayloadSource(key=" + ("PayloadKey(bytes=" + Arrays.toString(this.f667a) + ")") + ", assetPath=" + this.f668b + ")";
    }
}
