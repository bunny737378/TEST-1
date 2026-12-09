package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class rnk extends znk {
    public final byte[] t;
    public final int u;
    public int v;

    public rnk(int i, byte[] bArr) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            Locale locale = Locale.US;
            ds.i(bjb.i(length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.t = bArr;
        this.v = 0;
        this.u = i;
    }

    @Override // defpackage.znk
    public final void C(byte[] bArr, int i, int i2) throws kj2 {
        a0(bArr, i, i2);
    }

    @Override // defpackage.znk
    public final void D(int i, int i2) throws kj2 {
        V((i << 3) | i2);
    }

    @Override // defpackage.znk
    public final void F(int i, int i2) throws kj2 {
        V(i << 3);
        U(i2);
    }

    @Override // defpackage.znk
    public final void H(int i, int i2) throws kj2 {
        V(i << 3);
        V(i2);
    }

    @Override // defpackage.znk
    public final void J(int i, int i2) throws kj2 {
        V((i << 3) | 5);
        W(i2);
    }

    @Override // defpackage.znk
    public final void K(int i, long j) throws kj2 {
        V(i << 3);
        X(j);
    }

    @Override // defpackage.znk
    public final void L(int i, long j) throws kj2 {
        V((i << 3) | 1);
        Y(j);
    }

    @Override // defpackage.znk
    public final void M(int i, boolean z) throws kj2 {
        V(i << 3);
        T(z ? (byte) 1 : (byte) 0);
    }

    @Override // defpackage.znk
    public final void N(int i, String str) throws kj2 {
        V((i << 3) | 2);
        Z(str);
    }

    @Override // defpackage.znk
    public final void O(int i, onk onkVar) throws kj2 {
        V((i << 3) | 2);
        Q(onkVar);
    }

    @Override // defpackage.znk
    public final void Q(onk onkVar) throws kj2 {
        V(onkVar.d());
        onkVar.i(this);
    }

    @Override // defpackage.znk
    public final void R(int i, byte[] bArr) throws kj2 {
        V(i);
        a0(bArr, 0, i);
    }

    @Override // defpackage.znk
    public final void S(ink inkVar) throws kj2 {
        V(((gok) inkVar).c(null));
        ((gok) inkVar).f(this);
    }

    @Override // defpackage.znk
    public final void T(byte b) throws kj2 {
        int i = this.v;
        try {
            int i2 = i + 1;
            try {
                this.t[i] = b;
                this.v = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new kj2(i, this.u, 1, e, (byte) 5);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // defpackage.znk
    public final void U(int i) throws kj2 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i >= 0) {
            V(i);
            return;
        }
        int i2 = this.v;
        try {
            byte[] bArr = this.t;
            long j = i;
            int i3 = i2 + 1;
            try {
                bArr[i2] = (byte) (((int) j) | 128);
                int i4 = i2 + 2;
                try {
                    bArr[i3] = (byte) (((int) (j >>> 7)) | 128);
                    int i5 = i2 + 3;
                    bArr[i4] = (byte) (((int) (j >>> 14)) | 128);
                    i4 = i2 + 4;
                    bArr[i5] = (byte) (((int) (j >>> 21)) | 128);
                    int i6 = i2 + 5;
                    bArr[i4] = (byte) (((int) (j >>> 28)) | 128);
                    int i7 = i2 + 6;
                    try {
                        bArr[i6] = -1;
                        int i8 = i2 + 7;
                        bArr[i7] = -1;
                        i7 = i2 + 8;
                        bArr[i8] = -1;
                        i3 = i2 + 9;
                        bArr[i7] = -1;
                        i2 += 10;
                        bArr[i3] = 1;
                        this.v = i2;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i2 = i7;
                        throw new kj2(i2, this.u, 10, indexOutOfBoundsException, (byte) 5);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i2 = i4;
                }
            } catch (IndexOutOfBoundsException e3) {
                i2 = i3;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0011: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:18), block:B:8:0x0010 */
    @Override // defpackage.znk
    public final void V(int i) throws kj2 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2;
        int i3 = this.v;
        int i4 = i & (-128);
        try {
            byte[] bArr = this.t;
            try {
                if (i4 == 0) {
                    int i5 = i3 + 1;
                    bArr[i3] = (byte) i;
                    this.v = i5;
                    return;
                }
                int i6 = i3 + 1;
                bArr[i3] = (byte) (i | 128);
                int i7 = i >>> 7;
                if ((i7 & (-128)) == 0) {
                    int i8 = i3 + 2;
                    bArr[i6] = (byte) i7;
                    this.v = i8;
                    return;
                }
                int i9 = i3 + 2;
                try {
                    bArr[i6] = (byte) (i7 | 128);
                    int i10 = i >>> 14;
                    if ((i10 & (-128)) == 0) {
                        int i11 = i3 + 3;
                        bArr[i9] = (byte) i10;
                        this.v = i11;
                        return;
                    }
                    int i12 = i3 + 3;
                    bArr[i9] = (byte) (i10 | 128);
                    int i13 = i >>> 21;
                    if ((i13 & (-128)) == 0) {
                        int i14 = i3 + 4;
                        bArr[i12] = (byte) i13;
                        this.v = i14;
                    } else {
                        i9 = i3 + 4;
                        bArr[i12] = (byte) (i13 | 128);
                        int i15 = i3 + 5;
                        bArr[i9] = (byte) (i >>> 28);
                        this.v = i15;
                    }
                } catch (IndexOutOfBoundsException e) {
                    indexOutOfBoundsException = e;
                    i3 = i9;
                    throw new kj2(i3, this.u, 1, indexOutOfBoundsException, (byte) 5);
                }
            } catch (IndexOutOfBoundsException e2) {
                indexOutOfBoundsException = e2;
                i3 = i2;
            }
        } catch (IndexOutOfBoundsException e3) {
            indexOutOfBoundsException = e3;
        }
    }

    @Override // defpackage.znk
    public final void W(int i) throws kj2 {
        int i2 = this.v;
        try {
            byte[] bArr = this.t;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.v = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(i2, this.u, 4, e, (byte) 5);
        }
    }

    @Override // defpackage.znk
    public final void X(long j) throws kj2 {
        long j2 = j & (-128);
        int i = this.v;
        try {
            byte[] bArr = this.t;
            if (j2 == 0) {
                bArr[i] = (byte) j;
                this.v = i + 1;
                return;
            }
            bArr[i] = (byte) (((int) j) | 128);
            int i2 = i + 1;
            long j3 = j >>> 7;
            long j4 = j3 & (-128);
            int i3 = (int) j3;
            if (j4 == 0) {
                bArr[i2] = (byte) i3;
                this.v = i + 2;
                return;
            }
            bArr[i2] = (byte) (i3 | 128);
            int i4 = i + 2;
            long j5 = j >>> 14;
            long j6 = j5 & (-128);
            int i5 = (int) j5;
            if (j6 == 0) {
                bArr[i4] = (byte) i5;
                this.v = i + 3;
                return;
            }
            bArr[i4] = (byte) (i5 | 128);
            int i6 = i + 3;
            long j7 = j >>> 21;
            long j8 = j7 & (-128);
            int i7 = (int) j7;
            if (j8 == 0) {
                bArr[i6] = (byte) i7;
                this.v = i + 4;
                return;
            }
            bArr[i6] = (byte) (i7 | 128);
            int i8 = i + 4;
            long j9 = j >>> 28;
            long j10 = j9 & (-128);
            int i9 = (int) j9;
            if (j10 == 0) {
                bArr[i8] = (byte) i9;
                this.v = i + 5;
                return;
            }
            bArr[i8] = (byte) (i9 | 128);
            int i10 = i + 5;
            long j11 = j >>> 35;
            long j12 = j11 & (-128);
            int i11 = (int) j11;
            if (j12 == 0) {
                bArr[i10] = (byte) i11;
                this.v = i + 6;
                return;
            }
            bArr[i10] = (byte) (i11 | 128);
            int i12 = i + 6;
            long j13 = j >>> 42;
            long j14 = j13 & (-128);
            int i13 = (int) j13;
            if (j14 == 0) {
                bArr[i12] = (byte) i13;
                this.v = i + 7;
                return;
            }
            bArr[i12] = (byte) (i13 | 128);
            int i14 = i + 7;
            long j15 = j >>> 49;
            long j16 = j15 & (-128);
            int i15 = (int) j15;
            if (j16 == 0) {
                bArr[i14] = (byte) i15;
                this.v = i + 8;
                return;
            }
            bArr[i14] = (byte) (i15 | 128);
            int i16 = i + 8;
            long j17 = j >>> 56;
            int i17 = (int) j17;
            if (((-128) & j17) == 0) {
                bArr[i16] = (byte) i17;
                this.v = i + 9;
            } else {
                bArr[i16] = (byte) (i17 | 128);
                bArr[i + 9] = (byte) (j >>> 63);
                this.v = i + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(i, this.u, 1, e, (byte) 5);
        }
    }

    @Override // defpackage.znk
    public final void Y(long j) throws kj2 {
        int i = this.v;
        try {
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
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(i, this.u, 8, e, (byte) 5);
        }
    }

    @Override // defpackage.znk
    public final void Z(String str) throws kj2 {
        int i = xpk.a;
        int i2 = this.v;
        try {
            int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(str.length()) * 9)) >>> 6;
            int i3 = i2 + iNumberOfLeadingZeros;
            this.v = i3;
            byte[] bArr = this.t;
            int iC = (xpk.c(str, bArr, i3, bArr.length - i3) - i2) - iNumberOfLeadingZeros;
            int iNumberOfLeadingZeros2 = (352 - (Integer.numberOfLeadingZeros(iC) * 9)) >>> 6;
            if (iNumberOfLeadingZeros2 != iNumberOfLeadingZeros) {
                System.arraycopy(bArr, i3, bArr, i2 + iNumberOfLeadingZeros2, iC);
            }
            this.v = i2;
            V(iC);
            this.v = i2 + iNumberOfLeadingZeros2 + iC;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(e);
        }
    }

    public final void a0(byte[] bArr, int i, int i2) throws kj2 {
        try {
            System.arraycopy(bArr, i, this.t, this.v, i2);
            this.v += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(this.v, this.u, i2, e, (byte) 5);
        }
    }

    public final int b0() {
        return this.u - this.v;
    }
}
