package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jj2 extends mj2 {
    public final byte[] d;
    public final int e;
    public int f;

    public jj2(int i, byte[] bArr) {
        if (((bArr.length - i) | i) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i)));
        }
        this.d = bArr;
        this.f = 0;
        this.e = i;
    }

    @Override // defpackage.mj2
    public final void h(byte b) throws kj2 {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            this.f = i + 1;
            bArr[i] = b;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // defpackage.mj2
    public final void i(int i, boolean z) throws kj2 {
        t(i, 0);
        h(z ? (byte) 1 : (byte) 0);
    }

    @Override // defpackage.mj2
    public final void j(int i, yt1 yt1Var) throws kj2 {
        t(i, 2);
        v(yt1Var.size());
        tt1 tt1Var = (tt1) yt1Var;
        q(tt1Var.v, tt1Var.i(), tt1Var.size());
    }

    @Override // defpackage.mj2
    public final void k(int i, int i2) throws kj2 {
        t(i, 5);
        l(i2);
    }

    @Override // defpackage.mj2
    public final void l(int i) throws kj2 {
        try {
            byte[] bArr = this.d;
            int i2 = this.f;
            int i3 = i2 + 1;
            this.f = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i2 + 2;
            this.f = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i2 + 3;
            this.f = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.f = i2 + 4;
            bArr[i5] = (byte) ((i >> 24) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // defpackage.mj2
    public final void m(int i, long j) throws kj2 {
        t(i, 1);
        n(j);
    }

    @Override // defpackage.mj2
    public final void n(long j) throws kj2 {
        try {
            byte[] bArr = this.d;
            int i = this.f;
            int i2 = i + 1;
            this.f = i2;
            bArr[i] = (byte) (((int) j) & 255);
            int i3 = i + 2;
            this.f = i3;
            bArr[i2] = (byte) (((int) (j >> 8)) & 255);
            int i4 = i + 3;
            this.f = i4;
            bArr[i3] = (byte) (((int) (j >> 16)) & 255);
            int i5 = i + 4;
            this.f = i5;
            bArr[i4] = (byte) (((int) (j >> 24)) & 255);
            int i6 = i + 5;
            this.f = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i + 6;
            this.f = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i + 7;
            this.f = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.f = i + 8;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
        }
    }

    @Override // defpackage.mj2
    public final void o(int i, int i2) throws kj2 {
        t(i, 0);
        p(i2);
    }

    @Override // defpackage.mj2
    public final void p(int i) throws kj2 {
        if (i >= 0) {
            v(i);
        } else {
            x(i);
        }
    }

    @Override // defpackage.mj2
    public final void q(byte[] bArr, int i, int i2) throws kj2 {
        try {
            System.arraycopy(bArr, i, this.d, this.f, i2);
            this.f += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), Integer.valueOf(i2)), e);
        }
    }

    @Override // defpackage.mj2
    public final void r(int i, n2 n2Var, qod qodVar) throws kj2 {
        t(i, 2);
        v(n2Var.a(qodVar));
        qodVar.g(n2Var, this.a);
    }

    @Override // defpackage.mj2
    public final void s(int i, String str) throws kj2 {
        t(i, 2);
        int i2 = this.f;
        try {
            int iE = mj2.e(str.length() * 3);
            int iE2 = mj2.e(str.length());
            byte[] bArr = this.d;
            if (iE2 != iE) {
                v(svi.a(str));
                this.f = svi.a.w(str, bArr, this.f, y());
                return;
            }
            int i3 = i2 + iE2;
            this.f = i3;
            int iW = svi.a.w(str, bArr, i3, y());
            this.f = i2;
            v((iW - i2) - iE2);
            this.f = iW;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(e);
        } catch (pvi e2) {
            this.f = i2;
            g(str, e2);
        }
    }

    @Override // defpackage.mj2
    public final void t(int i, int i2) throws kj2 {
        v((i << 3) | i2);
    }

    @Override // defpackage.mj2
    public final void u(int i, int i2) throws kj2 {
        t(i, 0);
        v(i2);
    }

    @Override // defpackage.mj2
    public final void v(int i) throws kj2 {
        while (true) {
            int i2 = i & (-128);
            try {
                byte[] bArr = this.d;
                int i3 = this.f;
                if (i2 == 0) {
                    this.f = i3 + 1;
                    bArr[i3] = (byte) i;
                    return;
                } else {
                    this.f = i3 + 1;
                    bArr[i3] = (byte) ((i | 128) & 255);
                    i >>>= 7;
                }
            } catch (IndexOutOfBoundsException e) {
                throw new kj2(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
            }
        }
    }

    @Override // defpackage.mj2
    public final void w(int i, long j) throws kj2 {
        t(i, 0);
        x(j);
    }

    @Override // defpackage.mj2
    public final void x(long j) throws kj2 {
        boolean z = mj2.c;
        byte[] bArr = this.d;
        if (!z || y() < 10) {
            while (true) {
                long j2 = j & (-128);
                try {
                    int i = this.f;
                    if (j2 == 0) {
                        this.f = i + 1;
                        bArr[i] = (byte) j;
                        return;
                    } else {
                        this.f = i + 1;
                        bArr[i] = (byte) ((((int) j) | 128) & 255);
                        j >>>= 7;
                    }
                } catch (IndexOutOfBoundsException e) {
                    throw new kj2(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f), Integer.valueOf(this.e), 1), e);
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i2 = this.f;
                if (j3 == 0) {
                    this.f = i2 + 1;
                    dqi.l(bArr, i2, (byte) j);
                    return;
                } else {
                    this.f = i2 + 1;
                    dqi.l(bArr, i2, (byte) ((((int) j) | 128) & 255));
                    j >>>= 7;
                }
            }
        }
    }

    public final int y() {
        return this.e - this.f;
    }
}
