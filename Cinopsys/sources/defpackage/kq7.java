package defpackage;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class kq7 extends OutputStream {
    public long q;

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.q += (long) i2;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.q += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.q++;
    }
}
