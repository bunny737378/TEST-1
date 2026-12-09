package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class ynk extends znk {
    public final byte[] t;
    public final int u;
    public int v;
    public final OutputStream w;

    public ynk(OutputStream outputStream, int i) {
        if (outputStream == null) {
            vbd.s("out");
            throw null;
        }
        this.w = outputStream;
        if (i < 0) {
            ds.i("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i, 20)];
        this.t = bArr;
        this.u = bArr.length;
    }

    @Override // defpackage.znk
    public final void C(byte[] bArr, int i, int i2) throws IOException {
        d0(bArr, i, i2);
    }

    @Override // defpackage.znk
    public final void D(int i, int i2) throws IOException {
        V((i << 3) | i2);
    }

    @Override // defpackage.znk
    public final void F(int i, int i2) throws IOException {
        e0(20);
        h0(i << 3);
        if (i2 >= 0) {
            h0(i2);
        } else {
            a0(i2);
        }
    }

    @Override // defpackage.znk
    public final void H(int i, int i2) throws IOException {
        e0(20);
        h0(i << 3);
        h0(i2);
    }

    @Override // defpackage.znk
    public final void J(int i, int i2) throws IOException {
        e0(14);
        h0((i << 3) | 5);
        b0(i2);
    }

    @Override // defpackage.znk
    public final void K(int i, long j) throws IOException {
        e0(20);
        h0(i << 3);
        a0(j);
    }

    @Override // defpackage.znk
    public final void L(int i, long j) throws IOException {
        e0(18);
        h0((i << 3) | 1);
        c0(j);
    }

    @Override // defpackage.znk
    public final void M(int i, boolean z) throws IOException {
        e0(11);
        h0(i << 3);
        int i2 = this.v;
        this.t[i2] = z ? (byte) 1 : (byte) 0;
        this.v = i2 + 1;
    }

    @Override // defpackage.znk
    public final void N(int i, String str) throws IOException {
        V((i << 3) | 2);
        Z(str);
    }

    @Override // defpackage.znk
    public final void O(int i, onk onkVar) throws IOException {
        V((i << 3) | 2);
        Q(onkVar);
    }

    @Override // defpackage.znk
    public final void Q(onk onkVar) throws IOException {
        V(onkVar.d());
        onkVar.i(this);
    }

    @Override // defpackage.znk
    public final void R(int i, byte[] bArr) throws IOException {
        V(i);
        d0(bArr, 0, i);
    }

    @Override // defpackage.znk
    public final void S(ink inkVar) throws IOException {
        V(((gok) inkVar).c(null));
        ((gok) inkVar).f(this);
    }

    @Override // defpackage.znk
    public final void T(byte b) throws IOException {
        if (this.v == this.u) {
            f0();
        }
        int i = this.v;
        this.t[i] = b;
        this.v = i + 1;
    }

    @Override // defpackage.znk
    public final void U(int i) throws IOException {
        if (i >= 0) {
            V(i);
        } else {
            X(i);
        }
    }

    @Override // defpackage.znk
    public final void V(int i) throws IOException {
        e0(5);
        h0(i);
    }

    @Override // defpackage.znk
    public final void W(int i) throws IOException {
        e0(4);
        b0(i);
    }

    @Override // defpackage.znk
    public final void X(long j) throws IOException {
        e0(10);
        a0(j);
    }

    @Override // defpackage.znk
    public final void Y(long j) throws IOException {
        e0(8);
        c0(j);
    }

    @Override // defpackage.znk
    public final void Z(String str) throws IOException {
        int length = str.length() * 3;
        int iB = tb2.b(length, 9, 352) >>> 6;
        int i = iB + length;
        int i2 = this.u;
        if (i > i2) {
            byte[] bArr = new byte[length];
            int iC = xpk.c(str, bArr, 0, length);
            V(iC);
            d0(bArr, 0, iC);
            return;
        }
        if (i > i2 - this.v) {
            f0();
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(str.length()) * 9;
        int i3 = this.v;
        int i4 = (352 - iNumberOfLeadingZeros) >>> 6;
        byte[] bArr2 = this.t;
        try {
            if (i4 == iB) {
                int i5 = i3 + i4;
                this.v = i5;
                int iC2 = xpk.c(str, bArr2, i5, i2 - i5);
                this.v = i3;
                h0((iC2 - i3) - i4);
                this.v = iC2;
            } else {
                int iB2 = xpk.b(str);
                h0(iB2);
                this.v = xpk.c(str, bArr2, this.v, iB2);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new kj2(e);
        }
    }

    public final void a0(long j) {
        int i = this.v;
        int i2 = i + 1;
        long j2 = j & (-128);
        int i3 = (int) j;
        byte[] bArr = this.t;
        if (j2 == 0) {
            bArr[i] = (byte) i3;
            this.v = i2;
            return;
        }
        int i4 = i + 2;
        bArr[i] = (byte) (i3 | 128);
        long j3 = j >>> 7;
        long j4 = j3 & (-128);
        int i5 = (int) j3;
        if (j4 == 0) {
            bArr[i2] = (byte) i5;
            this.v = i4;
            return;
        }
        int i6 = i + 3;
        bArr[i2] = (byte) (i5 | 128);
        long j5 = j >>> 14;
        long j6 = j5 & (-128);
        int i7 = (int) j5;
        if (j6 == 0) {
            bArr[i4] = (byte) i7;
            this.v = i6;
            return;
        }
        int i8 = i + 4;
        bArr[i4] = (byte) (i7 | 128);
        long j7 = j >>> 21;
        long j8 = j7 & (-128);
        int i9 = (int) j7;
        if (j8 == 0) {
            bArr[i6] = (byte) i9;
            this.v = i8;
            return;
        }
        int i10 = i + 5;
        bArr[i6] = (byte) (i9 | 128);
        long j9 = j >>> 28;
        long j10 = j9 & (-128);
        int i11 = (int) j9;
        if (j10 == 0) {
            bArr[i8] = (byte) i11;
            this.v = i10;
            return;
        }
        int i12 = i + 6;
        bArr[i8] = (byte) (i11 | 128);
        long j11 = j >>> 35;
        long j12 = j11 & (-128);
        int i13 = (int) j11;
        if (j12 == 0) {
            bArr[i10] = (byte) i13;
            this.v = i12;
            return;
        }
        int i14 = i + 7;
        bArr[i10] = (byte) (i13 | 128);
        long j13 = j >>> 42;
        long j14 = j13 & (-128);
        int i15 = (int) j13;
        if (j14 == 0) {
            bArr[i12] = (byte) i15;
            this.v = i14;
            return;
        }
        int i16 = i + 8;
        bArr[i12] = (byte) (i15 | 128);
        long j15 = j >>> 49;
        long j16 = j15 & (-128);
        int i17 = (int) j15;
        if (j16 == 0) {
            bArr[i14] = (byte) i17;
            this.v = i16;
            return;
        }
        int i18 = i + 9;
        bArr[i14] = (byte) (i17 | 128);
        long j17 = j >>> 56;
        int i19 = (int) j17;
        if (((-128) & j17) == 0) {
            bArr[i16] = (byte) i19;
            this.v = i18;
        } else {
            bArr[i16] = (byte) (i19 | 128);
            bArr[i18] = (byte) (j >>> 63);
            this.v = i + 10;
        }
    }

    public final void b0(int i) {
        int i2 = this.v;
        byte[] bArr = this.t;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.v = i2 + 4;
    }

    public final void c0(long j) {
        int i = this.v;
        byte[] bArr = this.t;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.v = i + 8;
    }

    public final void d0(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.v;
        int i4 = this.u;
        int i5 = i4 - i3;
        byte[] bArr2 = this.t;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.v += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        this.v = i4;
        f0();
        int i7 = i2 - i5;
        if (i7 > i4) {
            this.w.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.v = i7;
        }
    }

    public final void e0(int i) throws IOException {
        if (this.u - this.v < i) {
            f0();
        }
    }

    public final void f0() throws IOException {
        this.w.write(this.t, 0, this.v);
        this.v = 0;
    }

    public final void g0() throws IOException {
        if (this.v > 0) {
            f0();
        }
    }

    public final void h0(int i) {
        int i2 = this.v;
        int i3 = i2 + 1;
        int i4 = i & (-128);
        byte[] bArr = this.t;
        if (i4 == 0) {
            bArr[i2] = (byte) i;
            this.v = i3;
            return;
        }
        int i5 = i2 + 2;
        bArr[i2] = (byte) (i | 128);
        int i6 = i >>> 7;
        if ((i6 & (-128)) == 0) {
            bArr[i3] = (byte) i6;
            this.v = i5;
            return;
        }
        int i7 = i2 + 3;
        bArr[i3] = (byte) (i6 | 128);
        int i8 = i >>> 14;
        if ((i8 & (-128)) == 0) {
            bArr[i5] = (byte) i8;
            this.v = i7;
            return;
        }
        int i9 = i2 + 4;
        bArr[i5] = (byte) (i8 | 128);
        int i10 = i >>> 21;
        if ((i10 & (-128)) == 0) {
            bArr[i7] = (byte) i10;
            this.v = i9;
        } else {
            bArr[i7] = (byte) (i10 | 128);
            bArr[i9] = (byte) (i >>> 28);
            this.v = i2 + 5;
        }
    }
}
