package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class u05 extends InputStream {
    public final InputStream q;
    public int t = 1073741824;

    public u05(InputStream inputStream) {
        this.q = inputStream;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.t;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.q.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.q.read();
        if (i == -1) {
            this.t = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.q.skip(j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i = this.q.read(bArr);
        if (i == -1) {
            this.t = 0;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.q.read(bArr, i, i2);
        if (i3 == -1) {
            this.t = 0;
        }
        return i3;
    }
}
