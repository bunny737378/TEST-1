package defpackage;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class fj2 extends gj2 {
    public final FileInputStream d;
    public final byte[] e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k = Integer.MAX_VALUE;

    public fj2(FileInputStream fileInputStream) {
        byte[] bArr = m67.a;
        this.d = fileInputStream;
        this.e = new byte[4096];
        this.f = 0;
        this.h = 0;
        this.j = 0;
    }

    public static boolean h0(int i, int i2, int i3) {
        return i3 < i || i2 > i3 - i;
    }

    @Override // defpackage.gj2
    public final void a(int i) throws p87 {
        if (this.i != i) {
            throw new p87("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.gj2
    public final int b() {
        return this.j + this.h;
    }

    @Override // defpackage.gj2
    public final boolean c() {
        return this.h == this.f && !t0(1);
    }

    @Override // defpackage.gj2
    public final void d(int i) {
        this.k = i;
        q0();
    }

    @Override // defpackage.gj2
    public final int e(int i) throws p87 {
        if (i < 0) {
            throw p87.d();
        }
        int i2 = this.j + this.h;
        if (i > Integer.MAX_VALUE - i2) {
            throw new p87("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (h0(i2, i, this.k)) {
            throw p87.e();
        }
        int i3 = this.k;
        this.k = i2 + i;
        q0();
        return i3;
    }

    @Override // defpackage.gj2
    public final boolean f() {
        return o0() != 0;
    }

    @Override // defpackage.gj2
    public final vt1 g() throws IOException {
        int iN0 = n0();
        int i = this.f;
        int i2 = this.h;
        int i3 = i - i2;
        byte[] bArr = this.e;
        if (iN0 <= i3 && iN0 > 0) {
            vt1 vt1VarD = st1.d(bArr, i2, iN0);
            this.h += iN0;
            return vt1VarD;
        }
        if (iN0 == 0) {
            return st1.t;
        }
        if (iN0 < 0) {
            throw p87.d();
        }
        byte[] bArrJ0 = j0(iN0);
        if (bArrJ0 != null) {
            return st1.d(bArrJ0, 0, bArrJ0.length);
        }
        int i4 = this.h;
        int i5 = this.f;
        int length = i5 - i4;
        this.j += i5;
        this.h = 0;
        this.f = 0;
        ArrayList arrayListK0 = k0(iN0 - length);
        byte[] bArr2 = new byte[iN0];
        System.arraycopy(bArr, i4, bArr2, 0, length);
        int size = arrayListK0.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayListK0.get(i6);
            i6++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        try {
            vt1 vt1Var = st1.t;
            return iN0 == 0 ? st1.t : new vt1(bArr2);
        } catch (p87 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    @Override // defpackage.gj2
    public final double h() {
        return Double.longBitsToDouble(m0());
    }

    @Override // defpackage.gj2
    public final int i() {
        return n0();
    }

    public final byte[] i0(int i) throws IOException {
        byte[] bArrJ0 = j0(i);
        if (bArrJ0 != null) {
            return bArrJ0;
        }
        int i2 = this.h;
        int i3 = this.f;
        int length = i3 - i2;
        this.j += i3;
        this.h = 0;
        this.f = 0;
        ArrayList arrayListK0 = k0(i - length);
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, i2, bArr, 0, length);
        int size = arrayListK0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListK0.get(i4);
            i4++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }

    @Override // defpackage.gj2
    public final int j() {
        return l0();
    }

    public final byte[] j0(int i) throws IOException {
        if (i == 0) {
            return m67.a;
        }
        if (i < 0) {
            throw p87.d();
        }
        int i2 = this.j + this.h;
        if (h0(i2, i, Integer.MAX_VALUE)) {
            throw new p87("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (h0(i2, i, this.k)) {
            int i3 = this.k;
            if (i3 >= i2) {
                s0(i3 - i2);
            }
            throw p87.e();
        }
        int i4 = this.f - this.h;
        int i5 = i - i4;
        FileInputStream fileInputStream = this.d;
        if (i5 >= 4096) {
            try {
                if (i5 > fileInputStream.available()) {
                    return null;
                }
            } catch (p87 e) {
                e.q = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, this.h, bArr, 0, i4);
        this.j += this.f;
        this.h = 0;
        this.f = 0;
        while (i4 < i) {
            try {
                int i6 = fileInputStream.read(bArr, i4, i - i4);
                if (i6 == -1) {
                    throw p87.e();
                }
                this.j += i6;
                i4 += i6;
            } catch (p87 e2) {
                e2.q = true;
                throw e2;
            }
        }
        return bArr;
    }

    @Override // defpackage.gj2
    public final long k() {
        return m0();
    }

    public final ArrayList k0(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                try {
                    int i3 = this.d.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        throw p87.e();
                    }
                    this.j += i3;
                    i2 += i3;
                } catch (p87 e) {
                    e.q = true;
                    throw e;
                }
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    @Override // defpackage.gj2
    public final float l() {
        return Float.intBitsToFloat(l0());
    }

    public final int l0() throws p87 {
        int i = this.h;
        if (this.f - i < 4) {
            r0(4);
            i = this.h;
        }
        this.h = i + 4;
        byte[] bArr = this.e;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    @Override // defpackage.gj2
    public final int m() {
        return n0();
    }

    public final long m0() throws p87 {
        int i = this.h;
        if (this.f - i < 8) {
            r0(8);
            i = this.h;
        }
        this.h = i + 8;
        byte[] bArr = this.e;
        return (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    @Override // defpackage.gj2
    public final long n() {
        return o0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        if (r3[r2] < 0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int n0() {
        /*
            r6 = this;
            int r0 = r6.h
            int r1 = r6.f
            if (r1 == r0) goto L68
            int r2 = r0 + 1
            byte[] r3 = r6.e
            r4 = r3[r0]
            if (r4 < 0) goto L11
            r6.h = r2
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
            long r0 = r6.p0()
            int r6 = (int) r0
            return r6
        L6e:
            r6.h = r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj2.n0():int");
    }

    @Override // defpackage.gj2
    public final int o() {
        return l0();
    }

    public final long o0() {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        int i2 = this.h;
        int i3 = this.f;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.e;
            byte b = bArr[i2];
            if (b >= 0) {
                this.h = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = b ^ (bArr[i4] << 7);
                if (i6 >= 0) {
                    int i7 = i2 + 3;
                    int i8 = i6 ^ (bArr[i5] << 14);
                    if (i8 < 0) {
                        i5 = i2 + 4;
                        int i9 = i8 ^ (bArr[i7] << 21);
                        if (i9 < 0) {
                            i = i9 ^ (-2080896);
                        } else {
                            i7 = i2 + 5;
                            long j5 = ((long) i9) ^ (((long) bArr[i5]) << 28);
                            if (j5 >= 0) {
                                j2 = 266354560;
                            } else {
                                i5 = i2 + 6;
                                long j6 = j5 ^ (((long) bArr[i7]) << 35);
                                if (j6 < 0) {
                                    j = -34093383808L;
                                } else {
                                    i7 = i2 + 7;
                                    j5 = j6 ^ (((long) bArr[i5]) << 42);
                                    if (j5 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i5 = i2 + 8;
                                        j6 = j5 ^ (((long) bArr[i7]) << 49);
                                        if (j6 < 0) {
                                            j = -558586000294016L;
                                        } else {
                                            i7 = i2 + 9;
                                            j5 = j6 ^ (((long) bArr[i5]) << 56);
                                            if (j5 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                i5 = i2 + 10;
                                                j6 = j5 ^ (((long) bArr[i7]) << 63);
                                                if (j6 >= 0) {
                                                    j = -9151873028817141888L;
                                                }
                                            }
                                        }
                                    }
                                }
                                j3 = j ^ j6;
                            }
                            j4 = j2 ^ j5;
                        }
                        this.h = i5;
                        return j3;
                    }
                    j4 = i8 ^ 16256;
                    i5 = i7;
                    j3 = j4;
                    this.h = i5;
                    return j3;
                }
                i = i6 ^ (-128);
                j3 = i;
                this.h = i5;
                return j3;
            }
        }
        return p0();
    }

    @Override // defpackage.gj2
    public final long p() {
        return m0();
    }

    public final long p0() throws p87 {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.h == this.f) {
                r0(1);
            }
            int i2 = this.h;
            this.h = i2 + 1;
            byte b = this.e[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        throw p87.c();
    }

    @Override // defpackage.gj2
    public final int q() {
        int iN0 = n0();
        return (iN0 >>> 1) ^ (-(iN0 & 1));
    }

    public final void q0() {
        int i = this.f + this.g;
        this.f = i;
        int i2 = this.j + i;
        int i3 = this.k;
        if (i2 <= i3) {
            this.g = 0;
            return;
        }
        int i4 = i2 - i3;
        this.g = i4;
        this.f = i - i4;
    }

    @Override // defpackage.gj2
    public final long r() {
        long jO0 = o0();
        return (jO0 >>> 1) ^ (-(jO0 & 1));
    }

    public final void r0(int i) throws p87 {
        if (t0(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.j) - this.h) {
            throw p87.e();
        }
        throw new p87("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    @Override // defpackage.gj2
    public final String s() throws p87 {
        int iN0 = n0();
        byte[] bArr = this.e;
        if (iN0 > 0) {
            int i = this.f;
            int i2 = this.h;
            if (iN0 <= i - i2) {
                String str = new String(bArr, i2, iN0, StandardCharsets.UTF_8);
                this.h += iN0;
                return str;
            }
        }
        if (iN0 == 0) {
            return "";
        }
        if (iN0 < 0) {
            throw p87.d();
        }
        if (iN0 > this.f) {
            return new String(i0(iN0), StandardCharsets.UTF_8);
        }
        r0(iN0);
        String str2 = new String(bArr, this.h, iN0, StandardCharsets.UTF_8);
        this.h += iN0;
        return str2;
    }

    public final void s0(int i) throws p87 {
        int i2 = this.f;
        int i3 = this.h;
        if (i <= i2 - i3 && i >= 0) {
            this.h = i3 + i;
            return;
        }
        FileInputStream fileInputStream = this.d;
        if (i < 0) {
            throw p87.d();
        }
        int i4 = this.j + i3;
        if (h0(i4, i, Integer.MAX_VALUE)) {
            throw new p87("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        if (h0(i4, i, this.k)) {
            int i5 = this.k;
            if (i5 >= i4) {
                s0(i5 - i4);
            }
            throw p87.e();
        }
        int i6 = this.j;
        int i7 = this.h;
        this.j = i6 + i7;
        int i8 = this.f - i7;
        this.f = 0;
        this.h = 0;
        while (i8 < i) {
            long j = i - i8;
            try {
                try {
                    long jSkip = fileInputStream.skip(j);
                    if (jSkip >= 0 && jSkip <= j) {
                        if (jSkip == 0) {
                            break;
                        } else {
                            i8 += (int) jSkip;
                        }
                    } else {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                } catch (p87 e) {
                    e.q = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.j += i8;
                q0();
                throw th;
            }
        }
        this.j += i8;
        q0();
        if (i8 >= i) {
            return;
        }
        int i9 = this.f;
        int i10 = i9 - this.h;
        this.h = i9;
        r0(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.f;
            if (i11 <= i12) {
                this.h = i11;
                return;
            } else {
                i10 += i12;
                this.h = i12;
                r0(1);
            }
        }
    }

    @Override // defpackage.gj2
    public final String t() throws IOException {
        int iN0 = n0();
        int i = this.h;
        int i2 = this.f;
        int i3 = i2 - i;
        byte[] bArrI0 = this.e;
        if (iN0 <= i3 && iN0 > 0) {
            this.h = i + iN0;
        } else {
            if (iN0 == 0) {
                return "";
            }
            if (iN0 < 0) {
                throw p87.d();
            }
            i = 0;
            if (iN0 <= i2) {
                r0(iN0);
                this.h = iN0;
            } else {
                bArrI0 = i0(iN0);
            }
        }
        if (iN0 != 0) {
            return uvi.a.I(bArrI0, i, iN0);
        }
        ick ickVar = uvi.a;
        return "";
    }

    public final boolean t0(int i) throws IOException {
        FileInputStream fileInputStream = this.d;
        int i2 = this.h;
        if (i2 + i <= this.f) {
            ds.r(tb2.k(i, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i3 = this.j + i2;
        if (!h0(i3, i, Integer.MAX_VALUE) && !h0(i3, i, this.k)) {
            int i4 = this.h;
            byte[] bArr = this.e;
            if (i4 > 0) {
                int i5 = this.f;
                if (i5 > i4) {
                    System.arraycopy(bArr, i4, bArr, 0, i5 - i4);
                }
                this.j += i4;
                this.f -= i4;
                this.h = 0;
            }
            int i6 = this.f;
            try {
                int i7 = fileInputStream.read(bArr, i6, Math.min(bArr.length - i6, (Integer.MAX_VALUE - this.j) - i6));
                if (i7 == 0 || i7 < -1 || i7 > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + i7 + "\nThe InputStream implementation is buggy.");
                }
                if (i7 > 0) {
                    this.f += i7;
                    q0();
                    if (this.f >= i || t0(i)) {
                        return true;
                    }
                }
            } catch (p87 e) {
                e.q = true;
                throw e;
            }
        }
        return false;
    }

    @Override // defpackage.gj2
    public final int u() throws p87 {
        if (c()) {
            this.i = 0;
            return 0;
        }
        int iN0 = n0();
        this.i = iN0;
        if ((iN0 >>> 3) != 0) {
            return iN0;
        }
        throw new p87("Protocol message contained an invalid tag (zero).");
    }

    @Override // defpackage.gj2
    public final int v() {
        return n0();
    }

    @Override // defpackage.gj2
    public final long w() {
        return o0();
    }

    @Override // defpackage.gj2
    public final boolean x(int i) throws p87 {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                s0(8);
                return true;
            }
            if (i2 == 2) {
                s0(n0());
                return true;
            }
            if (i2 == 3) {
                y();
                a(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                if (this.b == 0) {
                    a(0);
                }
                return false;
            }
            if (i2 != 5) {
                throw p87.b();
            }
            s0(4);
            return true;
        }
        int i4 = this.f - this.h;
        byte[] bArr = this.e;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.h;
                this.h = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw p87.c();
        }
        while (i3 < 10) {
            if (this.h == this.f) {
                r0(1);
            }
            int i6 = this.h;
            this.h = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw p87.c();
        return true;
    }
}
