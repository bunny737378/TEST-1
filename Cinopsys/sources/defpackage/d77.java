package defpackage;

import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d77 {
    public static final cz2 B;
    public static final cz2 C;
    public static final cz2 D;
    public static final cz2 E;
    public static final cz2 F;
    public static final cz2 G;
    public static final cz2 H;
    public static final cz2 I;
    public static final cz2 J;
    public static final cz2 K;
    public static final cz2 L;
    public static final cz2 M;
    public static final cz2 N;
    public static final cz2 Q;
    public static final cz2 R;
    public static final cz2 S;
    public static final cz2 T;
    public static final cz2 V;
    public static final cz2 X;
    public static final cz2 Y;
    public static final cz2 Z;
    public static final cz2 b0;
    public static final cz2 c;
    public static final cz2 c0;
    public static final cz2 d0;
    public static final cz2 e;
    public static final cz2 e0;
    public static final cz2 f;
    public static final cz2 f0;
    public static final cz2 g;
    public static final cz2 g0;
    public static final cz2 h;
    public static final cz2 h0;
    public static final cz2 i0;
    public static final cz2 j;
    public static final cz2 n;
    public static final cz2 p0;
    public static final cz2 q;
    public static final cz2 q0;
    public static final cz2 r;
    public static final j27 r0;
    public static final cz2 s;
    public static final cz2 t;
    public static final cz2 u;
    public static final cz2 v;
    public static final cz2 w;
    public static final cz2 x;
    public static final cz2 y;
    public static final cz2 z;
    public static final lz a = new lz();
    public static final vy1 b = new vy1(4294045932L, 4279111184L);
    public static final cz2 d = new cz2(1329872465, false, new oo2(6));
    public static final cz2 i = new cz2(-636185930, false, new oo2(7));
    public static final cz2 k = new cz2(-713548672, false, new ez2(12));
    public static final cz2 l = new cz2(-352674199, false, new ez2(13));
    public static final cz2 m = new cz2(1928774463, false, new oo2(18));
    public static final cz2 o = new cz2(-1666521618, false, new ez2(22));
    public static final cz2 p = new cz2(1805203891, false, new oo2(19));
    public static final cz2 A = new cz2(1545358325, false, new lz2(5));
    public static final cz2 O = new cz2(706718913, false, new lz2(22));
    public static final cz2 P = new cz2(1499028696, false, new mz2(11));
    public static final cz2 U = new cz2(-1597862402, false, new oz2(9));
    public static final cz2 W = new cz2(1643548788, false, new pz2(9));
    public static final cz2 a0 = new cz2(1582488484, false, new pz2(22));
    public static final cz2 j0 = new cz2(234798230, false, new uz2(19));
    public static final cz2 k0 = new cz2(363411791, false, new zz2(11));
    public static final cz2 l0 = new cz2(1073151531, false, new zz2(12));
    public static final cz2 m0 = new cz2(-1698692524, false, new zz2(13));
    public static final cz2 n0 = new cz2(-1009948942, false, new zz2(14));
    public static final cz2 o0 = new cz2(529578467, false, new zz2(15));
    public static final byte[] s0 = {-19, -45, -11, 92, 26, 99, 18, 88, -42, -100, -9, -94, -34, -7, -34, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16};
    public static final am6 t0 = new am6();
    public static final byte[] u0 = {48, 49, 53, 0};
    public static final byte[] v0 = {48, 49, 48, 0};
    public static final byte[] w0 = {48, 48, 57, 0};
    public static final byte[] x0 = {48, 48, 53, 0};
    public static final byte[] y0 = {48, 48, 49, 0};
    public static final byte[] z0 = {48, 48, 49, 0};
    public static final byte[] A0 = {48, 48, 50, 0};

    static {
        byte b2 = 28;
        byte b3 = 0;
        c = new cz2(169097471, false, new j5(b2));
        byte b4 = 29;
        e = new cz2(1418639499, false, new j5(b4));
        f = new cz2(1513226168, false, new ez2(b3));
        byte b5 = 1;
        g = new cz2(-767858606, false, new ez2(b5));
        byte b6 = 2;
        h = new cz2(-64151414, false, new ez2(b6));
        byte b7 = 3;
        j = new cz2(434804337, false, new ez2(b7));
        byte b8 = 21;
        n = new cz2(-2019178132, false, new ez2(b8));
        byte b9 = 23;
        q = new cz2(-1365200605, false, new ez2(b9));
        byte b10 = 24;
        r = new cz2(-1764707035, false, new ez2(b10));
        byte b11 = 20;
        s = new cz2(1668885418, false, new oo2(b11));
        t = new cz2(-678351445, false, new oo2(b8));
        byte b12 = 25;
        u = new cz2(862352630, false, new ez2(b12));
        byte b13 = 4;
        v = new cz2(785311137, false, new gz2(b13));
        w = new cz2(1682121922, false, new fz2(b13));
        byte b14 = 10;
        x = new cz2(1709577769, false, new fz2(b14));
        y = new cz2(-174244892, false, new kz2(b5));
        byte b15 = 26;
        z = new cz2(-73339033, false, new gz2(b15));
        B = new cz2(586915096, false, new mz2(b6));
        C = new cz2(-1487779430, false, new mz2(b7));
        D = new cz2(1075481558, false, new mz2(b13));
        E = new cz2(-756315253, false, new mz2(b14));
        F = new cz2(1260365156, false, new lz2(b9));
        G = new cz2(-1099483536, false, new lz2(b10));
        H = new cz2(-158958875, false, new lz2(b12));
        I = new cz2(1776159729, false, new lz2(b15));
        byte b16 = 27;
        J = new cz2(1908592613, false, new lz2(b16));
        K = new cz2(-451256079, false, new lz2(b2));
        L = new cz2(489268582, false, new lz2(b4));
        M = new cz2(-1870580110, false, new lz2(b11));
        N = new cz2(999611213, false, new lz2(b8));
        Q = new cz2(1708911553, false, new nz2(b9));
        R = new cz2(-2090107421, false, new mz2(b4));
        S = new cz2(703956378, false, new nz2(b10));
        T = new cz2(332798435, false, new oz2(b3));
        V = new cz2(-1681331979, false, new oz2(b14));
        X = new cz2(-3559197, false, new rz2(b7));
        Y = new cz2(942378481, false, new rz2(b14));
        Z = new cz2(-39202156, false, new pz2(b8));
        b0 = new cz2(414328099, false, new pz2(b9));
        c0 = new cz2(-1514016380, false, new pz2(b10));
        d0 = new cz2(-12534665, false, new uz2(b13));
        e0 = new cz2(-1832221925, false, new vz2(b16));
        f0 = new cz2(891990909, false, new vz2(b2));
        g0 = new cz2(-601420893, false, new vz2(b4));
        h0 = new cz2(-1738374456, false, new zz2(b3));
        i0 = new cz2(-432460681, false, new uz2(b14));
        p0 = new cz2(-1712107049, false, new uz2(b9));
        q0 = new cz2(-228185472, false, new uz2(b10));
        r0 = new j27(new w1(new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, b13), new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, b14);
    }

    public static final void a(bu0 bu0Var, sr9 sr9Var, d5g d5gVar, uu5 uu5Var, int i2, int i3) {
        int i4;
        d5g d5gVar2;
        boolean z2;
        bu0Var.getClass();
        uu5Var.k0(1230467086);
        int i5 = (uu5Var.i(bu0Var) ? 4 : 2) | i2 | (uu5Var.g(sr9Var) ? 32 : 16);
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
        } else {
            i4 = i5 | (uu5Var.g(d5gVar) ? 256 : 128);
        }
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            d5g d5gVarO = null;
            d5g d5gVar3 = i6 != 0 ? null : d5gVar;
            if (bu0Var.g && d5gVar3 == null) {
                uu5Var.i0(1362868266);
                z2 = !((Boolean) uu5Var.k(e37.a)).booleanValue();
                uu5Var.r(false);
            } else {
                uu5Var.i0(-700755477);
                uu5Var.r(false);
                z2 = false;
            }
            if (z2) {
                uu5Var.i0(1362869219);
                d5gVarO = o(0, 3, uu5Var);
            } else {
                uu5Var.i0(-700700913);
            }
            uu5Var.r(false);
            if (d5gVar3 != null) {
                d5gVarO = d5gVar3;
            }
            sr9 sr9VarF = d26.f(1.0f, sr9Var, false);
            boolean zI = uu5Var.i(bu0Var) | uu5Var.g(d5gVarO);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new z(bu0Var, d5gVarO, (byte) 18);
                uu5Var.t0(objT);
            }
            bn1.a(sr9VarF, (gt5) objT, uu5Var, 0);
            d5gVar2 = d5gVar3;
        } else {
            uu5Var.b0();
            d5gVar2 = d5gVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zs0((byte) 0, i2, i3, bu0Var, sr9Var, d5gVar2);
        }
    }

    public static void b(j27 j27Var, oj8 oj8Var, rl4 rl4Var) {
        long[] jArr = new long[10];
        w1 w1Var = (w1) j27Var.t;
        long[] jArr2 = (long[]) w1Var.t;
        w1 w1Var2 = (w1) oj8Var.t;
        dok.k(jArr2, (long[]) w1Var2.u, (long[]) w1Var2.t);
        long[] jArr3 = (long[]) w1Var.u;
        dok.j(jArr3, (long[]) w1Var2.u, (long[]) w1Var2.t);
        dok.e(jArr3, jArr3, rl4Var.b);
        long[] jArr4 = (long[]) w1Var.v;
        long[] jArr5 = (long[]) w1Var.t;
        dok.e(jArr4, jArr5, rl4Var.a);
        long[] jArr6 = (long[]) j27Var.u;
        dok.e(jArr6, (long[]) oj8Var.u, rl4Var.c);
        rl4Var.a(jArr5, (long[]) w1Var2.v);
        dok.k(jArr, jArr5, jArr5);
        dok.j(jArr5, jArr4, jArr3);
        dok.k(jArr3, jArr4, jArr3);
        dok.k(jArr4, jArr, jArr6);
        dok.j(jArr6, jArr, jArr6);
    }

    public static final void c(ph4 ph4Var, bu0 bu0Var, float f2) {
        bu0Var.getClass();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32)) / 100.0f;
        ew ewVarA = hw.a();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
        RectF rectF = ewVarA.b;
        if (rectF == null) {
            rectF = new RectF();
            ewVarA.b = rectF;
        }
        rectF.set(0.0f, 0.0f, fIntBitsToFloat2, fIntBitsToFloat3);
        Path path = ewVarA.a;
        RectF rectF2 = ewVarA.b;
        rectF2.getClass();
        path.addOval(rectF2, Path.Direction.CCW);
        ai2 ai2VarE0 = ph4Var.E0();
        long jO = ai2VarE0.O();
        ai2VarE0.H().j();
        try {
            ((p26) ai2VarE0.t).g(ewVarA, 1);
            ArrayList arrayListC = ys0.c(bu0Var, f2);
            int size = arrayListC.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListC.get(i2);
                i2++;
                du0 du0Var = (du0) obj;
                if (du0Var.d > 0.0f) {
                    ew ewVarS = s(du0Var.a, fIntBitsToFloat);
                    float f3 = du0Var.c;
                    qh4 gdgVar = f3 > 0.0f ? new gdg(f3 * fIntBitsToFloat, 0.0f, 1, 1, null, 18) : zb5.a;
                    ht0 ht0Var = du0Var.e;
                    if (ht0Var != null) {
                        ph4.z0(ph4Var, ewVarS, r(ht0Var, fIntBitsToFloat), du0Var.d, gdgVar, 0, 48);
                    } else {
                        ph4.d1(ph4Var, ewVarS, ((long) du0Var.b) << 32, du0Var.d, gdgVar, 48);
                    }
                }
            }
        } finally {
            lra.v(ai2VarE0, jO);
        }
    }

    public static final sr9 d(sr9 sr9Var, ck5 ck5Var) {
        return sr9Var.K(new dk5(ck5Var));
    }

    public static final iji e(long j2) {
        double d2;
        double d3 = ((j2 >> 16) & 255) / 255.0d;
        double d4 = ((j2 >> 8) & 255) / 255.0d;
        double d5 = (j2 & 255) / 255.0d;
        double dMax = Math.max(d3, Math.max(d4, d5));
        double dMin = Math.min(d3, Math.min(d4, d5));
        double d6 = (dMax + dMin) / 2.0d;
        double d7 = dMax - dMin;
        Double dValueOf = Double.valueOf(0.0d);
        if (d7 == 0.0d) {
            return new iji(dValueOf, dValueOf, Double.valueOf(d6));
        }
        double dAbs = d7 / (1.0d - Math.abs((2.0d * d6) - 1.0d));
        if (dMax == d3) {
            d2 = ((d4 - d5) / d7) % 6.0d;
            if (d2 != 0.0d && Math.signum(d2) != 1.0d) {
                d2 += 6.0d;
            }
        } else {
            d2 = dMax == d4 ? ((d5 - d3) / d7) + 2.0d : ((d3 - d4) / d7) + 4.0d;
        }
        return new iji(Double.valueOf(d2 * 60.0d), Double.valueOf(dAbs), Double.valueOf(d6));
    }

    public static final long f(double d2, double d3, double d4) {
        iji ijiVar;
        double dAbs = (1.0d - Math.abs((2.0d * d4) - 1.0d)) * d3;
        double d5 = d2 / 60.0d;
        double d6 = d5 % 2.0d;
        Double dValueOf = Double.valueOf(0.0d);
        if (d6 != 0.0d && Math.signum(d6) != 1.0d) {
            d6 += 2.0d;
        }
        double dAbs2 = (1.0d - Math.abs(d6 - 1.0d)) * dAbs;
        double d7 = d4 - (dAbs / 2.0d);
        int i2 = (int) d5;
        if (i2 == 0) {
            ijiVar = new iji(Double.valueOf(dAbs), Double.valueOf(dAbs2), dValueOf);
        } else if (i2 == 1) {
            ijiVar = new iji(Double.valueOf(dAbs2), Double.valueOf(dAbs), dValueOf);
        } else if (i2 == 2) {
            ijiVar = new iji(dValueOf, Double.valueOf(dAbs), Double.valueOf(dAbs2));
        } else if (i2 != 3) {
            ijiVar = i2 != 4 ? new iji(Double.valueOf(dAbs), dValueOf, Double.valueOf(dAbs2)) : new iji(Double.valueOf(dAbs2), dValueOf, Double.valueOf(dAbs));
        } else {
            ijiVar = new iji(dValueOf, Double.valueOf(dAbs2), Double.valueOf(dAbs));
        }
        return (((long) zsk.u(ul8.Q((((Number) ijiVar.q).doubleValue() + d7) * 255.0d), 0, 255)) << 16) | 4278190080L | (((long) zsk.u(ul8.Q((((Number) ijiVar.t).doubleValue() + d7) * 255.0d), 0, 255)) << 8) | ((long) zsk.u(ul8.Q((((Number) ijiVar.u).doubleValue() + d7) * 255.0d), 0, 255));
    }

    public static boolean g(long[] jArr) {
        long[] jArr2 = new long[jArr.length + 1];
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        dok.h(jArr2);
        byte[] bArrC = dok.c(jArr2);
        for (int i2 = 0; i2 < 32; i2++) {
            if (bArrC[i2] != 0) {
                return true;
            }
        }
        return false;
    }

    public static final void h(hzi hziVar, ci7 ci7Var) {
        long jY = ((b27) ci7Var.Y.d).Y(0L);
        int iRound = Math.round(Float.intBitsToFloat((int) (jY >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (jY & 4294967295L)));
        hziVar.layout(iRound, iRound2, hziVar.getMeasuredWidth() + iRound, hziVar.getMeasuredHeight() + iRound2);
    }

    public static long i(int i2, byte[] bArr) {
        return (((long) bArr[i2]) & 255) | (((long) (bArr[i2 + 1] & 255)) << 8) | (((long) (bArr[i2 + 2] & 255)) << 16);
    }

    public static long j(int i2, byte[] bArr) {
        return i(i2, bArr) | (((long) (bArr[i2 + 3] & 255)) << 24);
    }

    public static final sr9 k(sr9 sr9Var, gt5 gt5Var) {
        return sr9Var.K(new xoa(gt5Var));
    }

    public static final int l(long j2, double d2, long j3, int i2) {
        return (int) (((1.0d - d2) * ((j3 >> i2) & 255)) + (((j2 >> i2) & 255) * d2));
    }

    public static final Long m(double d2, double d3, double d4, long j2) {
        Iterator it = new td4(d9e.T(new ta1((byte) 15), Double.valueOf(d3)), new ta1((byte) 16), (byte) 1).iterator();
        while (it.hasNext()) {
            long jF = f(d2, ((Double) it.next()).doubleValue(), d4);
            Long lValueOf = Long.valueOf(jF);
            double d5 = ((j2 >> 24) & 255) / 255.0d;
            if (ick.D((((long) l(j2, d5, jF, 16)) << 16) | 4278190080L | (((long) l(j2, d5, jF, 8)) << 8) | ((long) l(j2, d5, jF, 0)), jF) >= 4.5d) {
                return lValueOf;
            }
        }
        return null;
    }

    public static final long n(long j2, boolean z2) {
        Long lValueOf;
        long jF;
        long j3 = z2 ? 4293716969L : 4280295197L;
        if (ick.D(j2, j3) >= 3.0d) {
            return j2;
        }
        iji ijiVarE = e(j2);
        double dDoubleValue = ((Number) ijiVarE.q).doubleValue();
        double dDoubleValue2 = ((Number) ijiVarE.t).doubleValue();
        double dDoubleValue3 = ((Number) ijiVarE.u).doubleValue();
        double d2 = z2 ? -0.03d : 0.03d;
        Iterator it = new td4(d9e.T(new wy1(d2, (byte) 0), Double.valueOf(dDoubleValue3 + d2)), new ta1((byte) 14), (byte) 1).iterator();
        do {
            if (!it.hasNext()) {
                lValueOf = null;
                break;
            }
            jF = f(dDoubleValue, dDoubleValue2, ((Double) it.next()).doubleValue());
            lValueOf = Long.valueOf(jF);
        } while (ick.D(jF, j3) < 3.0d);
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return z2 ? 4278190080L : 4294967295L;
    }

    public static final d5g o(int i2, int i3, uu5 uu5Var) {
        int i4 = (i3 & 2) != 0 ? 24 : 12;
        uu5Var.i0(714821753);
        int i5 = i2 >> 3;
        int i6 = (i5 & 14) ^ 6;
        boolean z2 = true;
        boolean z3 = (i6 > 4 && uu5Var.e(i4)) || (i5 & 6) == 4;
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (z3 || objT == obj) {
            objT = new b4b(0.0f);
            uu5Var.t0(objT);
        }
        b4b b4bVar = (b4b) objT;
        Integer numValueOf = Integer.valueOf(i4);
        if ((i6 <= 4 || !uu5Var.e(i4)) && (i5 & 6) != 4) {
            z2 = false;
        }
        boolean zG = z2 | uu5Var.g(b4bVar);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == obj) {
            objT2 = new bt0(i4, b4bVar, null);
            uu5Var.t0(objT2);
        }
        jn4.h((ut5) objT2, uu5Var, numValueOf);
        uu5Var.r(false);
        return b4bVar;
    }

    public static byte[] p(byte[] bArr) {
        int i2;
        byte[] bArr2 = new byte[256];
        for (int i3 = 0; i3 < 256; i3++) {
            bArr2[i3] = (byte) (((bArr[i3 >> 3] & 255) >> (i3 & 7)) & 1);
        }
        for (int i4 = 0; i4 < 256; i4++) {
            if (bArr2[i4] != 0) {
                for (int i5 = 1; i5 <= 6 && (i2 = i4 + i5) < 256; i5++) {
                    byte b2 = bArr2[i2];
                    if (b2 != 0) {
                        byte b3 = bArr2[i4];
                        if ((b2 << i5) + b3 > 15) {
                            if (b3 - (b2 << i5) < -15) {
                                break;
                            }
                            bArr2[i4] = (byte) (b3 - (b2 << i5));
                            while (i2 < 256) {
                                if (bArr2[i2] == 0) {
                                    bArr2[i2] = 1;
                                    break;
                                }
                                bArr2[i2] = 0;
                                i2++;
                            }
                        } else {
                            bArr2[i4] = (byte) (b3 + (b2 << i5));
                            bArr2[i2] = 0;
                        }
                    }
                }
            }
        }
        return bArr2;
    }

    public static void q(j27 j27Var, oj8 oj8Var, rl4 rl4Var) {
        long[] jArr = new long[10];
        w1 w1Var = (w1) j27Var.t;
        long[] jArr2 = (long[]) w1Var.t;
        w1 w1Var2 = (w1) oj8Var.t;
        dok.k(jArr2, (long[]) w1Var2.u, (long[]) w1Var2.t);
        long[] jArr3 = (long[]) w1Var.u;
        dok.j(jArr3, (long[]) w1Var2.u, (long[]) w1Var2.t);
        dok.e(jArr3, jArr3, rl4Var.a);
        long[] jArr4 = (long[]) w1Var.v;
        long[] jArr5 = (long[]) w1Var.t;
        dok.e(jArr4, jArr5, rl4Var.b);
        long[] jArr6 = (long[]) j27Var.u;
        dok.e(jArr6, (long[]) oj8Var.u, rl4Var.c);
        rl4Var.a(jArr5, (long[]) w1Var2.v);
        dok.k(jArr, jArr5, jArr5);
        dok.j(jArr5, jArr4, jArr3);
        dok.k(jArr3, jArr4, jArr3);
        dok.j(jArr4, jArr, jArr6);
        dok.k(jArr6, jArr, jArr6);
    }

    public static final pie r(ht0 ht0Var, float f2) {
        float[] fArr = ht0Var.h;
        float f3 = ht0Var.c;
        float f4 = ht0Var.b;
        int length = fArr.length;
        k3b[] k3bVarArr = new k3b[length];
        for (int i2 = 0; i2 < length; i2++) {
            k3bVarArr[i2] = new k3b(Float.valueOf(ht0Var.h[i2]), new wl2(((long) ht0Var.g[i2]) << 32));
        }
        if (ht0Var.a) {
            k3b[] k3bVarArr2 = (k3b[]) Arrays.copyOf(k3bVarArr, length);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4 * f2)) << 32) | (((long) Float.floatToRawIntBits(f3 * f2)) & 4294967295L);
            float f5 = ht0Var.f * f2;
            if (f5 < 0.01f) {
                f5 = 0.01f;
            }
            return pp6.x(k3bVarArr2, jFloatToRawIntBits, f5, 8);
        }
        return pp6.r((k3b[]) Arrays.copyOf(k3bVarArr, length), (((long) Float.floatToRawIntBits(f4 * f2)) << 32) | (((long) Float.floatToRawIntBits(f3 * f2)) & 4294967295L), (((long) Float.floatToRawIntBits(ht0Var.d * f2)) << 32) | (((long) Float.floatToRawIntBits(ht0Var.e * f2)) & 4294967295L));
    }

    public static final ew s(float[] fArr, float f2) {
        fArr.getClass();
        ew ewVarA = hw.a();
        int i2 = 0;
        while (i2 < fArr.length) {
            float f3 = fArr[i2];
            if (f3 == 0.0f) {
                ewVarA.j(fArr[i2 + 1] * f2, fArr[i2 + 2] * f2);
            } else if (f3 == 1.0f) {
                ewVarA.i(fArr[i2 + 1] * f2, fArr[i2 + 2] * f2);
            } else if (f3 == 2.0f) {
                ewVarA.a.quadTo(fArr[i2 + 1] * f2, fArr[i2 + 2] * f2, fArr[i2 + 3] * f2, fArr[i2 + 4] * f2);
                i2 += 5;
            } else if (f3 == 3.0f) {
                ewVarA.g(fArr[i2 + 1] * f2, fArr[i2 + 2] * f2, fArr[i2 + 3] * f2, fArr[i2 + 4] * f2, fArr[i2 + 5] * f2, fArr[i2 + 6] * f2);
                i2 += 7;
            } else {
                ewVarA.f();
                i2++;
            }
            i2 += 3;
        }
        return ewVarA;
    }
}
