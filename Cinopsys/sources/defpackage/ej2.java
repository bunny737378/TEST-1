package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ej2 {
    public int a;
    public lj1 b;
    public final FileInputStream c;
    public final byte[] d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j = Integer.MAX_VALUE;

    public ej2(FileInputStream fileInputStream) {
        Charset charset = k67.a;
        this.c = fileInputStream;
        this.d = new byte[4096];
        this.e = 0;
        this.g = 0;
        this.i = 0;
    }

    public static int a(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static long b(long j) {
        return (j >>> 1) ^ (-(j & 1));
    }

    public final int A() {
        if (d()) {
            this.h = 0;
            return 0;
        }
        int iR = r();
        this.h = iR;
        if ((iR >>> 3) != 0) {
            return iR;
        }
        throw n87.a();
    }

    public final int B() {
        return r();
    }

    public final long C() {
        return s();
    }

    public final void D() {
        int i = this.e + this.f;
        this.e = i;
        int i2 = this.i + i;
        int i3 = this.j;
        if (i2 <= i3) {
            this.f = 0;
            return;
        }
        int i4 = i2 - i3;
        this.f = i4;
        this.e = i - i4;
    }

    public final void E(int i) throws n87 {
        if (G(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.i) - this.g) {
            throw n87.f();
        }
        throw new n87("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void F(int i) throws n87 {
        int i2 = this.e;
        int i3 = this.g;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.g = i3 + i;
            return;
        }
        FileInputStream fileInputStream = this.c;
        if (i < 0) {
            throw n87.d();
        }
        int i5 = this.i;
        int i6 = i5 + i3;
        int i7 = i6 + i;
        int i8 = this.j;
        if (i7 > i8) {
            F((i8 - i5) - i3);
            throw n87.f();
        }
        this.i = i6;
        this.e = 0;
        this.g = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long jSkip = fileInputStream.skip(j);
                    if (jSkip >= 0 && jSkip <= j) {
                        if (jSkip == 0) {
                            break;
                        } else {
                            i4 += (int) jSkip;
                        }
                    } else {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                } catch (n87 e) {
                    e.q = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.i += i4;
                D();
                throw th;
            }
        }
        this.i += i4;
        D();
        if (i4 >= i) {
            return;
        }
        int i9 = this.e;
        int i10 = i9 - this.g;
        this.g = i9;
        E(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.e;
            if (i11 <= i12) {
                this.g = i11;
                return;
            } else {
                i10 += i12;
                this.g = i12;
                E(1);
            }
        }
    }

    public final boolean G(int i) throws IOException {
        FileInputStream fileInputStream = this.c;
        int i2 = this.g;
        int i3 = i2 + i;
        int i4 = this.e;
        if (i3 <= i4) {
            ds.r(tb2.k(i, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.i;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.j) {
            byte[] bArr = this.d;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                i5 = this.i + i2;
                this.i = i5;
                i4 = this.e - i2;
                this.e = i4;
                this.g = 0;
            }
            try {
                int i6 = fileInputStream.read(bArr, i4, Math.min(bArr.length - i4, (Integer.MAX_VALUE - i5) - i4));
                if (i6 == 0 || i6 < -1 || i6 > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i6 + "\nThe InputStream implementation is buggy.");
                }
                if (i6 > 0) {
                    this.e += i6;
                    D();
                    if (this.e >= i) {
                        return true;
                    }
                    return G(i);
                }
            } catch (n87 e) {
                e.q = true;
                throw e;
            }
        }
        return false;
    }

    public final int c() {
        return this.i + this.g;
    }

    public final boolean d() {
        return this.g == this.e && !G(1);
    }

    public final boolean e() {
        return s() != 0;
    }

    public final double f() {
        return Double.longBitsToDouble(q());
    }

    public final int g() {
        return r();
    }

    public final int h() {
        return p();
    }

    public final long i() {
        return q();
    }

    public final float j() {
        return Float.intBitsToFloat(p());
    }

    public final int k() {
        return r();
    }

    public final long l() {
        return s();
    }

    public final byte[] m(int i) {
        byte[] bArrN = n(i);
        if (bArrN != null) {
            return bArrN;
        }
        int i2 = this.g;
        int i3 = this.e;
        int length = i3 - i2;
        this.i += i3;
        this.g = 0;
        this.e = 0;
        ArrayList arrayListO = o(i - length);
        byte[] bArr = new byte[i];
        System.arraycopy(this.d, i2, bArr, 0, length);
        int size = arrayListO.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListO.get(i4);
            i4++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    public final byte[] n(int i) {
        if (i == 0) {
            return k67.b;
        }
        if (i < 0) {
            throw n87.d();
        }
        int i2 = this.i;
        int i3 = this.g;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw new n87("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.j;
        if (i4 > i5) {
            F((i5 - i2) - i3);
            throw n87.f();
        }
        int i6 = this.e - i3;
        int i7 = i - i6;
        FileInputStream fileInputStream = this.c;
        if (i7 >= 4096) {
            try {
                if (i7 > fileInputStream.available()) {
                    return null;
                }
            } catch (n87 e) {
                e.q = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.d, this.g, bArr, 0, i6);
        this.i += this.e;
        this.g = 0;
        this.e = 0;
        while (i6 < i) {
            try {
                int i8 = fileInputStream.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw n87.f();
                }
                this.i += i8;
                i6 += i8;
            } catch (n87 e2) {
                e2.q = true;
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList o(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = this.c.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    throw n87.f();
                }
                this.i += i3;
                i2 += i3;
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int p() throws n87 {
        int i = this.g;
        if (this.e - i < 4) {
            E(4);
            i = this.g;
        }
        this.g = i + 4;
        byte[] bArr = this.d;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public final long q() throws n87 {
        int i = this.g;
        if (this.e - i < 8) {
            E(8);
            i = this.g;
        }
        this.g = i + 8;
        byte[] bArr = this.d;
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        if (r3[r2] < 0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int r() {
        /*
            r6 = this;
            int r0 = r6.g
            int r1 = r6.e
            if (r1 == r0) goto L68
            int r2 = r0 + 1
            byte[] r3 = r6.d
            r4 = r3[r0]
            if (r4 < 0) goto L11
            r6.g = r2
            return r4
        L11:
            int r1 = r1 - r2
            r5 = 9
            if (r1 < r5) goto L68
            int r1 = r0 + 2
            r2 = r3[r2]
            int r2 = r2 << 7
            r4 = r4 ^ r2
            if (r4 >= 0) goto L22
            r4 = r4 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L6e
        L22:
            int r2 = r0 + 3
            r1 = r3[r1]
            int r1 = r1 << 14
            r4 = r4 ^ r1
            if (r4 < 0) goto L2f
            r4 = r4 ^ 16256(0x3f80, float:2.278E-41)
        L2d:
            r1 = r2
            goto L6e
        L2f:
            int r1 = r0 + 4
            r2 = r3[r2]
            int r2 = r2 << 21
            r4 = r4 ^ r2
            if (r4 >= 0) goto L3d
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r4 = r4 ^ r0
            goto L6e
        L3d:
            int r2 = r0 + 5
            r1 = r3[r1]
            int r5 = r1 << 28
            r4 = r4 ^ r5
            r5 = 266354560(0xfe03f80, float:2.2112565E-29)
            r4 = r4 ^ r5
            if (r1 >= 0) goto L2d
            int r1 = r0 + 6
            r2 = r3[r2]
            if (r2 >= 0) goto L6e
            int r2 = r0 + 7
            r1 = r3[r1]
            if (r1 >= 0) goto L2d
            int r1 = r0 + 8
            r2 = r3[r2]
            if (r2 >= 0) goto L6e
            int r2 = r0 + 9
            r1 = r3[r1]
            if (r1 >= 0) goto L2d
            int r1 = r0 + 10
            r0 = r3[r2]
            if (r0 >= 0) goto L6e
        L68:
            long r0 = r6.t()
            int r6 = (int) r0
            return r6
        L6e:
            r6.g = r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej2.r():int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ad, code lost:
    
        if (r3[r2] < 0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long s() {
        /*
            r12 = this;
            int r0 = r12.g
            int r1 = r12.e
            if (r1 == r0) goto Laf
            int r2 = r0 + 1
            byte[] r3 = r12.d
            r4 = r3[r0]
            if (r4 < 0) goto L12
            r12.g = r2
            long r0 = (long) r4
            return r0
        L12:
            int r1 = r1 - r2
            r5 = 9
            if (r1 < r5) goto Laf
            int r1 = r0 + 2
            r2 = r3[r2]
            int r2 = r2 << 7
            r4 = r4 ^ r2
            if (r4 >= 0) goto L25
            r4 = r4 ^ (-128(0xffffffffffffff80, float:NaN))
        L22:
            long r2 = (long) r4
            goto Lb8
        L25:
            int r2 = r0 + 3
            r1 = r3[r1]
            int r1 = r1 << 14
            r4 = r4 ^ r1
            if (r4 < 0) goto L36
            r4 = r4 ^ 16256(0x3f80, float:2.278E-41)
            long r0 = (long) r4
        L31:
            r10 = r0
            r1 = r2
            r2 = r10
            goto Lb8
        L36:
            int r1 = r0 + 4
            r2 = r3[r2]
            int r2 = r2 << 21
            r4 = r4 ^ r2
            if (r4 >= 0) goto L44
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r4 = r4 ^ r0
            goto L22
        L44:
            long r4 = (long) r4
            int r2 = r0 + 5
            r1 = r3[r1]
            long r6 = (long) r1
            r1 = 28
            long r6 = r6 << r1
            long r4 = r4 ^ r6
            r6 = 0
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L59
            r0 = 266354560(0xfe03f80, double:1.315966377E-315)
        L57:
            long r0 = r0 ^ r4
            goto L31
        L59:
            int r1 = r0 + 6
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 35
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L6d
            r2 = -34093383808(0xfffffff80fe03f80, double:NaN)
        L6b:
            long r2 = r2 ^ r4
            goto Lb8
        L6d:
            int r2 = r0 + 7
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 42
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 < 0) goto L80
            r0 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
            goto L57
        L80:
            int r1 = r0 + 8
            r2 = r3[r2]
            long r8 = (long) r2
            r2 = 49
            long r8 = r8 << r2
            long r4 = r4 ^ r8
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L93
            r2 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
            goto L6b
        L93:
            int r2 = r0 + 9
            r1 = r3[r1]
            long r8 = (long) r1
            r1 = 56
            long r8 = r8 << r1
            long r4 = r4 ^ r8
            r8 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
            long r4 = r4 ^ r8
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 >= 0) goto Lb6
            int r1 = r0 + 10
            r0 = r3[r2]
            long r2 = (long) r0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 >= 0) goto Lb4
        Laf:
            long r0 = r12.t()
            return r0
        Lb4:
            r2 = r4
            goto Lb8
        Lb6:
            r1 = r2
            goto Lb4
        Lb8:
            r12.g = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej2.s():long");
    }

    public final long t() throws n87 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.g == this.e) {
                E(1);
            }
            int i2 = this.g;
            this.g = i2 + 1;
            byte b = this.d[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw new n87("CodedInputStream encountered a malformed varint.");
    }

    public final int u() {
        return p();
    }

    public final long v() {
        return q();
    }

    public final int w() {
        return a(r());
    }

    public final long x() {
        return b(s());
    }

    public final String y() {
        int iR = r();
        byte[] bArr = this.d;
        if (iR > 0) {
            int i = this.e;
            int i2 = this.g;
            if (iR <= i - i2) {
                String str = new String(bArr, i2, iR, k67.a);
                this.g += iR;
                return str;
            }
        }
        if (iR == 0) {
            return "";
        }
        if (iR < 0) {
            throw n87.d();
        }
        if (iR > this.e) {
            return new String(m(iR), k67.a);
        }
        E(iR);
        String str2 = new String(bArr, this.g, iR, k67.a);
        this.g += iR;
        return str2;
    }

    public final String z() {
        int iR = r();
        int i = this.g;
        int i2 = this.e;
        int i3 = i2 - i;
        byte[] bArrM = this.d;
        if (iR <= i3 && iR > 0) {
            this.g = i + iR;
        } else {
            if (iR == 0) {
                return "";
            }
            if (iR < 0) {
                throw n87.d();
            }
            i = 0;
            if (iR <= i2) {
                E(iR);
                this.g = iR;
            } else {
                bArrM = m(iR);
            }
        }
        return svi.a.v(bArrM, i, iR);
    }
}
