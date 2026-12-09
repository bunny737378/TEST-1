package defpackage;

import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class dp1 implements wp1, vp1, Cloneable, ByteChannel {
    public q5e q;
    public long t;

    public final long B() throws EOFException {
        int i;
        if (this.t == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            q5e q5eVar = this.q;
            q5eVar.getClass();
            byte[] bArr = q5eVar.a;
            int i3 = q5eVar.b;
            int i4 = q5eVar.c;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i2 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(ayc.f0(b)));
                        }
                        z = true;
                        break;
                    }
                    i = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    dp1 dp1Var = new dp1();
                    dp1Var.l0(j);
                    dp1Var.j0(b);
                    throw new NumberFormatException("Number too large: ".concat(dp1Var.N()));
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 == i4) {
                this.q = q5eVar.a();
                t5e.a(q5eVar);
            } else {
                q5eVar.b = i3;
            }
            if (z) {
                break;
            }
        } while (this.q != null);
        this.t -= (long) i2;
        return j;
    }

    @Override // defpackage.wp1
    public final long D(vp1 vp1Var) {
        long j = this.t;
        if (j > 0) {
            vp1Var.V(this, j);
        }
        return j;
    }

    public final int E() throws EOFException {
        if (this.t < 4) {
            throw new EOFException();
        }
        q5e q5eVar = this.q;
        q5eVar.getClass();
        int i = q5eVar.b;
        int i2 = q5eVar.c;
        if (i2 - i < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = q5eVar.a;
        int i3 = i + 3;
        int i4 = ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = i4 | (bArr[i3] & 255);
        this.t -= 4;
        if (i5 != i2) {
            q5eVar.b = i5;
            return i6;
        }
        this.q = q5eVar.a();
        t5e.a(q5eVar);
        return i6;
    }

    @Override // defpackage.l1g
    public final long F(dp1 dp1Var, long j) {
        dp1Var.getClass();
        if (j < 0) {
            ds.g(tb2.m("byteCount < 0: ", j));
            return 0L;
        }
        long j2 = this.t;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        dp1Var.V(this, j);
        return j;
    }

    public final short G() throws EOFException {
        if (this.t < 2) {
            throw new EOFException();
        }
        q5e q5eVar = this.q;
        q5eVar.getClass();
        int i = q5eVar.b;
        int i2 = q5eVar.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = q5eVar.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = i4 | (bArr[i3] & 255);
        this.t -= 2;
        if (i5 == i2) {
            this.q = q5eVar.a();
            t5e.a(q5eVar);
        } else {
            q5eVar.b = i5;
        }
        return (short) i6;
    }

    @Override // defpackage.vp1
    public final /* bridge */ /* synthetic */ vp1 H(int i, byte[] bArr) {
        write(bArr, 0, i);
        return this;
    }

    @Override // defpackage.vp1
    public final /* bridge */ /* synthetic */ vp1 I(String str) {
        p0(str);
        return this;
    }

    public final short K() throws EOFException {
        short sG = G();
        return (short) (((65280 & sG) >>> 8) | ((sG & 255) << 8));
    }

    public final String M(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            ds.g(tb2.m("byteCount: ", j));
            return null;
        }
        if (this.t < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        q5e q5eVar = this.q;
        q5eVar.getClass();
        int i = q5eVar.b;
        if (((long) i) + j > q5eVar.c) {
            return new String(w(j), charset);
        }
        int i2 = (int) j;
        String str = new String(q5eVar.a, i, i2, charset);
        int i3 = q5eVar.b + i2;
        q5eVar.b = i3;
        this.t -= j;
        if (i3 == q5eVar.c) {
            this.q = q5eVar.a();
            t5e.a(q5eVar);
        }
        return str;
    }

    public final String N() {
        return M(this.t, g52.a);
    }

    public final int O() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.t == 0) {
            throw new EOFException();
        }
        byte bM = m(0L);
        if ((bM & 128) == 0) {
            i = bM & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bM & 224) == 192) {
            i = bM & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bM & 240) == 224) {
            i = bM & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bM & 248) != 240) {
                R(1L);
                return 65533;
            }
            i = bM & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (this.t < j) {
            StringBuilder sbT = lra.t(i2, "size < ", ": ");
            sbT.append(this.t);
            sbT.append(" (to read code point prefixed 0x");
            sbT.append(ayc.f0(bM));
            sbT.append(')');
            throw new EOFException(sbT.toString());
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bM2 = m(j2);
            if ((bM2 & 192) != 128) {
                R(j2);
                return 65533;
            }
            i = (i << 6) | (bM2 & 63);
        }
        R(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 > i || i >= 57344) && i >= i3) {
            return i;
        }
        return 65533;
    }

    public final void R(long j) {
        while (j > 0) {
            q5e q5eVar = this.q;
            if (q5eVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, q5eVar.c - q5eVar.b);
            long j2 = iMin;
            this.t -= j2;
            j -= j2;
            int i = q5eVar.b + iMin;
            q5eVar.b = i;
            if (i == q5eVar.c) {
                this.q = q5eVar.a();
                t5e.a(q5eVar);
            }
        }
    }

    public final xt1 T(int i) {
        if (i == 0) {
            return xt1.v;
        }
        ayc.n(this.t, 0L, i);
        q5e q5eVar = this.q;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            q5eVar.getClass();
            int i5 = q5eVar.c;
            int i6 = q5eVar.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            q5eVar = q5eVar.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 << 1];
        q5e q5eVar2 = this.q;
        int i7 = 0;
        while (i2 < i) {
            q5eVar2.getClass();
            bArr[i7] = q5eVar2.a;
            i2 += q5eVar2.c - q5eVar2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = q5eVar2.b;
            q5eVar2.d = true;
            i7++;
            q5eVar2 = q5eVar2.f;
        }
        return new d6e(bArr, iArr);
    }

    @Override // defpackage.ssf
    public final void V(dp1 dp1Var, long j) {
        q5e q5eVarB;
        dp1Var.getClass();
        if (dp1Var == this) {
            ds.i("source == this");
            return;
        }
        ayc.n(dp1Var.t, 0L, j);
        while (j > 0) {
            q5e q5eVar = dp1Var.q;
            q5eVar.getClass();
            int i = q5eVar.c;
            q5e q5eVar2 = dp1Var.q;
            q5eVar2.getClass();
            long j2 = i - q5eVar2.b;
            int i2 = 0;
            if (j < j2) {
                q5e q5eVar3 = this.q;
                q5e q5eVar4 = q5eVar3 != null ? q5eVar3.g : null;
                if (q5eVar4 != null && q5eVar4.e) {
                    if ((((long) q5eVar4.c) + j) - ((long) (q5eVar4.d ? 0 : q5eVar4.b)) <= 8192) {
                        q5e q5eVar5 = dp1Var.q;
                        q5eVar5.getClass();
                        q5eVar5.d(q5eVar4, (int) j);
                        dp1Var.t -= j;
                        this.t += j;
                        return;
                    }
                }
                q5e q5eVar6 = dp1Var.q;
                q5eVar6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > q5eVar6.c - q5eVar6.b) {
                    ds.i("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    q5eVarB = q5eVar6.c();
                } else {
                    q5eVarB = t5e.b();
                    byte[] bArr = q5eVar6.a;
                    byte[] bArr2 = q5eVarB.a;
                    int i4 = q5eVar6.b;
                    ze0.x0(0, i4, i4 + i3, bArr, bArr2);
                }
                q5eVarB.c = q5eVarB.b + i3;
                q5eVar6.b += i3;
                q5e q5eVar7 = q5eVar6.g;
                q5eVar7.getClass();
                q5eVar7.b(q5eVarB);
                dp1Var.q = q5eVarB;
            }
            q5e q5eVar8 = dp1Var.q;
            q5eVar8.getClass();
            long j3 = q5eVar8.c - q5eVar8.b;
            dp1Var.q = q5eVar8.a();
            q5e q5eVar9 = this.q;
            if (q5eVar9 == null) {
                this.q = q5eVar8;
                q5eVar8.g = q5eVar8;
                q5eVar8.f = q5eVar8;
            } else {
                q5e q5eVar10 = q5eVar9.g;
                q5eVar10.getClass();
                q5eVar10.b(q5eVar8);
                q5e q5eVar11 = q5eVar8.g;
                if (q5eVar11 == q5eVar8) {
                    ds.r("cannot compact");
                    return;
                }
                q5eVar11.getClass();
                if (q5eVar11.e) {
                    int i5 = q5eVar8.c - q5eVar8.b;
                    q5e q5eVar12 = q5eVar8.g;
                    q5eVar12.getClass();
                    int i6 = 8192 - q5eVar12.c;
                    q5e q5eVar13 = q5eVar8.g;
                    q5eVar13.getClass();
                    if (!q5eVar13.d) {
                        q5e q5eVar14 = q5eVar8.g;
                        q5eVar14.getClass();
                        i2 = q5eVar14.b;
                    }
                    if (i5 <= i6 + i2) {
                        q5e q5eVar15 = q5eVar8.g;
                        q5eVar15.getClass();
                        q5eVar8.d(q5eVar15, i5);
                        q5eVar8.a();
                        t5e.a(q5eVar8);
                    }
                }
            }
            dp1Var.t -= j3;
            this.t += j3;
            j -= j3;
        }
    }

    public final q5e W(int i) {
        if (i < 1 || i > 8192) {
            ds.i("unexpected capacity");
            return null;
        }
        q5e q5eVar = this.q;
        if (q5eVar == null) {
            q5e q5eVarB = t5e.b();
            this.q = q5eVarB;
            q5eVarB.g = q5eVarB;
            q5eVarB.f = q5eVarB;
            return q5eVarB;
        }
        q5e q5eVar2 = q5eVar.g;
        q5eVar2.getClass();
        if (q5eVar2.c + i <= 8192 && q5eVar2.e) {
            return q5eVar2;
        }
        q5e q5eVarB2 = t5e.b();
        q5eVar2.b(q5eVarB2);
        return q5eVarB2;
    }

    @Override // defpackage.vp1
    public final /* bridge */ /* synthetic */ vp1 X(xt1 xt1Var) {
        h0(xt1Var);
        return this;
    }

    @Override // defpackage.vp1
    public final /* bridge */ /* synthetic */ vp1 b0(long j) {
        k0(j);
        return this;
    }

    public final void c() {
        R(this.t);
    }

    public final Object clone() {
        return i();
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return kbh.d;
    }

    @Override // defpackage.vp1
    public final OutputStream d0() {
        return new cp1(this, (byte) 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp1)) {
            return false;
        }
        long j = this.t;
        dp1 dp1Var = (dp1) obj;
        if (j != dp1Var.t) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        q5e q5eVar = this.q;
        q5eVar.getClass();
        q5e q5eVar2 = dp1Var.q;
        q5eVar2.getClass();
        int i = q5eVar.b;
        int i2 = q5eVar2.b;
        long j2 = 0;
        while (j2 < this.t) {
            long jMin = Math.min(q5eVar.c - i, q5eVar2.c - i2);
            long j3 = 0;
            while (j3 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (q5eVar.a[i] != q5eVar2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == q5eVar.c) {
                q5eVar = q5eVar.f;
                q5eVar.getClass();
                i = q5eVar.b;
            }
            if (i2 == q5eVar2.c) {
                q5eVar2 = q5eVar2.f;
                q5eVar2.getClass();
                i2 = q5eVar2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    public final long g() {
        long j = this.t;
        if (j == 0) {
            return 0L;
        }
        q5e q5eVar = this.q;
        q5eVar.getClass();
        q5e q5eVar2 = q5eVar.g;
        q5eVar2.getClass();
        int i = q5eVar2.c;
        return (i >= 8192 || !q5eVar2.e) ? j : j - ((long) (i - q5eVar2.b));
    }

    @Override // defpackage.wp1
    public final InputStream g0() {
        return new bp1(this, (byte) 0);
    }

    public final void h0(xt1 xt1Var) {
        xt1Var.getClass();
        xt1Var.t(this, xt1Var.d());
    }

    public final int hashCode() {
        q5e q5eVar = this.q;
        if (q5eVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = q5eVar.c;
            for (int i3 = q5eVar.b; i3 < i2; i3++) {
                i = (i * 31) + q5eVar.a[i3];
            }
            q5eVar = q5eVar.f;
            q5eVar.getClass();
        } while (q5eVar != this.q);
        return i;
    }

    public final dp1 i() {
        dp1 dp1Var = new dp1();
        if (this.t == 0) {
            return dp1Var;
        }
        q5e q5eVar = this.q;
        q5eVar.getClass();
        q5e q5eVarC = q5eVar.c();
        dp1Var.q = q5eVarC;
        q5eVarC.g = q5eVarC;
        q5eVarC.f = q5eVarC;
        q5e q5eVar2 = q5eVar;
        while (true) {
            q5eVar2 = q5eVar2.f;
            if (q5eVar2 == q5eVar) {
                dp1Var.t = this.t;
                return dp1Var;
            }
            q5e q5eVar3 = q5eVarC.g;
            q5eVar3.getClass();
            q5eVar2.getClass();
            q5eVar3.b(q5eVar2.c());
        }
    }

    public final void i0(l1g l1gVar) {
        l1gVar.getClass();
        while (l1gVar.F(this, 8192L) != -1) {
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final void j0(int i) {
        q5e q5eVarW = W(1);
        byte[] bArr = q5eVarW.a;
        int i2 = q5eVarW.c;
        q5eVarW.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.t++;
    }

    public final void k0(long j) {
        boolean z;
        if (j == 0) {
            j0(48);
            return;
        }
        if (j < 0) {
            j = -j;
            if (j < 0) {
                p0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j)) * 10) >>> 5;
        int i = iNumberOfLeadingZeros + (j > b.b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i++;
        }
        q5e q5eVarW = W(i);
        byte[] bArr = q5eVarW.a;
        int i2 = q5eVarW.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = b.a[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        q5eVarW.c += i;
        this.t += (long) i;
    }

    public final void l(dp1 dp1Var, long j, long j2) {
        dp1Var.getClass();
        long j3 = j;
        ayc.n(this.t, j3, j2);
        if (j2 != 0) {
            dp1Var.t += j2;
            q5e q5eVar = this.q;
            while (true) {
                q5eVar.getClass();
                long j4 = q5eVar.c - q5eVar.b;
                if (j3 < j4) {
                    break;
                }
                j3 -= j4;
                q5eVar = q5eVar.f;
            }
            long j5 = j2;
            while (j5 > 0) {
                q5eVar.getClass();
                q5e q5eVarC = q5eVar.c();
                int i = q5eVarC.b + ((int) j3);
                q5eVarC.b = i;
                q5eVarC.c = Math.min(i + ((int) j5), q5eVarC.c);
                q5e q5eVar2 = dp1Var.q;
                if (q5eVar2 == null) {
                    q5eVarC.g = q5eVarC;
                    q5eVarC.f = q5eVarC;
                    dp1Var.q = q5eVarC;
                } else {
                    q5e q5eVar3 = q5eVar2.g;
                    q5eVar3.getClass();
                    q5eVar3.b(q5eVarC);
                }
                j5 -= (long) (q5eVarC.c - q5eVarC.b);
                q5eVar = q5eVar.f;
                j3 = 0;
            }
        }
    }

    public final void l0(long j) {
        if (j == 0) {
            j0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        q5e q5eVarW = W(i);
        byte[] bArr = q5eVarW.a;
        int i2 = q5eVarW.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = b.a[(int) (15 & j)];
            j >>>= 4;
        }
        q5eVarW.c += i;
        this.t += (long) i;
    }

    public final byte m(long j) {
        ayc.n(this.t, j, 1L);
        q5e q5eVar = this.q;
        q5eVar.getClass();
        long j2 = this.t;
        if (j2 - j < j) {
            while (j2 > j) {
                q5eVar = q5eVar.g;
                q5eVar.getClass();
                j2 -= (long) (q5eVar.c - q5eVar.b);
            }
            return q5eVar.a[(int) ((((long) q5eVar.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = q5eVar.c;
            int i2 = q5eVar.b;
            long j4 = ((long) (i - i2)) + j3;
            if (j4 > j) {
                return q5eVar.a[(int) ((((long) i2) + j) - j3)];
            }
            q5eVar = q5eVar.f;
            q5eVar.getClass();
            j3 = j4;
        }
    }

    public final void m0(int i) {
        q5e q5eVarW = W(4);
        byte[] bArr = q5eVarW.a;
        int i2 = q5eVarW.c;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        q5eVarW.c = i2 + 4;
        this.t += 4;
    }

    @Override // defpackage.wp1
    public final boolean n(long j, xt1 xt1Var) {
        xt1Var.getClass();
        return v(j, xt1Var, xt1Var.d());
    }

    public final void n0(int i) {
        q5e q5eVarW = W(2);
        byte[] bArr = q5eVarW.a;
        int i2 = q5eVarW.c;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        q5eVarW.c = i2 + 2;
        this.t += 2;
    }

    public final void o0(int i, int i2, String str) {
        char cCharAt;
        str.getClass();
        if (i < 0) {
            ds.g(bjb.C(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            ds.g(bjb.i(i2, i, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i2 > str.length()) {
            StringBuilder sbT = lra.t(i2, "endIndex > string.length: ", " > ");
            sbT.append(str.length());
            throw new IllegalArgumentException(sbT.toString().toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                q5e q5eVarW = W(1);
                byte[] bArr = q5eVarW.a;
                int i3 = q5eVarW.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = q5eVarW.c;
                int i6 = (i3 + i) - i5;
                q5eVarW.c = i5 + i6;
                this.t += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    q5e q5eVarW2 = W(2);
                    byte[] bArr2 = q5eVarW2.a;
                    int i7 = q5eVarW2.c;
                    bArr2[i7] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    q5eVarW2.c = i7 + 2;
                    this.t += 2;
                } else if (55296 <= cCharAt2 && cCharAt2 < 56320) {
                    int i8 = i + 1;
                    char cCharAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                    if (56320 > cCharAt3 || cCharAt3 >= 57344) {
                        j0(63);
                        i = i8;
                    } else {
                        int i9 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        q5e q5eVarW3 = W(4);
                        byte[] bArr3 = q5eVarW3.a;
                        int i10 = q5eVarW3.c;
                        bArr3[i10] = (byte) ((i9 >> 18) | 240);
                        bArr3[i10 + 1] = (byte) (((i9 >> 12) & 63) | 128);
                        bArr3[i10 + 2] = (byte) (((i9 >> 6) & 63) | 128);
                        bArr3[i10 + 3] = (byte) ((i9 & 63) | 128);
                        q5eVarW3.c = i10 + 4;
                        this.t += 4;
                        i += 2;
                    }
                } else if (56320 > cCharAt2 || cCharAt2 >= 57344) {
                    q5e q5eVarW4 = W(3);
                    byte[] bArr4 = q5eVarW4.a;
                    int i11 = q5eVarW4.c;
                    bArr4[i11] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr4[i11 + 1] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                    bArr4[i11 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    q5eVarW4.c = i11 + 3;
                    this.t += 3;
                } else {
                    j0(63);
                }
                i++;
            }
        }
    }

    public final long p(byte b, long j, long j2) {
        q5e q5eVar;
        long j3 = j;
        long j4 = j2;
        long j5 = 0;
        if (0 > j3 || j3 > j4) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.t);
            bjb.B(sb, " fromIndex=", j3, " toIndex=");
            sb.append(j4);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j6 = this.t;
        if (j4 > j6) {
            j4 = j6;
        }
        long j7 = -1;
        if (j3 == j4 || (q5eVar = this.q) == null) {
            return -1L;
        }
        if (j6 - j3 < j3) {
            while (j6 > j3) {
                q5eVar = q5eVar.g;
                q5eVar.getClass();
                j6 -= (long) (q5eVar.c - q5eVar.b);
            }
            while (j6 < j4) {
                byte[] bArr = q5eVar.a;
                long j8 = j7;
                int iMin = (int) Math.min(q5eVar.c, (((long) q5eVar.b) + j4) - j6);
                for (int i = (int) ((((long) q5eVar.b) + j3) - j6); i < iMin; i++) {
                    if (bArr[i] == b) {
                        return ((long) (i - q5eVar.b)) + j6;
                    }
                }
                j6 += (long) (q5eVar.c - q5eVar.b);
                q5eVar = q5eVar.f;
                q5eVar.getClass();
                j7 = j8;
                j3 = j6;
            }
            return j7;
        }
        while (true) {
            long j9 = ((long) (q5eVar.c - q5eVar.b)) + j5;
            if (j9 > j3) {
                break;
            }
            q5eVar = q5eVar.f;
            q5eVar.getClass();
            j5 = j9;
        }
        while (j5 < j4) {
            byte[] bArr2 = q5eVar.a;
            int iMin2 = (int) Math.min(q5eVar.c, (((long) q5eVar.b) + j4) - j5);
            for (int i2 = (int) ((((long) q5eVar.b) + j3) - j5); i2 < iMin2; i2++) {
                if (bArr2[i2] == b) {
                    return ((long) (i2 - q5eVar.b)) + j5;
                }
            }
            j5 += (long) (q5eVar.c - q5eVar.b);
            q5eVar = q5eVar.f;
            q5eVar.getClass();
            j3 = j5;
        }
        return -1L;
    }

    public final void p0(String str) {
        str.getClass();
        o0(0, str.length(), str);
    }

    public final void q0(int i) {
        if (i < 128) {
            j0(i);
            return;
        }
        if (i < 2048) {
            q5e q5eVarW = W(2);
            byte[] bArr = q5eVarW.a;
            int i2 = q5eVarW.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            q5eVarW.c = i2 + 2;
            this.t += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            j0(63);
            return;
        }
        if (i < 65536) {
            q5e q5eVarW2 = W(3);
            byte[] bArr2 = q5eVarW2.a;
            int i3 = q5eVarW2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            q5eVarW2.c = i3 + 3;
            this.t += 3;
            return;
        }
        if (i > 1114111) {
            ds.i("Unexpected code point: 0x".concat(ayc.g0(i)));
            return;
        }
        q5e q5eVarW3 = W(4);
        byte[] bArr3 = q5eVarW3.a;
        int i4 = q5eVarW3.c;
        bArr3[i4] = (byte) ((i >> 18) | 240);
        bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
        bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
        bArr3[i4 + 3] = (byte) ((i & 63) | 128);
        q5eVarW3.c = i4 + 4;
        this.t += 4;
    }

    public final long r(xt1 xt1Var) {
        int i;
        int i2;
        xt1Var.getClass();
        byte[] bArr = xt1Var.q;
        q5e q5eVar = this.q;
        if (q5eVar == null) {
            return -1L;
        }
        long j = this.t;
        long j2 = 0;
        if (j < 0) {
            while (j > 0) {
                q5eVar = q5eVar.g;
                q5eVar.getClass();
                j -= (long) (q5eVar.c - q5eVar.b);
            }
            if (bArr.length == 2) {
                byte b = bArr[0];
                byte b2 = bArr[1];
                while (j < this.t) {
                    byte[] bArr2 = q5eVar.a;
                    i = (int) ((((long) q5eVar.b) + j2) - j);
                    int i3 = q5eVar.c;
                    while (true) {
                        if (i >= i3) {
                            j2 = ((long) (q5eVar.c - q5eVar.b)) + j;
                            q5eVar = q5eVar.f;
                            q5eVar.getClass();
                            j = j2;
                        } else {
                            byte b3 = bArr2[i];
                            if (b3 == b || b3 == b2) {
                                i2 = q5eVar.b;
                            } else {
                                i++;
                            }
                        }
                    }
                }
                return -1L;
            }
            while (j < this.t) {
                byte[] bArr3 = q5eVar.a;
                i = (int) ((((long) q5eVar.b) + j2) - j);
                int i4 = q5eVar.c;
                while (true) {
                    if (i < i4) {
                        byte b4 = bArr3[i];
                        int length = bArr.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                i++;
                            } else if (b4 != bArr[i5]) {
                                i5++;
                            } else {
                                i2 = q5eVar.b;
                            }
                        }
                    } else {
                        j2 = ((long) (q5eVar.c - q5eVar.b)) + j;
                        q5eVar = q5eVar.f;
                        q5eVar.getClass();
                        j = j2;
                    }
                }
            }
            return -1L;
        }
        j = 0;
        while (true) {
            long j3 = ((long) (q5eVar.c - q5eVar.b)) + j;
            if (j3 > 0) {
                break;
            }
            q5eVar = q5eVar.f;
            q5eVar.getClass();
            j = j3;
        }
        if (bArr.length == 2) {
            byte b5 = bArr[0];
            byte b6 = bArr[1];
            while (j < this.t) {
                byte[] bArr4 = q5eVar.a;
                i = (int) ((((long) q5eVar.b) + j2) - j);
                int i6 = q5eVar.c;
                while (true) {
                    if (i >= i6) {
                        j2 = ((long) (q5eVar.c - q5eVar.b)) + j;
                        q5eVar = q5eVar.f;
                        q5eVar.getClass();
                        j = j2;
                    } else {
                        byte b7 = bArr4[i];
                        if (b7 == b5 || b7 == b6) {
                            i2 = q5eVar.b;
                        } else {
                            i++;
                        }
                    }
                }
            }
            return -1L;
        }
        while (j < this.t) {
            byte[] bArr5 = q5eVar.a;
            i = (int) ((((long) q5eVar.b) + j2) - j);
            int i7 = q5eVar.c;
            while (true) {
                if (i < i7) {
                    byte b8 = bArr5[i];
                    int length2 = bArr.length;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length2) {
                            i++;
                        } else if (b8 == bArr[i8]) {
                            i2 = q5eVar.b;
                        } else {
                            i8++;
                        }
                    }
                } else {
                    j2 = ((long) (q5eVar.c - q5eVar.b)) + j;
                    q5eVar = q5eVar.f;
                    q5eVar.getClass();
                    j = j2;
                }
            }
        }
        return -1L;
        return ((long) (i - i2)) + j;
    }

    public final int read(byte[] bArr, int i, int i2) {
        bArr.getClass();
        ayc.n(bArr.length, i, i2);
        q5e q5eVar = this.q;
        if (q5eVar == null) {
            return -1;
        }
        int iMin = Math.min(i2, q5eVar.c - q5eVar.b);
        byte[] bArr2 = q5eVar.a;
        int i3 = q5eVar.b;
        ze0.x0(i, i3, i3 + iMin, bArr2, bArr);
        int i4 = q5eVar.b + iMin;
        q5eVar.b = i4;
        this.t -= (long) iMin;
        if (i4 == q5eVar.c) {
            this.q = q5eVar.a();
            t5e.a(q5eVar);
        }
        return iMin;
    }

    public final byte readByte() {
        if (this.t == 0) {
            throw new EOFException();
        }
        q5e q5eVar = this.q;
        q5eVar.getClass();
        int i = q5eVar.b;
        int i2 = q5eVar.c;
        int i3 = i + 1;
        byte b = q5eVar.a[i];
        this.t--;
        if (i3 != i2) {
            q5eVar.b = i3;
            return b;
        }
        this.q = q5eVar.a();
        t5e.a(q5eVar);
        return b;
    }

    @Override // defpackage.wp1
    public final boolean request(long j) {
        return this.t >= j;
    }

    public final boolean t() {
        return this.t == 0;
    }

    public final String toString() {
        long j = this.t;
        if (j <= 2147483647L) {
            return T((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.t).toString());
    }

    public final boolean v(long j, xt1 xt1Var, int i) {
        xt1Var.getClass();
        if (i < 0 || j < 0 || ((long) i) + j > this.t || i > xt1Var.d()) {
            return false;
        }
        return i == 0 || b.a(this, xt1Var, j, j + 1, i) != -1;
    }

    public final byte[] w(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            ds.g(tb2.m("byteCount: ", j));
            return null;
        }
        if (this.t < j) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j];
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
        return bArr;
    }

    public final void write(byte[] bArr, int i, int i2) {
        bArr.getClass();
        long j = i2;
        ayc.n(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            q5e q5eVarW = W(1);
            int iMin = Math.min(i3 - i, 8192 - q5eVarW.c);
            int i4 = i + iMin;
            ze0.x0(q5eVarW.c, i, i4, bArr, q5eVarW.a);
            q5eVarW.c += iMin;
            i = i4;
        }
        this.t += j;
    }

    @Override // defpackage.vp1
    public final /* bridge */ /* synthetic */ vp1 writeByte(int i) {
        j0(i);
        return this;
    }

    public final xt1 y(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            ds.g(tb2.m("byteCount: ", j));
            return null;
        }
        if (this.t < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new xt1(w(j));
        }
        xt1 xt1VarT = T((int) j);
        R(j);
        return xt1VarT;
    }

    public final long z() {
        long j;
        byte b;
        long j2 = 0;
        if (this.t == 0) {
            throw new EOFException();
        }
        int i = 0;
        boolean z = false;
        long j3 = 0;
        long j4 = -7;
        boolean z2 = false;
        loop0: while (true) {
            q5e q5eVar = this.q;
            q5eVar.getClass();
            byte[] bArr = q5eVar.a;
            int i2 = q5eVar.b;
            int i3 = q5eVar.c;
            while (true) {
                if (i2 >= i3) {
                    j = j2;
                    break;
                }
                b = bArr[i2];
                if (b >= 48 && b <= 57) {
                    int i4 = 48 - b;
                    if (j3 < -922337203685477580L) {
                        break loop0;
                    }
                    j = j2;
                    if (j3 == -922337203685477580L && i4 < j4) {
                        break loop0;
                    }
                    j3 = (j3 * 10) + ((long) i4);
                } else {
                    j = j2;
                    if (b != 45 || i != 0) {
                        z2 = true;
                        break;
                    }
                    j4--;
                    z = true;
                }
                i2++;
                i++;
                j2 = j;
            }
            if (i2 == i3) {
                this.q = q5eVar.a();
                t5e.a(q5eVar);
            } else {
                q5eVar.b = i2;
            }
            if (z2 || this.q == null) {
                long j5 = this.t - ((long) i);
                this.t = j5;
                if (i >= (z ? 2 : 1)) {
                    return z ? j3 : -j3;
                }
                if (j5 == j) {
                    throw new EOFException();
                }
                throw new NumberFormatException((z ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + ayc.f0(m(j)));
            }
            j2 = j;
        }
        dp1 dp1Var = new dp1();
        dp1Var.k0(j3);
        dp1Var.j0(b);
        if (!z) {
            dp1Var.readByte();
        }
        throw new NumberFormatException("Number too large: ".concat(dp1Var.N()));
    }

    @Override // defpackage.wp1
    public final dp1 b() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.ssf
    public final void close() {
    }

    @Override // defpackage.ssf, java.io.Flushable
    public final void flush() {
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            q5e q5eVarW = W(1);
            int iMin = Math.min(i, 8192 - q5eVarW.c);
            byteBuffer.get(q5eVarW.a, q5eVarW.c, iMin);
            i -= iMin;
            q5eVarW.c += iMin;
        }
        this.t += (long) iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        q5e q5eVar = this.q;
        if (q5eVar == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), q5eVar.c - q5eVar.b);
        byteBuffer.put(q5eVar.a, q5eVar.b, iMin);
        int i = q5eVar.b + iMin;
        q5eVar.b = i;
        this.t -= (long) iMin;
        if (i == q5eVar.c) {
            this.q = q5eVar.a();
            t5e.a(q5eVar);
        }
        return iMin;
    }
}
