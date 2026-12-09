package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class whg {
    public static final float[] a = {0.45f, 4.0f, 2.0f};
    public static final float[] b = {3.2f, 1.4f};
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;
    public static final long g;
    public static final long h;
    public static final long i;
    public static final long j;
    public static final long k;
    public static final long l;
    public static final long m;

    static {
        long jF = rn3.f(255, 246, 222, 255);
        c = jF;
        d = wl2.c(0.45f, jF);
        e = rn3.f(255, 244, 214, 255);
        f = rn3.f(52, 30, 4, 255);
        g = rn3.f(255, 214, 140, 255);
        h = rn3.f(255, 248, 228, 255);
        i = rn3.f(30, 14, 0, 255);
        j = rn3.f(226, 233, 250, 255);
        k = rn3.f(250, 252, 255, 255);
        l = rn3.f(8, 10, 18, 255);
        m = wl2.c(0.75f, rn3.f(44, 26, 4, 255));
    }

    public static final void a(et5 et5Var, List list, boolean z, sr9 sr9Var, uu5 uu5Var, int i2) {
        et5Var.getClass();
        list.getClass();
        uu5Var.k0(489389015);
        int i3 = (uu5Var.i(et5Var) ? 4 : 2) | i2 | (uu5Var.g(list) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.g(sr9Var) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            c5h c5hVarS = zsk.S(0, 1, uu5Var);
            sr9 sr9VarD = ttf.d(sr9Var, 1.0f);
            boolean zG = ((i3 & 896) == 256) | uu5Var.g(c5hVarS) | ((i3 & 112) == 32) | ((i3 & 14) == 4);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new mn(z, c5hVarS, list, et5Var);
                uu5Var.t0(objT);
            }
            ayc.k(uu5Var, bv3.s(sr9VarD, (gt5) objT));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new thg(et5Var, list, z, sr9Var, i2, (byte) 0);
        }
    }

    public static final void b(final int i2, final int i3, final et5 et5Var, uu5 uu5Var, final boolean z) {
        int i4;
        uu5Var.k0(-2002098935);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.d(24.0f) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.h(z) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            jy1 jy1Var = a13.a;
            if (i5 != 0) {
                Object objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = new neg((byte) 4);
                    uu5Var.t0(objT);
                }
                et5Var = (et5) objT;
            }
            sr9 sr9VarP = ttf.p(pr9.q, 24.0f);
            boolean z2 = ((i4 & 112) == 32) | ((i4 & 896) == 256);
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new ep2((byte) 4, et5Var, z);
                uu5Var.t0(objT2);
            }
            ayc.k(uu5Var, bv3.s(sr9VarP, (gt5) objT2));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: uhg
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    whg.b(nal.K(i2 | 1), i3, et5Var, (uu5) obj, z);
                    return woi.a;
                }
            };
        }
    }

    public static final void c(ph4 ph4Var, ew ewVar, float f2, float f3, float f4, float f5, float f6, boolean z) {
        long jC = wl2.c(0.95f * f6, e);
        long jC2 = wl2.c(0.8f * f6, f);
        wl2 wl2Var = new wl2(z ? jC : jC2);
        if (z) {
            jC = jC2;
        }
        ph4.z0(ph4Var, ewVar, new fv7(bn1.O(wl2Var, new wl2(jC)), null, (((long) Float.floatToRawIntBits(((-f2) * f4) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(((-f3) * f4) / 2.0f)) & 4294967295L), (((long) Float.floatToRawIntBits((f2 * f4) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f3 * f4) / 2.0f)) & 4294967295L)), 0.0f, new gdg(f5, 0.0f, 0, 1, null, 22), 0, 52);
    }

    public static final ew d(float f2) {
        ew ewVarA = hw.a();
        float[] fArr = shg.e;
        ewVarA.j(fArr[0] * f2, fArr[1] * f2);
        ewVarA.i(fArr[2] * f2, fArr[3] * f2);
        ewVarA.i(fArr[4] * f2, fArr[5] * f2);
        return ewVarA;
    }

    public static final void e(ph4 ph4Var, u4h u4hVar, float f2, float f3, long j2, qh4 qh4Var) {
        u4hVar.getClass();
        long j3 = u4hVar.c;
        nal.k(ph4Var, u4hVar, j2, (((long) Float.floatToRawIntBits(f2 - (((int) (j3 >> 32)) / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(f3 - (((int) (j3 & 4294967295L)) / 2.0f))) & 4294967295L), 0.0f, qh4Var, 184);
    }

    public static final void f(ph4 ph4Var, fb9 fb9Var, ztk ztkVar) throws Throwable {
        ai2 ai2Var;
        float f2;
        long j2;
        int i2;
        float f3;
        int i3;
        sji sjiVar = fb9Var.u;
        ew ewVar = fb9Var.k;
        ew ewVar2 = fb9Var.j;
        float f4 = fb9Var.a;
        boolean z = fb9Var.d;
        float f5 = sjiVar.n;
        float f6 = sjiVar.o;
        float f7 = sjiVar.p;
        float f8 = sjiVar.q;
        boolean z2 = ztkVar != null;
        float f9 = z2 ? fb9Var.h : fb9Var.g;
        float f10 = 1.0f;
        float fAbs = ((1.0f - Math.abs(f5)) * 0.4f) + 0.6f;
        float f11 = fb9Var.i;
        ai2 ai2VarE0 = ph4Var.E0();
        long jO = ai2VarE0.O();
        ai2VarE0.H().j();
        try {
            boolean z3 = z2;
            ((p26) ai2VarE0.t).g(ewVar2, 1);
            float f12 = -f11;
            try {
                float f13 = 2.0f * f11;
                ph4.U0(ph4Var, g(fb9Var, f9, f6, f5, false), (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L), 0.0f, null, 0, 120);
                if (z3) {
                    ai2 ai2VarE1 = ph4Var.E0();
                    long jO2 = ai2VarE1.O();
                    ai2VarE1.H().j();
                    f2 = f12;
                    try {
                        ((p26) ai2VarE1.t).g(ewVar, 1);
                        ph4.U0(ph4Var, g(fb9Var, f9, f6, f5, true), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L), 0.0f, null, 0, 120);
                        ai2VarE1.H().q();
                        ai2VarE1.j0(jO2);
                    } catch (Throwable th) {
                        ai2VarE1.H().q();
                        ai2VarE1.j0(jO2);
                        throw th;
                    }
                } else {
                    f2 = f12;
                }
                if (z) {
                    ew ewVar3 = fb9Var.o;
                    ai2 ai2VarE2 = ph4Var.E0();
                    long jO3 = ai2VarE2.O();
                    ai2VarE2.H().j();
                    try {
                        ((p26) ai2VarE2.t).g(ewVar3, 1);
                        ph4.U0(ph4Var, m(fb9Var, f9, f5, f6), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L), 0.0f, null, 0, 120);
                        ai2VarE2.H().q();
                        ai2VarE2.j0(jO3);
                        j2 = l;
                    } catch (Throwable th2) {
                        ai2VarE2.H().q();
                        ai2VarE2.j0(jO3);
                        throw th2;
                    }
                } else {
                    j2 = i;
                }
                float f14 = f9;
                ph4.U0(ph4Var, pp6.x(new k3b[]{new k3b(Float.valueOf(0.0f), new wl2(wl2.c(0.0f, j2))), new k3b(Float.valueOf(0.24193549f), new wl2(wl2.c(0.0f, j2))), new k3b(Float.valueOf(1.0f), new wl2(wl2.c(0.36f, j2)))}, 0L, f4 * 0.62f, 8), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L), 0.0f, null, 0, 120);
                if (z3) {
                    i2 = 0;
                    f3 = shg.l[0];
                } else {
                    i2 = 0;
                    f3 = 1.0f;
                }
                if (z3) {
                    i3 = 1;
                    f10 = shg.l[1];
                } else {
                    i3 = 1;
                }
                float f15 = 0.42f * f4 * f10;
                float f16 = f3 * 0.75f;
                float f17 = f5;
                float f18 = f3;
                int i4 = i3;
                ai2Var = ai2VarE0;
                try {
                    k(ph4Var, fb9Var, f14, f17, f6, f15, f16, false);
                    k(ph4Var, fb9Var, f14, f17, f6, 0.3f * f4 * f10, f18 * 0.8f, true);
                    ai2 ai2VarE3 = ph4Var.E0();
                    long jO4 = ai2VarE3.O();
                    ai2VarE3.H().j();
                    try {
                        ((p26) ai2VarE3.t).g(ewVar, i4);
                        if (z && !z3) {
                            int i5 = i2;
                            for (Object obj : (List) fb9Var.r.getValue()) {
                                int i6 = i5 + 1;
                                if (i5 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                ph4.d1(ph4Var, (ew) obj, ((long) ((rhg) fb9Var.s.getValue()).a(f17, f6, fb9Var.q, i5)) << 32, 0.0f, null, 60);
                                f17 = f17;
                                i5 = i6;
                            }
                        }
                        fb9Var.a(ph4Var, f7, f8, z3);
                        ai2VarE3.H().q();
                        ai2VarE3.j0(jO4);
                        lra.v(ai2Var, jO);
                        int i7 = i2;
                        c(ph4Var, ewVar2, f7, f8, fb9Var.a, ph4Var.b() * 2.0f, fAbs, false);
                        ListIterator listIterator = fb9Var.t.listIterator(i7);
                        while (true) {
                            ow7 ow7Var = (ow7) listIterator;
                            if (!ow7Var.hasNext()) {
                                break;
                            }
                            lfd lfdVar = (lfd) ow7Var.next();
                            float f19 = f8;
                            c(ph4Var, lfdVar.a, f7, f19, fb9Var.a, lfdVar.b, lfdVar.c, lfdVar.d);
                            f8 = f19;
                        }
                        if (ztkVar != null) {
                            float fB = ph4Var.b() * (-0.45f);
                            for (gr4 gr4Var : (List) ztkVar.t) {
                                float f20 = (f8 * fB) + gr4Var.b;
                                long j3 = d;
                                zb5 zb5Var = zb5.a;
                                e(ph4Var, gr4Var.a, f7 * fB, f20, j3, zb5Var);
                                e(ph4Var, gr4Var.a, 0.0f, gr4Var.b, -64721626687602688L, zb5Var);
                            }
                            return;
                        }
                        float f21 = fb9Var.m;
                        ew ewVar4 = fb9Var.l;
                        gdg gdgVar = new gdg(f21, 0.0f, 1, 1, null, 18);
                        float fB2 = ph4Var.b() * (-f7) * 0.9f;
                        float fB3 = ph4Var.b() * (-f8) * 0.9f;
                        ((p26) ph4Var.E0().t).E(fB2, fB3);
                        try {
                            ph4.d1(ph4Var, ewVar4, wl2.c(0.6f, c), 0.0f, gdgVar, 52);
                            ((p26) ph4Var.E0().t).E(-fB2, -fB3);
                            float fB4 = ph4Var.b() * f7 * 0.8f;
                            float fB5 = ph4Var.b() * f8 * 0.8f;
                            ((p26) ph4Var.E0().t).E(fB4, fB5);
                            try {
                                ph4.d1(ph4Var, ewVar4, wl2.c(0.5f, rn3.f(30, 16, i7, 255)), 0.0f, gdgVar, 52);
                                ((p26) ph4Var.E0().t).E(-fB4, -fB5);
                                ph4.d1(ph4Var, ewVar4, fb9Var.p, 0.0f, gdgVar, 52);
                            } catch (Throwable th3) {
                                ((p26) ph4Var.E0().t).E(-fB4, -fB5);
                                throw th3;
                            }
                        } catch (Throwable th4) {
                            ((p26) ph4Var.E0().t).E(-fB2, -fB3);
                            throw th4;
                        }
                    } catch (Throwable th5) {
                        ai2VarE3.H().q();
                        ai2VarE3.j0(jO4);
                        throw th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    lra.v(ai2Var, jO);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                ai2Var = ai2VarE0;
                lra.v(ai2Var, jO);
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            ai2Var = ai2VarE0;
        }
    }

    public static final fv7 g(fb9 fb9Var, float f2, float f3, float f4, boolean z) {
        int iA;
        boolean z2 = fb9Var.d;
        ArrayList arrayList = new ArrayList(7);
        int i2 = 0;
        while (true) {
            float f5 = fb9Var.f;
            if (i2 >= 7) {
                return new fv7(arrayList, null, ((long) Float.floatToRawIntBits(-f5)) & 4294967295L, ((long) Float.floatToRawIntBits(f5)) & 4294967295L);
            }
            float f6 = (((fb9Var.a * i2) / 6.0f) + (-f5)) * f2;
            float fSqrt = (float) Math.sqrt((f6 * f6) + 1.0f);
            if (z) {
                float[] fArr = shg.a;
                float f7 = f6 / fSqrt;
                float f8 = f4 / fSqrt;
                float[] fArr2 = z2 ? shg.s : shg.f;
                float fMax = Math.max(0.0f, f8);
                float f9 = 2.0f * fMax;
                float f10 = f7 * f9;
                float f11 = (f9 * f8) - 1.0f;
                float f12 = -f10;
                float fD = shg.d(-0.57f, 1.07f, f12);
                float f13 = ((f12 - 0.1f) * 6.5f) / 4.3f;
                float fD2 = shg.d(-0.3f, 0.5f, f11) * (((float) Math.exp(-(f13 * f13))) / 4.3f);
                float fPow = (float) Math.pow(1.0f - fMax, 5.0d);
                float f14 = fArr2[0];
                float fD3 = lra.D(fD2, 0.75f, (0.47f * fD) + 0.03f, lra.c(1.0f, f14, fPow, f14));
                float f15 = fArr2[1];
                float fD4 = lra.D(fD2, 0.72f, (0.442f * fD) + 0.028f, lra.c(1.0f, f15, fPow, f15));
                float f16 = fArr2[2];
                iA = (shg.f(fD3) << 16) | (-16777216) | (shg.f(fD4) << 8) | shg.f(lra.D(fD2, 0.66f, (fD * 0.404f) + 0.026f, lra.c(1.0f, f16, fPow, f16)));
            } else {
                float[] fArr3 = shg.a;
                iA = shg.a(f3 / fSqrt, f6 / fSqrt, f4 / fSqrt, false, z2);
            }
            arrayList.add(new wl2(((long) iA) << 32));
            i2++;
        }
    }

    public static final void h(ph4 ph4Var, float f2, float f3) {
        if (f3 <= 0.0f || f3 >= 1.0f) {
            return;
        }
        float f4 = ((1.8f * f3) - 0.9f) * f2 * 0.70710677f;
        float f5 = 0.32f * f2 * 0.70710677f;
        long jF = rn3.f(255, 224, 170, 255);
        Float fValueOf = Float.valueOf(0.0f);
        long j2 = g;
        float f6 = f4 - f5;
        float f7 = f4 + f5;
        fv7 fv7VarR = pp6.r(new k3b[]{new k3b(fValueOf, new wl2(wl2.c(0.0f, j2))), new k3b(Float.valueOf(0.42f), new wl2(wl2.c(0.28f, jF))), new k3b(Float.valueOf(0.5f), new wl2(wl2.c(0.7f, rn3.f(255, 250, 236, 255)))), new k3b(Float.valueOf(0.58f), new wl2(wl2.c(0.28f, jF))), new k3b(Float.valueOf(1.0f), new wl2(wl2.c(0.0f, j2)))}, (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), (((long) Float.floatToRawIntBits(f7)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L));
        float f8 = -f2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L);
        float f9 = 2.0f * f2;
        ph4.U0(ph4Var, fv7VarR, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f9)) << 32) | (((long) Float.floatToRawIntBits(f9)) & 4294967295L), 0.0f, null, 12, 56);
    }

    public static final void i(ph4 ph4Var, fb9 fb9Var, a1j a1jVar) {
        int i2;
        float[] fArr;
        Paint paint = fb9Var.y;
        Path path = fb9Var.x;
        a1jVar.getClass();
        sji sjiVar = fb9Var.u;
        float[] fArr2 = sjiVar.s;
        float[] fArr3 = sjiVar.t;
        int[] iArr = sjiVar.u;
        float[] fArr4 = sjiVar.r;
        vua vuaVar = sjiVar.a;
        float f2 = 0.002f;
        if (Math.abs(sjiVar.h) <= 0.002f) {
            i2 = 0;
        } else {
            float[] fArr5 = vuaVar.a;
            int i3 = vuaVar.c;
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i4 << 1;
                float f3 = fArr5[i5];
                float f4 = sjiVar.c;
                float f5 = f3 * f4;
                float f6 = f2;
                float f7 = sjiVar.d;
                float f8 = f7 / ((sjiVar.h * f5) + f7);
                fArr4[i4] = (f5 * sjiVar.g * f8) + sjiVar.e;
                fArr2[i4] = (fArr5[i5 + 1] * f4 * f8) + sjiVar.f;
                i4++;
                f2 = f6;
            }
            float f9 = f2;
            float[] fArr6 = vuaVar.d;
            int i6 = 0;
            i2 = 0;
            while (i6 < i3) {
                int i7 = i6 << 1;
                float f10 = fArr6[i7];
                float f11 = (-f10) * sjiVar.h;
                if (f11 > f9) {
                    int i8 = (i6 + 1) % i3;
                    iArr[i2] = a1jVar.d(f10 * sjiVar.g, fArr6[i7 + 1], f11);
                    int i9 = i2 << 3;
                    float f12 = fArr4[i6];
                    float f13 = sjiVar.j;
                    fArr3[i9] = f12 + f13;
                    fArr3[i9 + 1] = fArr2[i6];
                    fArr3[i9 + 2] = fArr4[i8] + f13;
                    fArr3[i9 + 3] = fArr2[i8];
                    float f14 = fArr4[i8];
                    fArr = fArr2;
                    float f15 = sjiVar.k;
                    fArr3[i9 + 4] = f14 + f15;
                    fArr3[i9 + 5] = fArr[i8];
                    fArr3[i9 + 6] = fArr4[i6] + f15;
                    fArr3[i9 + 7] = fArr[i6];
                    i2++;
                } else {
                    fArr = fArr2;
                }
                i6++;
                fArr2 = fArr;
            }
        }
        Canvas canvasC = gs.c(ph4Var.E0().H());
        for (int i10 = 0; i10 < i2; i10++) {
            int i11 = i10 << 3;
            paint.setColor(iArr[i10]);
            path.rewind();
            path.moveTo(fArr3[i11], fArr3[i11 + 1]);
            path.lineTo(fArr3[i11 + 2], fArr3[i11 + 3]);
            path.lineTo(fArr3[i11 + 4], fArr3[i11 + 5]);
            path.lineTo(fArr3[i11 + 6], fArr3[i11 + 7]);
            path.close();
            canvasC.drawPath(path, paint);
        }
    }

    public static u4h j(c5h c5hVar, float f2, z04 z04Var, String str, po5 po5Var, float f3, long j2, int i2, int i3) {
        return c5h.a(c5hVar, str, new t5h(0L, qt.M(f3 / f2, 4294967296L), po5Var, null, cki.a, (i3 & 64) != 0 ? qt.M(Float.NaN, 0L) : j2, 0L, 0, (i3 & 128) != 0 ? 0 : i2, 0L, null, null, 0, 16711513), false, 1, 0L, null, z04Var, 1892);
    }

    public static final void k(ph4 ph4Var, fb9 fb9Var, float f2, float f3, float f4, float f5, float f6, boolean z) {
        long j2;
        long j3;
        float f7;
        char c2;
        long j4;
        xo1 xo1VarR;
        float f8 = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        float f9 = 1.0f;
        Float fValueOf2 = Float.valueOf(1.0f);
        float[] fArr = shg.g;
        boolean z2 = fb9Var.d;
        float f10 = fb9Var.i;
        if (z2) {
            j2 = j;
            j3 = k;
        } else {
            j2 = g;
            j3 = h;
        }
        int i2 = 0;
        while (i2 < 2) {
            int i3 = i2 * 3;
            float f11 = fArr[i3];
            float f12 = fArr[i3 + 1];
            float f13 = fArr[i3 + 2] + f9;
            int i4 = i2;
            float fSqrt = (float) Math.sqrt((f13 * f13) + (f12 * f12) + (f11 * f11));
            float f14 = ((f11 * f3) - (f13 * f4)) / fSqrt;
            float f15 = ((f13 * f3) + (f11 * f4)) / fSqrt;
            if (f15 >= 0.15f) {
                float f16 = (f14 / f15) / f2;
                float f17 = ((f12 / fSqrt) / f15) / f2;
                float[] fArr2 = b;
                float f18 = (fArr2[i4] * f6) / fArr2[0];
                if (z) {
                    c2 = ' ';
                    j4 = 4294967295L;
                    xo1VarR = pp6.x(new k3b[]{new k3b(fValueOf, new wl2(wl2.c(f18 * 0.8f, j3))), new k3b(Float.valueOf(0.3f), new wl2(wl2.c(f18 * 0.3f, j2))), new k3b(fValueOf2, new wl2(wl2.c(f8, j2)))}, (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f17)) & 4294967295L), f5, 8);
                    f7 = f8;
                } else {
                    c2 = ' ';
                    j4 = 4294967295L;
                    float f19 = (f16 * 0.94f) - (f17 * 0.34f);
                    float f20 = 0.2f * f18;
                    f7 = 0.0f;
                    k3b[] k3bVarArr = {new k3b(fValueOf, new wl2(wl2.c(f8, j2))), new k3b(Float.valueOf(0.34f), new wl2(wl2.c(f20, j2))), new k3b(Float.valueOf(0.5f), new wl2(wl2.c(f18 * 0.62f, j3))), new k3b(Float.valueOf(0.66f), new wl2(wl2.c(f20, j2))), new k3b(fValueOf2, new wl2(wl2.c(0.0f, j2)))};
                    float f21 = f19 - f5;
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f21 * 0.94f)) << 32) | (((long) Float.floatToRawIntBits(f21 * (-0.34f))) & 4294967295L);
                    float f22 = f19 + f5;
                    xo1VarR = pp6.r(k3bVarArr, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(f22 * 0.94f)) << 32) | (((long) Float.floatToRawIntBits(f22 * (-0.34f))) & 4294967295L));
                }
                xo1 xo1Var = xo1VarR;
                float f23 = -f10;
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f23)) << c2) | (((long) Float.floatToRawIntBits(f23)) & j4);
                float f24 = 2.0f * f10;
                ph4.U0(ph4Var, xo1Var, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(f24)) << c2) | (((long) Float.floatToRawIntBits(f24)) & j4), 0.0f, null, 12, 56);
            } else {
                f7 = f8;
                fValueOf = fValueOf;
                j3 = j3;
            }
            i2 = i4 + 1;
            f8 = f7;
            fValueOf = fValueOf;
            j3 = j3;
            f9 = 1.0f;
        }
    }

    public static final ew l(vua vuaVar, float f2) {
        vuaVar.getClass();
        ew ewVarA = hw.a();
        float[] fArr = vuaVar.a;
        ewVarA.j(fArr[0] * f2, fArr[1] * f2);
        int length = fArr.length / 2;
        for (int i2 = 1; i2 < length; i2++) {
            int i3 = i2 << 1;
            ewVarA.i(fArr[i3] * f2, fArr[i3 + 1] * f2);
        }
        ewVarA.f();
        return ewVarA;
    }

    public static final wjg m(fb9 fb9Var, float f2, float f3, float f4) {
        float f5 = fb9Var.f * 0.94f * f2;
        k3b[] k3bVarArr = new k3b[49];
        for (int i2 = 0; i2 < 49; i2++) {
            float f6 = i2 / 48.0f;
            float f7 = f6 * 6.2831855f;
            double d2 = f7;
            float fCos = ((float) Math.cos(d2)) * f5;
            float fSin = ((float) Math.sin(d2)) * f5;
            float fSqrt = (float) Math.sqrt((fSin * fSin) + (fCos * fCos) + 1.0f);
            Float fValueOf = Float.valueOf(f6);
            float[] fArr = shg.a;
            float f8 = (f7 / 6.2831855f) + 1.25f;
            float fFloor = f8 - ((float) Math.floor(f8));
            k3bVarArr[i2] = new k3b(fValueOf, new wl2(((long) shg.c(((fCos * f3) + f4) / fSqrt, fSin / fSqrt, (f3 - (fCos * f4)) / fSqrt, shg.b(0, fFloor), shg.b(8, fFloor), shg.b(4, fFloor), 0.0f, 0.0f, 0.0f, 1.15f)) << 32));
        }
        k3b[] k3bVarArr2 = (k3b[]) Arrays.copyOf(k3bVarArr, 49);
        ArrayList arrayList = new ArrayList(k3bVarArr2.length);
        for (k3b k3bVar : k3bVarArr2) {
            wl2 wl2Var = (wl2) k3bVar.t;
            long j2 = wl2Var.a;
            arrayList.add(wl2Var);
        }
        ArrayList arrayList2 = new ArrayList(k3bVarArr2.length);
        for (k3b k3bVar2 : k3bVarArr2) {
            arrayList2.add(Float.valueOf(((Number) k3bVar2.q).floatValue()));
        }
        return new wjg(0L, arrayList, arrayList2, 0);
    }
}
