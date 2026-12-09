package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class qnk extends gj2 {
    public final InputStream d;
    public int g;
    public int i;
    public int k = Integer.MAX_VALUE;
    public final byte[] e = new byte[4096];
    public int f = 0;
    public int h = 0;
    public int j = 0;

    public /* synthetic */ qnk(InputStream inputStream) {
        this.d = inputStream;
    }

    public static boolean o0(int i, int i2, int i3) {
        return i3 < i || i2 > i3 - i;
    }

    @Override // defpackage.gj2
    public final int A() {
        int i = this.k;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - (this.j + this.h);
    }

    @Override // defpackage.gj2
    public final boolean B() {
        return this.h == this.f && !k0(1);
    }

    @Override // defpackage.gj2
    public final int C() {
        return this.j + this.h;
    }

    @Override // defpackage.gj2
    public final byte[] D(int i) {
        int i2 = this.h;
        if (i > this.f - i2 || i <= 0) {
            return l0(i);
        }
        int i3 = i + i2;
        this.h = i3;
        return Arrays.copyOfRange(this.e, i2, i3);
    }

    @Override // defpackage.gj2
    public final int E(byte[] bArr, int i, int i2) throws IOException {
        if ((bArr.length - i) - i2 < 0 || (i | i2) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f;
        int i4 = this.h;
        int i5 = i3 - i4;
        if (i5 > 0) {
            int iMin = Math.min(i2, i5);
            System.arraycopy(this.e, this.h, bArr, i, iMin);
            this.h += iMin;
            return iMin;
        }
        int iMin2 = Math.min(this.k, Integer.MAX_VALUE) - (this.j + i4);
        if (iMin2 <= 0) {
            return -1;
        }
        try {
            int i6 = this.d.read(bArr, i, Math.min(i2, iMin2));
            if (i6 != -1) {
                this.j += i6;
            }
            return i6;
        } catch (vok e) {
            e.q = true;
            throw e;
        }
    }

    @Override // defpackage.gj2
    public final void F(int i) throws vok {
        InputStream inputStream = this.d;
        int i2 = this.f;
        int i3 = this.h;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.h = i3 + i;
            return;
        }
        if (i < 0) {
            vbd.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return;
        }
        int i5 = this.j + i3;
        if (o0(i5, i, Integer.MAX_VALUE)) {
            vbd.v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return;
        }
        int i6 = this.k;
        if (o0(i5, i, i6)) {
            if (i6 >= i5) {
                F(i6 - i5);
            }
            vbd.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return;
        }
        this.j = i5;
        this.f = 0;
        this.h = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long jSkip = inputStream.skip(j);
                    if (jSkip >= 0 && jSkip <= j) {
                        if (jSkip == 0) {
                            break;
                        } else {
                            i4 += (int) jSkip;
                        }
                    } else {
                        String strValueOf = String.valueOf(inputStream.getClass());
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 31 + String.valueOf(jSkip).length() + 41);
                        sb.append(strValueOf);
                        sb.append("#skip returned invalid result: ");
                        sb.append(jSkip);
                        sb.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb.toString());
                    }
                } catch (vok e) {
                    e.q = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.j += i4;
                i0();
                throw th;
            }
        }
        this.j += i4;
        i0();
        if (i4 >= i) {
            return;
        }
        int i7 = this.f;
        int i8 = i7 - this.h;
        this.h = i7;
        j0(1);
        while (true) {
            int i9 = i - i8;
            int i10 = this.f;
            if (i9 <= i10) {
                this.h = i9;
                return;
            } else {
                i8 += i10;
                this.h = i10;
                j0(1);
            }
        }
    }

    @Override // defpackage.gj2
    public final int J() throws vok {
        if (B()) {
            this.i = 0;
            return 0;
        }
        int iE0 = e0();
        this.i = iE0;
        if ((iE0 >>> 3) != 0) {
            return iE0;
        }
        vbd.v("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // defpackage.gj2
    public final void K(int i) throws vok {
        if (this.i == i) {
            return;
        }
        vbd.v("Protocol message end-group tag did not match expected tag.");
    }

    @Override // defpackage.gj2
    public final boolean L(int i) throws vok {
        int i2 = i & 7;
        if (i2 != 0) {
            if (i2 == 1) {
                F(8);
                return true;
            }
            if (i2 == 2) {
                F(e0());
                return true;
            }
            if (i2 == 3) {
                I();
                K(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                if (this.b == 0) {
                    K(0);
                }
                return false;
            }
            if (i2 == 5) {
                F(4);
                return true;
            }
            vbd.u();
            return false;
        }
        int i3 = this.f - this.h;
        byte[] bArr = this.e;
        if (i3 >= 10) {
            for (int i4 = 0; i4 < 10; i4++) {
                int i5 = this.h;
                this.h = i5 + 1;
                if (bArr[i5] < 0) {
                }
            }
            vbd.v("CodedInputStream encountered a malformed varint.");
            return false;
        }
        for (int i6 = 0; i6 < 10; i6++) {
            if (this.h == this.f) {
                j0(1);
            }
            int i7 = this.h;
            this.h = i7 + 1;
            if (bArr[i7] < 0) {
            }
        }
        vbd.v("CodedInputStream encountered a malformed varint.");
        return false;
        return true;
    }

    @Override // defpackage.gj2
    public final double M() {
        return Double.longBitsToDouble(h0());
    }

    @Override // defpackage.gj2
    public final float N() {
        return Float.intBitsToFloat(q0());
    }

    @Override // defpackage.gj2
    public final long O() {
        return f0();
    }

    @Override // defpackage.gj2
    public final long P() {
        return f0();
    }

    @Override // defpackage.gj2
    public final int Q() {
        return e0();
    }

    @Override // defpackage.gj2
    public final long R() {
        return h0();
    }

    @Override // defpackage.gj2
    public final int S() {
        return q0();
    }

    @Override // defpackage.gj2
    public final boolean T() {
        return f0() != 0;
    }

    @Override // defpackage.gj2
    public final String U() throws vok {
        int iE0 = e0();
        byte[] bArr = this.e;
        if (iE0 > 0) {
            int i = this.f;
            int i2 = this.h;
            if (iE0 <= i - i2) {
                String str = new String(bArr, i2, iE0, StandardCharsets.UTF_8);
                this.h += iE0;
                return str;
            }
        }
        if (iE0 == 0) {
            return "";
        }
        if (iE0 < 0) {
            vbd.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        if (iE0 > this.f) {
            return new String(l0(iE0), StandardCharsets.UTF_8);
        }
        j0(iE0);
        String str2 = new String(bArr, this.h, iE0, StandardCharsets.UTF_8);
        this.h += iE0;
        return str2;
    }

    @Override // defpackage.gj2
    public final String V() throws IOException {
        int iE0 = e0();
        int i = this.h;
        int i2 = this.f;
        int i3 = i2 - i;
        byte[] bArrL0 = this.e;
        if (iE0 <= i3 && iE0 > 0) {
            this.h = i + iE0;
        } else {
            if (iE0 == 0) {
                return "";
            }
            if (iE0 < 0) {
                vbd.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return null;
            }
            i = 0;
            if (iE0 <= i2) {
                j0(iE0);
                this.h = iE0;
            } else {
                bArrL0 = l0(iE0);
            }
        }
        return xpk.d(bArrL0, i, iE0);
    }

    @Override // defpackage.gj2
    public final nnk W() throws IOException {
        int iE0 = e0();
        int i = this.f;
        int i2 = this.h;
        int i3 = i - i2;
        byte[] bArr = this.e;
        if (iE0 <= i3 && iE0 > 0) {
            nnk nnkVarO = onk.o(bArr, i2, iE0);
            this.h += iE0;
            return nnkVarO;
        }
        if (iE0 == 0) {
            return onk.t;
        }
        if (iE0 < 0) {
            vbd.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        byte[] bArrM0 = m0(iE0);
        if (bArrM0 != null) {
            return onk.o(bArrM0, 0, bArrM0.length);
        }
        int i4 = this.h;
        int i5 = this.f;
        int i6 = i5 - i4;
        this.j += i5;
        this.h = 0;
        this.f = 0;
        ArrayList arrayListN0 = n0(iE0 - i6);
        byte[] bArr2 = new byte[iE0];
        System.arraycopy(bArr, i4, bArr2, 0, i6);
        int size = arrayListN0.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayListN0.get(i7);
            i7++;
            byte[] bArr3 = (byte[]) obj;
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i6, length);
            i6 += length;
        }
        try {
            nnk nnkVar = onk.t;
            return iE0 == 0 ? onk.t : new nnk(bArr2);
        } catch (vok e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    @Override // defpackage.gj2
    public final byte[] X() throws vok {
        int iE0 = e0();
        int i = this.f;
        int i2 = this.h;
        if (iE0 <= i - i2 && iE0 > 0) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(this.e, i2, i2 + iE0);
            this.h += iE0;
            return bArrCopyOfRange;
        }
        if (iE0 >= 0) {
            return l0(iE0);
        }
        vbd.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        return null;
    }

    @Override // defpackage.gj2
    public final int Y() {
        return e0();
    }

    @Override // defpackage.gj2
    public final int Z() {
        return e0();
    }

    @Override // defpackage.gj2
    public final int a0() {
        return q0();
    }

    @Override // defpackage.gj2
    public final long b0() {
        return h0();
    }

    @Override // defpackage.gj2
    public final int c0() {
        int iE0 = e0();
        return (iE0 >>> 1) ^ (-(iE0 & 1));
    }

    @Override // defpackage.gj2
    public final long d0() {
        long jF0 = f0();
        return (jF0 >>> 1) ^ (-(jF0 & 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        if (r3[r2] >= 0) goto L32;
     */
    @Override // defpackage.gj2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int e0() {
        /*
            r6 = this;
            int r0 = r6.h
            int r1 = r6.f
            if (r1 == r0) goto L6b
            int r2 = r0 + 1
            byte[] r3 = r6.e
            r4 = r3[r0]
            if (r4 < 0) goto L11
            r6.h = r2
            return r4
        L11:
            int r1 = r1 - r2
            r5 = 9
            if (r1 < r5) goto L6b
            int r1 = r0 + 2
            r2 = r3[r2]
            int r2 = r2 << 7
            r4 = r4 ^ r2
            if (r4 >= 0) goto L22
            r4 = r4 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L68
        L22:
            int r2 = r0 + 3
            r1 = r3[r1]
            int r1 = r1 << 14
            r4 = r4 ^ r1
            if (r4 < 0) goto L2f
            r4 = r4 ^ 16256(0x3f80, float:2.278E-41)
        L2d:
            r1 = r2
            goto L68
        L2f:
            int r1 = r0 + 4
            r2 = r3[r2]
            int r2 = r2 << 21
            r4 = r4 ^ r2
            if (r4 >= 0) goto L3d
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r4 = r4 ^ r0
            goto L68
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
            if (r2 >= 0) goto L68
            int r2 = r0 + 7
            r1 = r3[r1]
            if (r1 >= 0) goto L2d
            int r1 = r0 + 8
            r2 = r3[r2]
            if (r2 >= 0) goto L68
            int r2 = r0 + 9
            r1 = r3[r1]
            if (r1 >= 0) goto L2d
            int r1 = r0 + 10
            r0 = r3[r2]
            if (r0 < 0) goto L6b
        L68:
            r6.h = r1
            return r4
        L6b:
            long r0 = r6.p0()
            int r6 = (int) r0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qnk.e0():int");
    }

    @Override // defpackage.gj2
    public final long f0() {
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
                                    j3 = -34093383808L;
                                } else {
                                    i7 = i2 + 7;
                                    j5 = j6 ^ (((long) bArr[i5]) << 42);
                                    if (j5 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i5 = i2 + 8;
                                        j6 = j5 ^ (((long) bArr[i7]) << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i7 = i2 + 9;
                                            j5 = j6 ^ (((long) bArr[i5]) << 56);
                                            if (j5 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                byte b2 = bArr[i7];
                                                long j7 = j5 ^ (((long) b2) << 63);
                                                if (j7 >= 0) {
                                                    int i10 = i2 + 10;
                                                    if (b2 >= 0) {
                                                        j = j7 ^ (-9151873028817141888L);
                                                        i5 = i10;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                j = j3 ^ j6;
                            }
                            j4 = j2 ^ j5;
                        }
                        this.h = i5;
                        return j;
                    }
                    j4 = i8 ^ 16256;
                    i5 = i7;
                    j = j4;
                    this.h = i5;
                    return j;
                }
                i = i6 ^ (-128);
                j = i;
                this.h = i5;
                return j;
            }
        }
        return p0();
    }

    @Override // defpackage.gj2
    public final int g0(int i) throws vok {
        if (i < 0) {
            vbd.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i2 = this.j + this.h;
        if (i > Integer.MAX_VALUE - i2) {
            vbd.v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return 0;
        }
        int i3 = this.k;
        if (o0(i2, i, i3)) {
            vbd.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.k = i2 + i;
        i0();
        return i3;
    }

    public final long h0() throws vok {
        int i = this.h;
        if (this.f - i < 8) {
            j0(8);
            i = this.h;
        }
        this.h = i + 8;
        byte[] bArr = this.e;
        return (bArr[i] & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48) | ((((long) bArr[i + 7]) & 255) << 56);
    }

    public final void i0() {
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

    public final void j0(int i) throws vok {
        if (k0(i)) {
            return;
        }
        if (o0(this.j + this.h, i, Integer.MAX_VALUE)) {
            vbd.v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        } else {
            vbd.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final boolean k0(int i) throws IOException {
        InputStream inputStream = this.d;
        int i2 = this.h;
        int i3 = i2 + i;
        int i4 = this.f;
        if (i3 <= i4) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 66);
            sb.append("refillBuffer() called when ");
            sb.append(i);
            sb.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb.toString());
        }
        int i5 = this.j + i2;
        if (!o0(i5, i, Integer.MAX_VALUE) && !o0(i5, i, this.k)) {
            byte[] bArr = this.e;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.j += i2;
                this.f -= i2;
                this.h = 0;
            }
            while (true) {
                int i6 = this.f;
                if (i6 >= i) {
                    return true;
                }
                int i7 = (Integer.MAX_VALUE - this.j) - i6;
                if (i7 > 0) {
                    try {
                        int i8 = inputStream.read(bArr, this.f, Math.min(4096 - i6, i7));
                        if (i8 == 0 || i8 < -1 || i8 > 4096) {
                            String strValueOf = String.valueOf(inputStream.getClass());
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i8).length() + strValueOf.length() + 39 + 41);
                            sb2.append(strValueOf);
                            sb2.append("#read(byte[]) returned invalid result: ");
                            sb2.append(i8);
                            sb2.append("\nThe InputStream implementation is buggy.");
                            throw new IllegalStateException(sb2.toString());
                        }
                        if (i8 > 0) {
                            this.f += i8;
                            i0();
                        }
                    } catch (vok e) {
                        e.q = true;
                        throw e;
                    }
                }
            }
        }
        return false;
    }

    public final byte[] l0(int i) throws IOException {
        byte[] bArrM0 = m0(i);
        if (bArrM0 != null) {
            return bArrM0;
        }
        int i2 = this.h;
        int i3 = this.f;
        int i4 = i3 - i2;
        this.j += i3;
        this.h = 0;
        this.f = 0;
        ArrayList arrayListN0 = n0(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, i2, bArr, 0, i4);
        int size = arrayListN0.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayListN0.get(i5);
            i5++;
            byte[] bArr2 = (byte[]) obj;
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        return bArr;
    }

    public final byte[] m0(int i) throws IOException {
        if (i == 0) {
            return qok.a;
        }
        if (i < 0) {
            vbd.v("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        int i2 = this.j;
        int i3 = this.h;
        int i4 = i2 + i3;
        if (o0(i4, i, Integer.MAX_VALUE)) {
            vbd.v("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return null;
        }
        int i5 = this.k;
        if (o0(i4, i, i5)) {
            if (i5 >= i4) {
                F(i5 - i4);
            }
            vbd.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
        int i6 = this.f - i3;
        int i7 = i - i6;
        InputStream inputStream = this.d;
        if (i7 >= 4096) {
            try {
                if (i7 > inputStream.available()) {
                    return null;
                }
            } catch (vok e) {
                e.q = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, this.h, bArr, 0, i6);
        this.j += this.f;
        this.h = 0;
        this.f = 0;
        while (i6 < i) {
            try {
                int i8 = inputStream.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    vbd.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return null;
                }
                this.j += i8;
                i6 += i8;
            } catch (vok e2) {
                e2.q = true;
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList n0(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                try {
                    int i3 = this.d.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        vbd.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        return null;
                    }
                    this.j += i3;
                    i2 += i3;
                } catch (vok e) {
                    e.q = true;
                    throw e;
                }
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final long p0() throws vok {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.h == this.f) {
                j0(1);
            }
            int i2 = this.h;
            this.h = i2 + 1;
            byte b = this.e[i2];
            j |= ((long) (b & 127)) << i;
            if ((b & 128) == 0) {
                return j;
            }
        }
        vbd.v("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    public final int q0() throws vok {
        int i = this.h;
        if (this.f - i < 4) {
            j0(4);
            i = this.h;
        }
        this.h = i + 4;
        byte[] bArr = this.e;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    @Override // defpackage.gj2
    public final void z(int i) {
        this.k = i;
        i0();
    }
}
