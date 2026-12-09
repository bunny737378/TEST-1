package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class ij2 {
    public final byte[] a;
    public final int b;
    public int c;
    public Object d;

    public ij2(byte[] bArr, int i, byte b) {
        switch (b) {
            case 1:
                int length = bArr.length;
                if (((length - i) | i) < 0) {
                    Locale locale = Locale.US;
                    ds.i(bjb.i(length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
                    throw null;
                }
                this.a = bArr;
                this.c = 0;
                this.b = i;
                return;
            default:
                if (((bArr.length - i) | i) < 0) {
                    Locale locale2 = Locale.US;
                    ds.i(bjb.i(bArr.length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
                    throw null;
                }
                this.a = bArr;
                this.c = 0;
                this.b = i;
                return;
        }
    }

    public static int E(int i) {
        return tb2.b(i, 9, 352) >>> 6;
    }

    public static int F(long j) {
        return tb2.c(9, 640, j) >>> 6;
    }

    public static int a(int i) {
        return c((i << 1) ^ (i >> 31));
    }

    public static int b(int i) {
        return c(i << 3);
    }

    public static int c(int i) {
        return tb2.b(i, 9, 352) >>> 6;
    }

    public static int d(long j) {
        return tb2.c(9, 640, j) >>> 6;
    }

    public final void A(int i, int i2) throws kj2 {
        B(i << 3);
        B(i2);
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0011: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:18), block:B:8:0x0010 */
    public final void B(int i) throws kj2 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2;
        int i3 = this.c;
        int i4 = i & (-128);
        try {
            byte[] bArr = this.a;
            try {
                if (i4 == 0) {
                    int i5 = i3 + 1;
                    bArr[i3] = (byte) i;
                    this.c = i5;
                    return;
                }
                int i6 = i3 + 1;
                bArr[i3] = (byte) (i | 128);
                int i7 = i >>> 7;
                if ((i7 & (-128)) == 0) {
                    int i8 = i3 + 2;
                    bArr[i6] = (byte) i7;
                    this.c = i8;
                    return;
                }
                int i9 = i3 + 2;
                try {
                    bArr[i6] = (byte) (i7 | 128);
                    int i10 = i >>> 14;
                    if ((i10 & (-128)) == 0) {
                        int i11 = i3 + 3;
                        bArr[i9] = (byte) i10;
                        this.c = i11;
                        return;
                    }
                    int i12 = i3 + 3;
                    bArr[i9] = (byte) (i10 | 128);
                    int i13 = i >>> 21;
                    if ((i13 & (-128)) == 0) {
                        int i14 = i3 + 4;
                        bArr[i12] = (byte) i13;
                        this.c = i14;
                    } else {
                        i9 = i3 + 4;
                        bArr[i12] = (byte) (i13 | 128);
                        int i15 = i3 + 5;
                        bArr[i9] = (byte) (i >>> 28);
                        this.c = i15;
                    }
                } catch (IndexOutOfBoundsException e) {
                    indexOutOfBoundsException = e;
                    i3 = i9;
                    throw new kj2(i3, this.b, 1, indexOutOfBoundsException, (byte) 6);
                }
            } catch (IndexOutOfBoundsException e2) {
                indexOutOfBoundsException = e2;
                i3 = i2;
            }
        } catch (IndexOutOfBoundsException e3) {
            indexOutOfBoundsException = e3;
        }
    }

    public final void C(int i, long j) throws kj2 {
        B(i << 3);
        D(j);
    }

    public final void D(long j) throws kj2 {
        long j2 = j & (-128);
        int i = this.c;
        try {
            byte[] bArr = this.a;
            if (j2 == 0) {
                bArr[i] = (byte) j;
                this.c = i + 1;
                return;
            }
            bArr[i] = (byte) (((int) j) | 128);
            int i2 = i + 1;
            long j3 = j >>> 7;
            long j4 = j3 & (-128);
            int i3 = (int) j3;
            if (j4 == 0) {
                bArr[i2] = (byte) i3;
                this.c = i + 2;
                return;
            }
            bArr[i2] = (byte) (i3 | 128);
            int i4 = i + 2;
            long j5 = j >>> 14;
            long j6 = j5 & (-128);
            int i5 = (int) j5;
            if (j6 == 0) {
                bArr[i4] = (byte) i5;
                this.c = i + 3;
                return;
            }
            bArr[i4] = (byte) (i5 | 128);
            int i6 = i + 3;
            long j7 = j >>> 21;
            long j8 = j7 & (-128);
            int i7 = (int) j7;
            if (j8 == 0) {
                bArr[i6] = (byte) i7;
                this.c = i + 4;
                return;
            }
            bArr[i6] = (byte) (i7 | 128);
            int i8 = i + 4;
            long j9 = j >>> 28;
            long j10 = j9 & (-128);
            int i9 = (int) j9;
            if (j10 == 0) {
                bArr[i8] = (byte) i9;
                this.c = i + 5;
                return;
            }
            bArr[i8] = (byte) (i9 | 128);
            int i10 = i + 5;
            long j11 = j >>> 35;
            long j12 = j11 & (-128);
            int i11 = (int) j11;
            if (j12 == 0) {
                bArr[i10] = (byte) i11;
                this.c = i + 6;
                return;
            }
            bArr[i10] = (byte) (i11 | 128);
            int i12 = i + 6;
            long j13 = j >>> 42;
            long j14 = j13 & (-128);
            int i13 = (int) j13;
            if (j14 == 0) {
                bArr[i12] = (byte) i13;
                this.c = i + 7;
                return;
            }
            bArr[i12] = (byte) (i13 | 128);
            int i14 = i + 7;
            long j15 = j >>> 49;
            long j16 = j15 & (-128);
            int i15 = (int) j15;
            if (j16 == 0) {
                bArr[i14] = (byte) i15;
                this.c = i + 8;
                return;
            }
            bArr[i14] = (byte) (i15 | 128);
            int i16 = i + 8;
            long j17 = j >>> 56;
            int i17 = (int) j17;
            if (((-128) & j17) == 0) {
                bArr[i16] = (byte) i17;
                this.c = i + 9;
            } else {
                bArr[i16] = (byte) (i17 | 128);
                bArr[i + 9] = (byte) (j >>> 63);
                this.c = i + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(i, this.b, 1, e, (byte) 6);
        }
    }

    public final void e(byte b) throws kj2 {
        int i = this.c;
        try {
            int i2 = i + 1;
            try {
                this.a[i] = b;
                this.c = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new kj2(i, this.b, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    public final void f(byte[] bArr, int i, int i2) throws kj2 {
        try {
            System.arraycopy(bArr, i, this.a, this.c, i2);
            this.c += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(this.c, this.b, i2, e);
        }
    }

    public final void g(int i, int i2) throws kj2 {
        m(i, 5);
        h(i2);
    }

    public final void h(int i) throws kj2 {
        int i2 = this.c;
        try {
            byte[] bArr = this.a;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.c = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(i2, this.b, 4, e);
        }
    }

    public final void i(long j) throws kj2 {
        int i = this.c;
        try {
            byte[] bArr = this.a;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.c = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(i, this.b, 8, e);
        }
    }

    public final void j(int i, int i2) throws kj2 {
        m(i, 0);
        k(i2);
    }

    public final void k(int i) throws kj2 {
        if (i >= 0) {
            o(i);
            return;
        }
        long j = i;
        int i2 = this.c;
        try {
            byte[] bArr = this.a;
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
                        this.c = i2;
                    } catch (IndexOutOfBoundsException e) {
                        int i9 = i7;
                        e = e;
                        i2 = i9;
                        throw new kj2(i2, this.b, 10, e);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    e = e2;
                    i2 = i4;
                }
            } catch (IndexOutOfBoundsException e3) {
                e = e3;
                i2 = i3;
            }
        } catch (IndexOutOfBoundsException e4) {
            e = e4;
        }
    }

    public final void l(String str) throws kj2 {
        int i = this.c;
        try {
            int iC = c(str.length() * 3);
            int iC2 = c(str.length());
            byte[] bArr = this.a;
            if (iC2 != iC) {
                bki bkiVar = tvi.a;
                o(bkiVar.x(str));
                int i2 = this.c;
                this.c = bkiVar.v(str, bArr, i2, bArr.length - i2);
                return;
            }
            int i3 = i + iC2;
            this.c = i3;
            int iV = tvi.a.v(str, bArr, i3, bArr.length - i3);
            this.c = i;
            o((iV - i) - iC2);
            this.c = iV;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(e);
        }
    }

    public final void m(int i, int i2) throws kj2 {
        o((i << 3) | i2);
    }

    public final void n(int i, int i2) throws kj2 {
        m(i, 0);
        o(i2);
    }

    public final void o(int i) throws kj2 {
        int i2 = this.c;
        int i3 = i & (-128);
        try {
            byte[] bArr = this.a;
            try {
                if (i3 == 0) {
                    int i4 = i2 + 1;
                    bArr[i2] = (byte) i;
                    this.c = i4;
                    return;
                }
                int i5 = i2 + 1;
                bArr[i2] = (byte) (i | 128);
                int i6 = i >>> 7;
                if ((i6 & (-128)) == 0) {
                    int i7 = i2 + 2;
                    bArr[i5] = (byte) i6;
                    this.c = i7;
                    return;
                }
                int i8 = i2 + 2;
                try {
                    bArr[i5] = (byte) (i6 | 128);
                    int i9 = i >>> 14;
                    if ((i9 & (-128)) == 0) {
                        int i10 = i2 + 3;
                        bArr[i8] = (byte) i9;
                        this.c = i10;
                        return;
                    }
                    int i11 = i2 + 3;
                    try {
                        bArr[i8] = (byte) (i9 | 128);
                        int i12 = i >>> 21;
                        if ((i12 & (-128)) == 0) {
                            int i13 = i2 + 4;
                            bArr[i11] = (byte) i12;
                            this.c = i13;
                            return;
                        } else {
                            i8 = i2 + 4;
                            bArr[i11] = (byte) (i12 | 128);
                            int i14 = i2 + 5;
                            bArr[i8] = (byte) (i >>> 28);
                            this.c = i14;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e) {
                        e = e;
                        i2 = i11;
                    }
                } catch (IndexOutOfBoundsException e2) {
                    e = e2;
                    i2 = i8;
                }
                throw new kj2(i2, this.b, 1, e);
            } catch (IndexOutOfBoundsException e3) {
                e = e3;
                i2 = i3;
            }
        } catch (IndexOutOfBoundsException e4) {
            e = e4;
        }
    }

    public final void p(long j) throws kj2 {
        int i = this.c;
        long j2 = j & (-128);
        try {
            byte[] bArr = this.a;
            if (j2 == 0) {
                bArr[i] = (byte) j;
                this.c = i + 1;
                return;
            }
            bArr[i] = (byte) (((int) j) | 128);
            long j3 = j >>> 7;
            if ((j3 & (-128)) == 0) {
                bArr[i + 1] = (byte) j3;
                this.c = i + 2;
                return;
            }
            bArr[i + 1] = (byte) (((int) j3) | 128);
            long j4 = j >>> 14;
            if ((j4 & (-128)) == 0) {
                bArr[i + 2] = (byte) j4;
                this.c = i + 3;
                return;
            }
            bArr[i + 2] = (byte) (((int) j4) | 128);
            long j5 = j >>> 21;
            if ((j5 & (-128)) == 0) {
                bArr[i + 3] = (byte) j5;
                this.c = i + 4;
                return;
            }
            bArr[i + 3] = (byte) (((int) j5) | 128);
            long j6 = j >>> 28;
            if ((j6 & (-128)) == 0) {
                bArr[i + 4] = (byte) j6;
                this.c = i + 5;
                return;
            }
            bArr[i + 4] = (byte) (((int) j6) | 128);
            long j7 = j >>> 35;
            if ((j7 & (-128)) == 0) {
                bArr[i + 5] = (byte) j7;
                this.c = i + 6;
                return;
            }
            bArr[i + 5] = (byte) (((int) j7) | 128);
            long j8 = j >>> 42;
            if ((j8 & (-128)) == 0) {
                bArr[i + 6] = (byte) j8;
                this.c = i + 7;
                return;
            }
            bArr[i + 6] = (byte) (((int) j8) | 128);
            long j9 = j >>> 49;
            if ((j9 & (-128)) == 0) {
                bArr[i + 7] = (byte) j9;
                this.c = i + 8;
                return;
            }
            bArr[i + 7] = (byte) (((int) j9) | 128);
            long j10 = j >>> 56;
            if (((-128) & j10) == 0) {
                bArr[i + 8] = (byte) j10;
                this.c = i + 9;
            } else {
                bArr[i + 8] = (byte) (((int) j10) | 128);
                bArr[i + 9] = (byte) (j >>> 63);
                this.c = i + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(i, this.b, 1, e);
        }
    }

    public final void q(byte b) throws kj2 {
        int i = this.c;
        try {
            int i2 = i + 1;
            try {
                this.a[i] = b;
                this.c = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new kj2(i, this.b, 1, e, (byte) 6);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    public final void r(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, i, this.a, this.c, i2);
            this.c += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(this.c, this.b, i2, e, (byte) 6);
        }
    }

    public final void s(int i, int i2) throws kj2 {
        B((i << 3) | 5);
        t(i2);
    }

    public final void t(int i) throws kj2 {
        int i2 = this.c;
        try {
            byte[] bArr = this.a;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.c = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(i2, this.b, 4, e, (byte) 6);
        }
    }

    public final void u(int i, long j) throws kj2 {
        B((i << 3) | 1);
        v(j);
    }

    public final void v(long j) throws kj2 {
        int i = this.c;
        try {
            byte[] bArr = this.a;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.c = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(i, this.b, 8, e, (byte) 6);
        }
    }

    public final void w(int i, int i2) throws kj2 {
        B(i << 3);
        x(i2);
    }

    public final void x(int i) throws kj2 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i >= 0) {
            B(i);
            return;
        }
        int i2 = this.c;
        try {
            byte[] bArr = this.a;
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
                        this.c = i2;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i2 = i7;
                        throw new kj2(i2, this.b, 10, indexOutOfBoundsException, (byte) 6);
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

    public final void y(String str) throws kj2 {
        int i = this.c;
        try {
            int iE = E(str.length() * 3);
            int iE2 = E(str.length());
            byte[] bArr = this.a;
            if (iE2 != iE) {
                int i2 = l5l.a;
                B(e9e.N(str));
                int i3 = this.c;
                this.c = l5l.a(str, bArr, i3, bArr.length - i3);
                return;
            }
            int i4 = i + iE2;
            this.c = i4;
            int iA = l5l.a(str, bArr, i4, bArr.length - i4);
            this.c = i;
            B((iA - i) - iE2);
            this.c = iA;
        } catch (IndexOutOfBoundsException e) {
            throw new kj2(e);
        }
    }

    public final void z(int i, int i2) throws kj2 {
        B((i << 3) | i2);
    }
}
