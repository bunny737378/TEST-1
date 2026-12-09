package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class lj2 extends mj2 {
    public final byte[] d;
    public final int e;
    public int f;
    public final eoi g;

    public lj2(eoi eoiVar, int i) {
        if (i < 0) {
            ds.i("bufferSize must be >= 0");
            throw null;
        }
        int iMax = Math.max(i, 20);
        this.d = new byte[iMax];
        this.e = iMax;
        this.g = eoiVar;
    }

    public final void A(int i, int i2) {
        B((i << 3) | i2);
    }

    public final void B(int i) {
        boolean z = mj2.c;
        byte[] bArr = this.d;
        if (z) {
            while (true) {
                int i2 = i & (-128);
                int i3 = this.f;
                if (i2 == 0) {
                    this.f = i3 + 1;
                    dqi.l(bArr, i3, (byte) i);
                    return;
                } else {
                    this.f = i3 + 1;
                    dqi.l(bArr, i3, (byte) ((i | 128) & 255));
                    i >>>= 7;
                }
            }
        } else {
            while (true) {
                int i4 = i & (-128);
                int i5 = this.f;
                if (i4 == 0) {
                    this.f = i5 + 1;
                    bArr[i5] = (byte) i;
                    return;
                } else {
                    this.f = i5 + 1;
                    bArr[i5] = (byte) ((i | 128) & 255);
                    i >>>= 7;
                }
            }
        }
    }

    public final void C(long j) {
        boolean z = mj2.c;
        byte[] bArr = this.d;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i = this.f;
                if (j2 == 0) {
                    this.f = i + 1;
                    dqi.l(bArr, i, (byte) j);
                    return;
                } else {
                    this.f = i + 1;
                    dqi.l(bArr, i, (byte) ((((int) j) | 128) & 255));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i2 = this.f;
                if (j3 == 0) {
                    this.f = i2 + 1;
                    bArr[i2] = (byte) j;
                    return;
                } else {
                    this.f = i2 + 1;
                    bArr[i2] = (byte) ((((int) j) | 128) & 255);
                    j >>>= 7;
                }
            }
        }
    }

    public final void D() {
        this.g.q.write(this.d, 0, this.f);
        this.f = 0;
    }

    public final void E(int i) {
        if (this.e - this.f < i) {
            D();
        }
    }

    public final void F(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f;
        int i4 = this.e;
        int i5 = i4 - i3;
        byte[] bArr2 = this.d;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.f += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f = i4;
        D();
        if (i7 > i4) {
            this.g.q.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.f = i7;
        }
    }

    @Override // defpackage.mj2
    public final void h(byte b) {
        if (this.f == this.e) {
            D();
        }
        int i = this.f;
        this.f = i + 1;
        this.d[i] = b;
    }

    @Override // defpackage.mj2
    public final void i(int i, boolean z) {
        E(11);
        A(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.f;
        this.f = i2 + 1;
        this.d[i2] = b;
    }

    @Override // defpackage.mj2
    public final void j(int i, yt1 yt1Var) throws IOException {
        t(i, 2);
        v(yt1Var.size());
        tt1 tt1Var = (tt1) yt1Var;
        q(tt1Var.v, tt1Var.i(), tt1Var.size());
    }

    @Override // defpackage.mj2
    public final void k(int i, int i2) {
        E(14);
        A(i, 5);
        y(i2);
    }

    @Override // defpackage.mj2
    public final void l(int i) {
        E(4);
        y(i);
    }

    @Override // defpackage.mj2
    public final void m(int i, long j) {
        E(18);
        A(i, 1);
        z(j);
    }

    @Override // defpackage.mj2
    public final void n(long j) {
        E(8);
        z(j);
    }

    @Override // defpackage.mj2
    public final void o(int i, int i2) {
        E(20);
        A(i, 0);
        if (i2 >= 0) {
            B(i2);
        } else {
            C(i2);
        }
    }

    @Override // defpackage.mj2
    public final void p(int i) {
        if (i >= 0) {
            v(i);
        } else {
            x(i);
        }
    }

    @Override // defpackage.mj2
    public final void q(byte[] bArr, int i, int i2) throws IOException {
        F(bArr, i, i2);
    }

    @Override // defpackage.mj2
    public final void r(int i, n2 n2Var, qod qodVar) {
        t(i, 2);
        v(n2Var.a(qodVar));
        qodVar.g(n2Var, this.a);
    }

    @Override // defpackage.mj2
    public final void s(int i, String str) throws IOException {
        t(i, 2);
        try {
            int length = str.length() * 3;
            int iE = mj2.e(length);
            int i2 = iE + length;
            int i3 = this.e;
            if (i2 > i3) {
                byte[] bArr = new byte[length];
                int iW = svi.a.w(str, bArr, 0, length);
                v(iW);
                F(bArr, 0, iW);
                return;
            }
            if (i2 > i3 - this.f) {
                D();
            }
            int iE2 = mj2.e(str.length());
            int i4 = this.f;
            byte[] bArr2 = this.d;
            try {
                if (iE2 != iE) {
                    int iA = svi.a(str);
                    B(iA);
                    this.f = svi.a.w(str, bArr2, this.f, iA);
                    return;
                }
                int i5 = i4 + iE2;
                this.f = i5;
                int iW2 = svi.a.w(str, bArr2, i5, i3 - i5);
                this.f = i4;
                B((iW2 - i4) - iE2);
                this.f = iW2;
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new kj2(e);
            } catch (pvi e2) {
                this.f = i4;
                throw e2;
            }
        } catch (pvi e3) {
            g(str, e3);
        }
    }

    @Override // defpackage.mj2
    public final void t(int i, int i2) {
        v((i << 3) | i2);
    }

    @Override // defpackage.mj2
    public final void u(int i, int i2) {
        E(20);
        A(i, 0);
        B(i2);
    }

    @Override // defpackage.mj2
    public final void v(int i) {
        E(5);
        B(i);
    }

    @Override // defpackage.mj2
    public final void w(int i, long j) {
        E(20);
        A(i, 0);
        C(j);
    }

    @Override // defpackage.mj2
    public final void x(long j) {
        E(10);
        C(j);
    }

    public final void y(int i) {
        int i2 = this.f;
        int i3 = i2 + 1;
        this.f = i3;
        byte[] bArr = this.d;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.f = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.f = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.f = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    public final void z(long j) {
        int i = this.f;
        int i2 = i + 1;
        this.f = i2;
        byte[] bArr = this.d;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.f = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.f = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.f = i5;
        bArr[i4] = (byte) ((j >> 24) & 255);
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
    }
}
