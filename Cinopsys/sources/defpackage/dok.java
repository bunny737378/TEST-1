package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dok {
    public static final cz2 A;
    public static final cz2 B;
    public static final cz2 C;
    public static final cz2 D;
    public static final qj3 D0;
    public static final cz2 E;
    public static final vjk E0;
    public static final cz2 F;
    public static final w1 F0;
    public static final cz2 G;
    public static w1 G0;
    public static final cz2 H;
    public static final wva H0;
    public static final cz2 I;
    public static final cz2 J;
    public static final pq6 J0;
    public static final cz2 K;
    public static final pq6 K0;
    public static final cz2 L;
    public static final pq6 L0;
    public static final cz2 M;
    public static final pq6 M0;
    public static final cz2 N;
    public static final pq6 N0;
    public static final cz2 O;
    public static final cz2 Q;
    public static final cz2 S;
    public static final cz2 T;
    public static final cz2 U;
    public static final cz2 V;
    public static final cz2 W;
    public static final cz2 Z;
    public static final cz2 a0;
    public static final cz2 b;
    public static final cz2 b0;
    public static final cz2 c0;
    public static final cz2 e;
    public static final cz2 f0;
    public static final cz2 g;
    public static final cz2 h;
    public static final cz2 i;
    public static final cz2 i0;
    public static final cz2 j;
    public static final cz2 m;
    public static final cz2 n;
    public static final cz2 n0;
    public static final cz2 o;
    public static final cz2 o0;
    public static final cz2 p0;
    public static final cz2 q0;
    public static final cz2 r;
    public static final cz2 r0;
    public static final cz2 s0;
    public static final cz2 u;
    public static final cz2 u0;
    public static final cz2 v;
    public static final cz2 v0;
    public static final cz2 x;
    public static final cz2 x0;
    public static final cz2 y;
    public static final cz2 z;
    public static final float[] a = new float[91];
    public static final cz2 c = new cz2(-394103084, false, new j5((byte) 27));
    public static final cz2 d = new cz2(-201171883, false, new j5((byte) 11));
    public static final cz2 f = new cz2(184690519, false, new j5((byte) 13));
    public static final cz2 k = new cz2(-45153726, false, new j5((byte) 18));
    public static final cz2 l = new cz2(147777475, false, new j5((byte) 19));
    public static final cz2 p = new cz2(-2044678043, false, new j5((byte) 23));
    public static final cz2 q = new cz2(1365553446, false, new j5((byte) 24));
    public static final cz2 s = new cz2(-332347609, false, new j5((byte) 26));
    public static final cz2 t = new cz2(108596231, false, new ez2(7));
    public static final cz2 w = new cz2(1438013585, false, new ez2(28));
    public static final cz2 P = new cz2(-1071967574, false, new nz2(11));
    public static final cz2 R = new cz2(-2101392301, false, new nz2(13));
    public static final cz2 X = new cz2(359631053, false, new nz2(18));
    public static final cz2 Y = new cz2(2069884623, false, new nz2(19));
    public static final cz2 d0 = new cz2(235940681, false, new nz2(4));
    public static final cz2 e0 = new cz2(-1726188149, false, new mz2(18));
    public static final cz2 g0 = new cz2(1553312665, false, new nz2(6));
    public static final cz2 h0 = new cz2(-1775692734, false, new nz2(7));
    public static final cz2 j0 = new cz2(622155239, false, new mz2(19));
    public static final cz2 k0 = new cz2(2008241378, false, new nz2(27));
    public static final cz2 l0 = new cz2(583064435, false, new nz2(28));
    public static final cz2 m0 = new cz2(64192213, false, new oz2(2));
    public static final cz2 t0 = new cz2(1163791995, false, new vz2(24));
    public static final cz2 w0 = new cz2(-1645735562, false, new uz2(18));
    public static final yd0 y0 = new yd0(1);
    public static final int[] z0 = {0, 3, 6, 9, 12, 16, 19, 22, 25, 28};
    public static final int[] A0 = {0, 2, 3, 5, 6, 0, 1, 3, 4, 6};
    public static final int[] B0 = {67108863, 33554431};
    public static final int[] C0 = {26, 25};
    public static final jz2 I0 = new jz2(2);

    static {
        byte b2 = 10;
        byte b3 = 0;
        b = new cz2(-587034285, false, new j5(b2));
        byte b4 = 12;
        e = new cz2(-8240682, false, new j5(b4));
        byte b5 = 14;
        g = new cz2(377621720, false, new j5(b5));
        byte b6 = 15;
        h = new cz2(1964359651, false, new j5(b6));
        byte b7 = 16;
        i = new cz2(1079623844, false, new j5(b7));
        byte b8 = 17;
        j = new cz2(-238084927, false, new j5(b8));
        byte b9 = 20;
        m = new cz2(609529378, false, new j5(b9));
        byte b10 = 21;
        n = new cz2(-275206429, false, new j5(b10));
        byte b11 = 22;
        o = new cz2(-1159942236, false, new j5(b11));
        byte b12 = 25;
        r = new cz2(480817639, false, new j5(b12));
        u = new cz2(1404529869, false, new oo2(b2));
        v = new cz2(1000538805, false, new ez2(b7));
        byte b13 = 29;
        x = new cz2(469736116, false, new ez2(b13));
        y = new cz2(-1215037478, false, new fz2(b3));
        byte b14 = 8;
        z = new cz2(1315857939, false, new gz2(b14));
        A = new cz2(-57719575, false, new gz2(b7));
        B = new cz2(-1160967185, false, new fz2(b7));
        C = new cz2(242902001, false, new fz2(b8));
        D = new cz2(-592786458, false, new gz2(b12));
        E = new cz2(676153349, false, new fz2(b12));
        F = new cz2(-129563503, false, new fz2(b13));
        G = new cz2(-870188051, false, new lz2(b5));
        H = new cz2(-793031554, false, new lz2(b8));
        I = new cz2(1468030486, false, new mz2(b14));
        J = new cz2(452785263, false, new mz2(b7));
        K = new cz2(1933764208, false, new mz2(b8));
        byte b15 = 9;
        L = new cz2(-1702082322, false, new nz2(b15));
        M = new cz2(603140874, false, new mz2(b9));
        N = new cz2(-555040767, false, new mz2(b10));
        O = new cz2(-539210310, false, new mz2(b11));
        Q = new cz2(-173221753, false, new nz2(b4));
        S = new cz2(-1695084816, false, new nz2(b5));
        T = new cz2(15168754, false, new nz2(b2));
        U = new cz2(421476239, false, new nz2(b6));
        V = new cz2(2131729809, false, new nz2(b7));
        W = new cz2(-1756930002, false, new nz2(b8));
        Z = new cz2(-1818775188, false, new nz2(b9));
        a0 = new cz2(-108521618, false, new nz2(b10));
        b0 = new cz2(297785867, false, new nz2(b11));
        byte b16 = 3;
        c0 = new cz2(-170366804, false, new nz2(b16));
        byte b17 = 5;
        f0 = new cz2(-1155464258, false, new nz2(b17));
        i0 = new cz2(1828370593, false, new nz2(b14));
        n0 = new cz2(-1691112420, false, new oz2(b16));
        o0 = new cz2(-1009072721, false, new pz2(b17));
        p0 = new cz2(-1956023925, false, new kz2(b17));
        q0 = new cz2(-1679309044, false, new pz2(b5));
        r0 = new cz2(-1108704061, false, new rz2(b5));
        s0 = new cz2(1863131183, false, new uz2(b16));
        u0 = new cz2(-2051243293, false, new vz2(b12));
        v0 = new cz2(-1251331723, false, new uz2(b8));
        x0 = new cz2(-914778717, false, new uz2(b11));
        D0 = new qj3(b15);
        E0 = new vjk(new er4(b8));
        Object obj = null;
        F0 = new w1(obj, obj, obj, b6);
        H0 = new wva(b12);
        byte b18 = 29;
        J0 = new pq6(new adb((byte) 26), new pid(b5), b18);
        K0 = new pq6(new adb((byte) 27), new pid(b6), b18);
        L0 = new pq6(new adb((byte) 28), new pid(b7), b18);
        M0 = new pq6(new adb(b18), new pid(b8), b18);
        N0 = new pq6(new lnd(b3), new pid((byte) 18), b18);
    }

    public static final void a(ued uedVar, int i2, cz2 cz2Var, uu5 uu5Var, int i3) {
        int i4;
        uu5Var.k0(2012414922);
        if ((i3 & 6) == 0) {
            i4 = (uu5Var.g(uedVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= uu5Var.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        byte b2 = 1;
        if (!uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            uu5Var.b0();
        } else {
            if (i2 < 0) {
                ds.i("Level must be at least 0");
                return;
            }
            uu5Var.i0(1195462900);
            t5h t5hVarD = ted.d(uedVar, uu5Var);
            uu5Var.i0(1195463980);
            long jC = t5hVarD.c();
            if (jC == 16) {
                jC = ted.c(uedVar, uu5Var);
            }
            long j2 = jC;
            uu5Var.r(false);
            t5h t5hVarA = t5h.a(t5hVarD, j2, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214);
            uu5Var.r(false);
            t5h t5hVarH0 = qgl.h0(t5hVarA, (eh7) uu5Var.k(x13.j));
            qj3 qj3Var = hfd.c(hfd.b(uedVar, uu5Var)).b;
            qj3Var.getClass();
            ((ifd) uu5Var.k(jfd.a)).b.n(t5hVarH0.e((t5h) qj3Var.p(Integer.valueOf(i2), t5hVarH0)), ul8.N(-969692624, new zi2(cz2Var, uedVar, b2), uu5Var), uu5Var, 48);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a20((Object) uedVar, i2, (Object) cz2Var, i3, (byte) 3);
        }
    }

    public static final sr9 b(sr9 sr9Var, io1 io1Var) {
        return sr9Var.K(new go1(io1Var));
    }

    public static byte[] c(long[] jArr) {
        long j2;
        int[] iArr;
        int i2;
        int[] iArr2;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            j2 = 19;
            iArr = C0;
            if (i4 >= 2) {
                break;
            }
            int i5 = 0;
            while (i5 < 9) {
                long j3 = jArrCopyOf[i5];
                int i6 = iArr[i5 & 1];
                int i7 = -((int) (((j3 >> 31) & j3) >> i6));
                jArrCopyOf[i5] = j3 + ((long) (i7 << i6));
                i5++;
                jArrCopyOf[i5] = jArrCopyOf[i5] - ((long) i7);
            }
            long j4 = jArrCopyOf[9];
            int i8 = -((int) (((j4 >> 31) & j4) >> 25));
            jArrCopyOf[9] = j4 + ((long) (i8 << 25));
            jArrCopyOf[0] = jArrCopyOf[0] - (((long) i8) * 19);
            i4++;
        }
        long j5 = jArrCopyOf[0];
        int i9 = -((int) (((j5 >> 31) & j5) >> 26));
        jArrCopyOf[0] = j5 + ((long) (i9 << 26));
        jArrCopyOf[1] = jArrCopyOf[1] - ((long) i9);
        int i10 = 0;
        while (true) {
            iArr2 = B0;
            if (i10 >= 2) {
                break;
            }
            int i11 = i3;
            while (i11 < 9) {
                long j6 = jArrCopyOf[i11];
                int i12 = i11 & 1;
                int i13 = i3;
                int i14 = i10;
                int i15 = (int) (j6 >> iArr[i12]);
                jArrCopyOf[i11] = j6 & ((long) iArr2[i12]);
                i11++;
                jArrCopyOf[i11] = jArrCopyOf[i11] + ((long) i15);
                i3 = i13;
                j2 = j2;
                i10 = i14;
            }
            i10++;
        }
        int i16 = i3;
        long j7 = jArrCopyOf[9];
        jArrCopyOf[9] = j7 & 33554431;
        long j8 = (((long) ((int) (j7 >> 25))) * j2) + jArrCopyOf[i16];
        jArrCopyOf[i16] = j8;
        int i17 = ~((((int) j8) - 67108845) >> 31);
        for (int i18 = 1; i18 < 10; i18++) {
            int i19 = ~(((int) jArrCopyOf[i18]) ^ iArr2[i18 & 1]);
            int i20 = i19 & (i19 << 16);
            int i21 = i20 & (i20 << 8);
            int i22 = i21 & (i21 << 4);
            int i23 = i22 & (i22 << 2);
            i17 &= (i23 & (i23 << 1)) >> 31;
        }
        jArrCopyOf[i16] = jArrCopyOf[i16] - ((long) (67108845 & i17));
        long j9 = 33554431 & i17;
        jArrCopyOf[1] = jArrCopyOf[1] - j9;
        for (i2 = 2; i2 < 10; i2 += 2) {
            jArrCopyOf[i2] = jArrCopyOf[i2] - ((long) (67108863 & i17));
            int i24 = i2 + 1;
            jArrCopyOf[i24] = jArrCopyOf[i24] - j9;
        }
        for (int i25 = i16; i25 < 10; i25++) {
            jArrCopyOf[i25] = jArrCopyOf[i25] << A0[i25];
        }
        byte[] bArr = new byte[32];
        for (int i26 = i16; i26 < 10; i26++) {
            int i27 = z0[i26];
            long j10 = bArr[i27];
            long j11 = jArrCopyOf[i26];
            bArr[i27] = (byte) (j10 | (j11 & 255));
            int i28 = i27 + 1;
            bArr[i28] = (byte) (((long) bArr[i28]) | ((j11 >> 8) & 255));
            int i29 = i27 + 2;
            bArr[i29] = (byte) (((long) bArr[i29]) | ((j11 >> 16) & 255));
            int i30 = i27 + 3;
            bArr[i30] = (byte) (((long) bArr[i30]) | ((j11 >> 24) & 255));
        }
        return bArr;
    }

    public static long[] d(byte[] bArr) {
        long[] jArr = new long[10];
        for (int i2 = 0; i2 < 10; i2++) {
            int i3 = z0[i2];
            jArr[i2] = ((((((long) (bArr[i3] & 255)) | (((long) (bArr[i3 + 1] & 255)) << 8)) | (((long) (bArr[i3 + 2] & 255)) << 16)) | (((long) (bArr[i3 + 3] & 255)) << 24)) >> A0[i2]) & ((long) B0[i2 & 1]);
        }
        return jArr;
    }

    public static void e(long[] jArr, long[] jArr2, long[] jArr3) {
        long j2 = jArr2[0];
        long j3 = jArr3[0];
        long j4 = j2 * j3;
        long j5 = jArr3[1];
        long j6 = jArr2[1];
        long j7 = (j6 * j3) + (j2 * j5);
        long j8 = jArr3[2];
        long j9 = jArr2[2];
        long j10 = (j9 * j3) + (j2 * j8) + ((j6 << 1) * j5);
        long j11 = jArr3[3];
        long j12 = jArr2[3];
        long j13 = (j12 * j3) + (j2 * j11) + (j9 * j5) + (j6 * j8);
        long j14 = jArr3[4];
        long j15 = jArr2[4];
        long j16 = (j15 * j3) + (j2 * j14) + (j9 * j8) + (((j12 * j5) + (j6 * j11)) << 1);
        long j17 = jArr3[5];
        long j18 = jArr2[5];
        long j19 = (j18 * j3) + (j2 * j17) + (j15 * j5) + (j6 * j14) + (j12 * j8) + (j9 * j11);
        long j20 = jArr3[6];
        long j21 = (j2 * j20) + (j15 * j8) + (j9 * j14) + (((j18 * j5) + ((j6 * j17) + (j12 * j11))) << 1);
        long j22 = jArr2[6];
        long j23 = (j22 * j3) + j21;
        long j24 = jArr3[7];
        long j25 = jArr2[7];
        long j26 = (j25 * j3) + (j2 * j24) + (j22 * j5) + (j6 * j20) + (j18 * j8) + (j9 * j17) + (j15 * j11) + (j12 * j14);
        long j27 = jArr3[8];
        long j28 = (j2 * j27) + (j22 * j8) + (j9 * j20) + (j15 * j14) + (((j25 * j5) + ((j6 * j24) + ((j18 * j11) + (j12 * j17)))) << 1);
        long j29 = jArr2[8];
        long j30 = (j29 * j3) + j28;
        long j31 = jArr3[9];
        long j32 = jArr2[9];
        long j33 = (j3 * j32) + (j2 * j31) + (j29 * j5) + (j6 * j27) + (j25 * j8) + (j9 * j24) + (j22 * j11) + (j12 * j20) + (j18 * j14) + (j15 * j17);
        long j34 = j5 * j32;
        long j35 = (j29 * j8) + (j9 * j27) + (j22 * j14) + (j15 * j20) + ((j34 + ((j6 * j31) + ((j25 * j11) + ((j12 * j24) + (j18 * j17))))) << 1);
        long j36 = j8 * j32;
        long j37 = j36 + (j9 * j31) + (j29 * j11) + (j12 * j27) + (j25 * j14) + (j15 * j24) + (j22 * j17) + (j18 * j20);
        long j38 = j11 * j32;
        long j39 = (j29 * j14) + (j15 * j27) + (j22 * j20) + ((j38 + ((j12 * j31) + ((j25 * j17) + (j18 * j24)))) << 1);
        long j40 = j14 * j32;
        long j41 = j29 * j20;
        long j42 = j20 * j32;
        g(new long[]{j4, j7, j10, j13, j16, j19, j23, j26, j30, j33, j35, j37, j39, j40 + (j15 * j31) + (j29 * j17) + (j18 * j27) + (j25 * j20) + (j22 * j24), j41 + (j22 * j27) + (((j17 * j32) + ((j18 * j31) + (j25 * j24))) << 1), j42 + (j22 * j31) + (j29 * j24) + (j25 * j27), (j29 * j27) + (((j24 * j32) + (j25 * j31)) << 1), (j27 * j32) + (j29 * j31), (j32 << 1) * j31}, jArr);
    }

    public static nfl f(nfl nflVar, nfl nflVar2) {
        vjk vjkVar = new vjk((byte) 9);
        jyg jygVar = new jyg((z8a) vjkVar.q);
        c33 c33Var = new c33(jygVar, new AtomicBoolean(false), vjkVar, (byte) 1);
        yd0 yd0Var = y0;
        nflVar.f(yd0Var, c33Var);
        nflVar2.f(yd0Var, c33Var);
        return jygVar.a;
    }

    public static void g(long[] jArr, long[] jArr2) {
        if (jArr.length != 19) {
            long[] jArr3 = new long[19];
            System.arraycopy(jArr, 0, jArr3, 0, jArr.length);
            jArr = jArr3;
        }
        long j2 = jArr[8];
        long j3 = jArr[18];
        long j4 = j2 + (j3 << 4);
        jArr[8] = j4;
        long j5 = j4 + (j3 << 1);
        jArr[8] = j5;
        jArr[8] = j5 + j3;
        long j6 = jArr[7];
        long j7 = jArr[17];
        long j8 = j6 + (j7 << 4);
        jArr[7] = j8;
        long j9 = j8 + (j7 << 1);
        jArr[7] = j9;
        jArr[7] = j9 + j7;
        long j10 = jArr[6];
        long j11 = jArr[16];
        long j12 = j10 + (j11 << 4);
        jArr[6] = j12;
        long j13 = j12 + (j11 << 1);
        jArr[6] = j13;
        jArr[6] = j13 + j11;
        long j14 = jArr[5];
        long j15 = jArr[15];
        long j16 = j14 + (j15 << 4);
        jArr[5] = j16;
        long j17 = j16 + (j15 << 1);
        jArr[5] = j17;
        jArr[5] = j17 + j15;
        long j18 = jArr[4];
        long j19 = jArr[14];
        long j20 = j18 + (j19 << 4);
        jArr[4] = j20;
        long j21 = j20 + (j19 << 1);
        jArr[4] = j21;
        jArr[4] = j21 + j19;
        long j22 = jArr[3];
        long j23 = jArr[13];
        long j24 = j22 + (j23 << 4);
        jArr[3] = j24;
        long j25 = j24 + (j23 << 1);
        jArr[3] = j25;
        jArr[3] = j25 + j23;
        long j26 = jArr[2];
        long j27 = jArr[12];
        long j28 = j26 + (j27 << 4);
        jArr[2] = j28;
        long j29 = j28 + (j27 << 1);
        jArr[2] = j29;
        jArr[2] = j29 + j27;
        long j30 = jArr[1];
        long j31 = jArr[11];
        long j32 = j30 + (j31 << 4);
        jArr[1] = j32;
        long j33 = j32 + (j31 << 1);
        jArr[1] = j33;
        jArr[1] = j33 + j31;
        long j34 = jArr[0];
        long j35 = jArr[10];
        long j36 = j34 + (j35 << 4);
        jArr[0] = j36;
        long j37 = j36 + (j35 << 1);
        jArr[0] = j37;
        jArr[0] = j37 + j35;
        h(jArr);
        System.arraycopy(jArr, 0, jArr2, 0, 10);
    }

    public static void h(long[] jArr) {
        jArr[10] = 0;
        int i2 = 0;
        while (i2 < 10) {
            long j2 = jArr[i2];
            long j3 = j2 / 67108864;
            jArr[i2] = j2 - (j3 << 26);
            int i3 = i2 + 1;
            long j4 = jArr[i3] + j3;
            jArr[i3] = j4;
            long j5 = j4 / 33554432;
            jArr[i3] = j4 - (j5 << 25);
            i2 += 2;
            jArr[i2] = jArr[i2] + j5;
        }
        long j6 = jArr[0];
        long j7 = jArr[10];
        long j8 = j6 + (j7 << 4);
        jArr[0] = j8;
        long j9 = j8 + (j7 << 1);
        jArr[0] = j9;
        long j10 = j9 + j7;
        jArr[0] = j10;
        jArr[10] = 0;
        long j11 = j10 / 67108864;
        jArr[0] = j10 - (j11 << 26);
        jArr[1] = jArr[1] + j11;
    }

    public static void i(long[] jArr, long[] jArr2) {
        long j2 = jArr2[0];
        long j3 = j2 << 1;
        long j4 = jArr2[1];
        long j5 = jArr2[2];
        long j6 = jArr2[3];
        long j7 = jArr2[4];
        long j8 = jArr2[5];
        long j9 = jArr2[6];
        long j10 = jArr2[7];
        long j11 = jArr2[8];
        long j12 = jArr2[9];
        g(new long[]{j2 * j2, j3 * j4, ((j2 * j5) + (j4 * j4)) << 1, ((j2 * j6) + (j4 * j5)) << 1, (j3 * j7) + ((j4 << 2) * j6) + (j5 * j5), ((j2 * j8) + ((j4 * j7) + (j5 * j6))) << 1, (((j4 << 1) * j8) + ((j2 * j9) + ((j5 * j7) + (j6 * j6)))) << 1, ((j2 * j10) + ((j4 * j9) + ((j5 * j8) + (j6 * j7)))) << 1, (j7 * j7) + ((((j2 * j11) + (j5 * j9)) + (((j6 * j8) + (j4 * j10)) << 1)) << 1), ((j2 * j12) + ((j4 * j11) + ((j5 * j10) + ((j6 * j9) + (j7 * j8))))) << 1, (((j5 * j11) + ((j7 * j9) + (j8 * j8))) + (((j4 * j12) + (j6 * j10)) << 1)) << 1, ((j5 * j12) + ((j6 * j11) + ((j7 * j10) + (j8 * j9)))) << 1, (j9 * j9) + (((j7 * j11) + (((j6 * j12) + (j8 * j10)) << 1)) << 1), ((j7 * j12) + ((j8 * j11) + (j9 * j10))) << 1, (((j8 << 1) * j12) + ((j9 * j11) + (j10 * j10))) << 1, ((j9 * j12) + (j10 * j11)) << 1, ((j10 << 2) * j12) + (j11 * j11), (j11 << 1) * j12, (j12 << 1) * j12}, jArr);
    }

    public static void j(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i2 = 0; i2 < 10; i2++) {
            jArr[i2] = jArr2[i2] - jArr3[i2];
        }
    }

    public static void k(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i2 = 0; i2 < 10; i2++) {
            jArr[i2] = jArr2[i2] + jArr3[i2];
        }
    }

    public static aok l() {
        ClassLoader classLoader = dok.class.getClassLoader();
        if (aok.class.equals(aok.class)) {
            try {
                try {
                    if (Class.forName("com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader", true, classLoader).getConstructor(null).newInstance(null) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ReflectiveOperationException e2) {
                    throw new IllegalStateException(e2);
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        try {
            Iterator it = Arrays.asList(new dok[0]).iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                try {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (ServiceConfigurationError e3) {
                    Logger.getLogger(znk.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(aok.class.getSimpleName()), (Throwable) e3);
                }
            }
            if (arrayList.size() == 1) {
                return (aok) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (aok) aok.class.getMethod("combine", Collection.class).invoke(null, arrayList);
            } catch (ReflectiveOperationException e4) {
                throw new IllegalStateException(e4);
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
