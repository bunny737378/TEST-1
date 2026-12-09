package defpackage;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
public final class xa5 implements pp3 {
    public final RandomAccessFile q;
    public long t = 0;
    public long u = 0;

    public xa5(File file) {
        this.q = new RandomAccessFile(file, "r");
    }

    @Override // defpackage.pp3
    public final synchronized boolean S() {
        return this.u < this.q.length();
    }

    public final synchronized long c() {
        return this.t;
    }

    @Override // defpackage.pp3
    public final synchronized long c0() {
        return this.u;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.q.close();
    }

    @Override // defpackage.pp3
    public final synchronized void e0() {
    }

    public final synchronized void g() {
        this.t = this.u;
    }

    @Override // defpackage.pp3
    public final synchronized long getSize() {
        try {
        } catch (IOException unused) {
            return -1L;
        }
        return this.q.length();
    }

    @Override // defpackage.pp3
    public final synchronized int read(byte[] bArr, int i, int i2) {
        if (!(bArr.length - i >= i2)) {
            throw new IllegalArgumentException("Buffer length must be greater than desired number of bytes.");
        }
        if (i2 == 0) {
            return 0;
        }
        if (this.u != this.q.getFilePointer()) {
            this.q.seek(this.u);
        }
        int i3 = this.q.read(bArr, i, i2);
        if (i3 == -1) {
            return 0;
        }
        this.u += (long) i3;
        return i3;
    }

    public final synchronized long skip(long j) {
        try {
            if (!(j >= 0)) {
                throw new IllegalArgumentException("Can't skip negative bytes.");
            }
            if (j == 0) {
                return j;
            }
            long jMin = Math.min(this.u + j, this.q.length());
            this.q.seek(jMin);
            long j2 = jMin - this.u;
            this.u = jMin;
            return j2;
        } catch (Throwable th) {
            throw th;
        }
    }
}
