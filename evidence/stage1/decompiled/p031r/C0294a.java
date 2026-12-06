package p031r;

import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: r.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0294a extends FilterInputStream {

    /* JADX INFO: renamed from: b */
    public final byte[] f662b;

    /* JADX INFO: renamed from: c */
    public final byte[] f663c;

    /* JADX INFO: renamed from: d */
    public long f664d;

    public C0294a(BufferedInputStream bufferedInputStream, byte[] bArr, byte[] bArr2) {
        super(bufferedInputStream);
        this.f662b = bArr;
        this.f663c = bArr2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        bArr.getClass();
        int i4 = super.read(bArr, i2, i3);
        if (i4 > 0) {
            for (int i5 = 0; i5 < i4; i5++) {
                int i6 = i2 + i5;
                byte b2 = bArr[i6];
                long j2 = this.f664d;
                byte[] bArr2 = this.f662b;
                int i7 = b2 ^ bArr2[(int) (j2 % ((long) bArr2.length))];
                byte[] bArr3 = this.f663c;
                bArr[i6] = (byte) (i7 ^ bArr3[(int) (j2 % ((long) bArr3.length))]);
                this.f664d = j2 + 1;
            }
        }
        return i4;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i2 = super.read();
        if (i2 < 0) {
            return -1;
        }
        long j2 = this.f664d;
        byte[] bArr = this.f662b;
        int i3 = i2 ^ (bArr[(int) (j2 % ((long) bArr.length))] & 255);
        byte[] bArr2 = this.f663c;
        int i4 = i3 ^ (bArr2[(int) (j2 % ((long) bArr2.length))] & 255);
        this.f664d = j2 + 1;
        return i4 & 255;
    }
}
