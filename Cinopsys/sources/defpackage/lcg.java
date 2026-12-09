package defpackage;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public final class lcg implements pp3 {
    public final byte[] q;
    public int t;

    public lcg(String str) {
        this.q = str.getBytes(StandardCharsets.UTF_8);
    }

    @Override // defpackage.pp3
    public final synchronized boolean S() {
        return this.t < this.q.length;
    }

    @Override // defpackage.pp3
    public final synchronized long c0() {
        return this.t;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
    }

    @Override // defpackage.pp3
    public final synchronized void e0() {
    }

    @Override // defpackage.pp3
    public final synchronized long getSize() {
        return this.q.length;
    }

    @Override // defpackage.pp3
    public final synchronized int read(byte[] bArr, int i, int i2) {
        if (!(bArr.length - i >= i2)) {
            throw new IllegalArgumentException("Buffer length too small.");
        }
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.t;
        byte[] bArr2 = this.q;
        if (i3 == bArr2.length) {
            return 0;
        }
        int iMin = Math.min(i2, bArr2.length - i3);
        for (int i4 = 0; i4 < iMin; i4++) {
            byte[] bArr3 = this.q;
            int i5 = this.t;
            bArr[i + i4] = bArr3[i5];
            this.t = i5 + 1;
        }
        return iMin;
    }
}
