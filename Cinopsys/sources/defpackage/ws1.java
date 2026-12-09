package defpackage;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class ws1 extends OutputStream {
    public long q;

    @Override // java.io.OutputStream
    public final void write(int i) {
        this.q++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        this.q += (long) i2;
    }
}
