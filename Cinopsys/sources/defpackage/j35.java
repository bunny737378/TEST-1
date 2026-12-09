package defpackage;

import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final class j35 implements e16 {
    public final h16 a;
    public k35 b;
    public final pq6 c = new pq6((byte) 24, false);
    public f56 d;

    public j35(h16 h16Var) {
        this.a = h16Var;
    }

    public static final void n(ph4 ph4Var, p86 p86Var, ew ewVar, k35 k35Var, uad uadVar, long j, b1d b1dVar, long j2, float f) {
        if (ewVar != null) {
            ai2 ai2VarE0 = ph4Var.E0();
            long jO = ai2VarE0.O();
            ai2VarE0.H().j();
            try {
                ((p26) ai2VarE0.t).g(ewVar, 1);
                o(ph4Var, uadVar, j, f, b1dVar, p86Var, j2);
                lra.v(ai2VarE0, jO);
            } catch (Throwable th) {
                lra.v(ai2VarE0, jO);
                throw th;
            }
        } else {
            o(ph4Var, uadVar, j, f, b1dVar, p86Var, j2);
        }
        xo1 xo1VarB = f >= 1.0f ? k35Var.b() : k35Var.d();
        if (xo1VarB != null) {
            gdg gdgVarG = k35Var.g();
            if (gdgVarG != null) {
                as4.w(ph4Var, xo1VarB, gdgVarG, ewVar);
            } else {
                ds.r("Required value was null.");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0058  */
    public static final void o(ph4 ph4Var, uad uadVar, long j, float f, b1d b1dVar, p86 p86Var, long j2) {
        ph4 ph4Var2;
        wl2 wl2Var = uadVar.t;
        if (wl2Var != null) {
            long j3 = wl2Var.a;
            ph4.H0(ph4Var, wl2.c(wl2.d(j3) * f, j3), 0L, 0L, 0.0f, null, 0, 126);
        }
        if (wl2.d(j) > 0.0f) {
            ph4.H0(ph4Var, wl2.c(wl2.d(j) * f, j), 0L, 0L, 0.0f, null, 0, 126);
            if (wl2Var != null || b1dVar.j()) {
                ph4Var2 = ph4Var;
            } else {
                ph4Var2 = ph4Var;
                ry1.r(ph4Var2, p86Var, f, b1dVar);
            }
        } else {
            ph4Var2 = ph4Var;
        }
        if (wl2.d(j2) > 0.0f) {
            ph4.H0(ph4Var2, wl2.c(wl2.d(j2) * f, j2), 0L, 0L, 0.0f, null, 0, 126);
        }
    }

    @Override // defpackage.e16
    public final void b() {
        this.c.I(this.d);
        this.d = null;
        this.b = null;
    }

    @Override // defpackage.e16
    public final boolean e() {
        return true;
    }

    @Override // defpackage.e16
    public final void f(p86 p86Var, p86 p86Var2) {
        m(p86Var, p86Var2, false);
    }

    @Override // defpackage.e16
    public final void h(w86 w86Var, gji gjiVar) {
        w86Var.getClass();
        v06[] v06VarArr = kz5.a;
        if (gjiVar == gji.t || gjiVar.a() >= gji.v.a()) {
            f56 f56VarQ = this.d;
            if (f56VarQ == null) {
                f56VarQ = rn3.Q(w86Var.a);
            }
            this.c.I(f56VarQ);
            this.d = null;
            w86Var.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:106:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:111:0x0305  */
    /* JADX WARN: Code duplicated, block: B:114:0x031c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0322 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0324  */
    /* JADX WARN: Code duplicated, block: B:117:0x032d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0334  */
    /* JADX WARN: Code duplicated, block: B:122:0x0346  */
    /* JADX WARN: Code duplicated, block: B:123:0x034f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0370  */
    /* JADX WARN: Code duplicated, block: B:142:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x0129  */
    /* JADX WARN: Code duplicated, block: B:43:0x0132  */
    /* JADX WARN: Code duplicated, block: B:46:0x0159  */
    /* JADX WARN: Code duplicated, block: B:59:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:62:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:78:0x0244  */
    /* JADX WARN: Code duplicated, block: B:81:0x024e  */
    /* JADX WARN: Code duplicated, block: B:93:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:96:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:97:0x02de  */
    /* JADX WARN: Code duplicated, block: B:99:0x02e2  */
    @Override // defpackage.e16
    public final void k(p86 p86Var, p86 p86Var2) {
        long j;
        ew ewVarN;
        char c;
        long j2;
        ew ewVar;
        float f;
        xo1 xo1VarI;
        float f2;
        xo1 xo1Var;
        xo1 fv7Var;
        float f3;
        xo1 fv7Var2;
        float fD;
        float f4;
        gdg gdgVarG;
        gdg gdgVar;
        Float fValueOf;
        float f5;
        float f6;
        long j3;
        float f7;
        xo1 h1gVar;
        float f8;
        jz5 jz5Var;
        xo1 xo1Var2;
        float f9;
        xo1 xpcVar;
        long j4;
        h16 h16Var = this.a;
        if (h16Var.p.m * h16Var.l != 0.0f) {
            uad uadVarE = h16Var.E(p86Var2);
            float f10 = uadVarE.l;
            long j5 = uadVarE.c;
            qy5 qy5Var = h16Var.w;
            jz5 jz5VarX = as4.X(qy5Var != null ? qy5Var.d() : bki.b, h16Var.p.u, p86Var.i());
            float f11 = jz5VarX.b;
            long j6 = jz5VarX.a;
            k35 k35Var = this.b;
            ysf ysfVar = k35Var != null ? new ysf(k35Var.o()) : null;
            boolean z = false;
            if ((ysfVar == null ? false : ysf.a(ysfVar.a, p86Var.i())) && k35Var.p().equals(uadVarE) && k35Var.k().equals(jz5VarX)) {
                f2 = f10;
            } else {
                long j7 = uadVarE.h;
                mb3 mb3Var = uadVarE.s;
                float f12 = uadVarE.g;
                if (k35Var != null) {
                    j = j6;
                    k35 k35Var2 = (ysf.a(k35Var.o(), p86Var.i()) && k35Var.p().s.equals(mb3Var)) ? k35Var : null;
                    ewVarN = k35Var2 != null ? k35Var2.n() : null;
                    if (ewVarN == null) {
                        if (mb3Var.equals(mb3.e)) {
                            mb3Var = null;
                        }
                        if (mb3Var != null) {
                            long jI = p86Var.i();
                            j2 = 4294967295L;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI & 4294967295L));
                            float f13 = mb3Var.a;
                            c = ' ';
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L);
                            float f14 = mb3Var.b;
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L);
                            float f15 = mb3Var.c;
                            long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L);
                            float f16 = mb3Var.d;
                            ghd ghdVar = new ghd(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L));
                            ewVarN = hw.a();
                            ew.d(ewVarN, ghdVar);
                        } else {
                            c = ' ';
                            j2 = 4294967295L;
                            ewVar = null;
                        }
                        f = uadVarE.b * 0.25f * f10;
                        float fMax = Math.max(ysf.b(p86Var.i()) / 2.0f, 4.0f * f12);
                        if (f > 0.0f || fMax <= 0.0f) {
                            xo1VarI = null;
                        } else {
                            xo1VarI = (e77.h(k35Var != null ? Float.valueOf(k35Var.h()) : null, f) && rma.c(k35Var.p().h, j7) && k35Var.j() == fMax) ? k35Var.i() : new xpc(bn1.O(new wl2(wl2.c(f, -4294967296L)), new wl2(0L)), null, j7, fMax);
                        }
                        float fJ = as4.J(uadVarE.d);
                        if (f12 > 0.0f || fJ <= 0.0f || f10 <= 0.0f) {
                            f2 = f10;
                            xo1Var = xo1VarI;
                            fv7Var = null;
                        } else {
                            if ((k35Var != null ? k35Var.b() : null) == null || k35Var.a() != fJ) {
                                f2 = f10;
                                xo1Var = xo1VarI;
                            } else {
                                f2 = f10;
                                xo1Var = xo1VarI;
                                if (ysf.a(k35Var.o(), p86Var.i())) {
                                    fv7Var = k35Var.b();
                                }
                            }
                            fv7Var = new fv7(bn1.O(new wl2(wl2.c(fJ, -4294967296L)), new wl2(0L)), null, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (p86Var.i() >> c)))) << c) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (p86Var.i() & j2)))) & j2));
                        }
                        float f17 = fJ * f2;
                        if (f12 > 0.0f || f17 <= 0.0f) {
                            f3 = 0.0f;
                            fv7Var2 = null;
                        } else {
                            if ((k35Var != null ? k35Var.d() : null) != null && k35Var.c() == f17 && ysf.a(k35Var.o(), p86Var.i())) {
                                fv7Var2 = k35Var.d();
                                f3 = 0.0f;
                            } else {
                                f3 = 0.0f;
                                fv7Var2 = new fv7(bn1.O(new wl2(wl2.c(f17, -4294967296L)), new wl2(0L)), null, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (p86Var.i() >> c)))) << c) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (p86Var.i() & j2)))) & j2));
                            }
                        }
                        fD = wl2.d(j5) * f2;
                        if (r15 > f3) {
                            f4 = f12;
                        } else if (fD > f3) {
                            f4 = 2.0f;
                        } else {
                            f4 = f3;
                        }
                        if (f4 <= f3) {
                            gdgVar = null;
                        } else {
                            if (k35Var != null) {
                                gdgVarG = k35Var.g();
                            } else {
                                gdgVarG = null;
                            }
                            if (gdgVarG == null && k35Var.p().g == r15) {
                                gdgVar = k35Var.g();
                            } else {
                                gdgVar = new gdg(f4 * 2.0f, 0.0f, 0, 0, null, 30);
                            }
                        }
                        if (fD <= f3) {
                            f5 = f3;
                            f7 = fD;
                            h1gVar = null;
                        } else {
                            if (k35Var != null) {
                                fValueOf = Float.valueOf(k35Var.e());
                            } else {
                                fValueOf = null;
                            }
                            if (e77.h(fValueOf, fD)) {
                                f5 = f3;
                                f6 = fD;
                                j3 = j5;
                                if (ili.a(k35Var.p().c, j3)) {
                                    h1gVar = k35Var.f();
                                    f7 = f6;
                                }
                            } else {
                                f5 = f3;
                                f6 = fD;
                                j3 = j5;
                            }
                            f7 = f6;
                            h1gVar = new h1g(wl2.c(f7, j3));
                        }
                        f8 = jz5VarX.c * 0.32f * f2;
                        if (jz5VarX.a() || f8 <= f5) {
                            jz5Var = jz5VarX;
                            xo1Var2 = fv7Var;
                            f9 = f8;
                            xpcVar = null;
                        } else {
                            if (e77.h(k35Var != null ? Float.valueOf(k35Var.l()) : null, f8)) {
                                jz5Var = jz5VarX;
                                xo1Var2 = fv7Var;
                                j4 = j;
                                if (rma.c(k35Var.k().a, j4) && k35Var.k().b == f11) {
                                    xpcVar = k35Var.m();
                                    f9 = f8;
                                }
                            } else {
                                jz5Var = jz5VarX;
                                xo1Var2 = fv7Var;
                                j4 = j;
                            }
                            long j8 = j4;
                            f9 = f8;
                            xpcVar = new xpc(bn1.O(new wl2(wl2.c(f8, -4294967296L)), new wl2(0L)), null, j8, f11);
                        }
                        this.b = new k35(p86Var.i(), uadVarE, ewVar, f, fMax, xo1Var, fJ, xo1Var2, f17, fv7Var2, gdgVar, f7, h1gVar, jz5Var, f9, xpcVar);
                    } else {
                        c = ' ';
                        j2 = 4294967295L;
                    }
                    ewVar = ewVarN;
                    f = uadVarE.b * 0.25f * f10;
                    float fMax2 = Math.max(ysf.b(p86Var.i()) / 2.0f, 4.0f * f12);
                    if (f > 0.0f) {
                        xo1VarI = null;
                    } else {
                        xo1VarI = null;
                    }
                    float fJ2 = as4.J(uadVarE.d);
                    if (f12 > 0.0f) {
                        f2 = f10;
                        xo1Var = xo1VarI;
                        fv7Var = null;
                    } else {
                        f2 = f10;
                        xo1Var = xo1VarI;
                        fv7Var = null;
                    }
                    float f18 = fJ2 * f2;
                    if (f12 > 0.0f) {
                        f3 = 0.0f;
                        fv7Var2 = null;
                    } else {
                        f3 = 0.0f;
                        fv7Var2 = null;
                    }
                    fD = wl2.d(j5) * f2;
                    if (r15 > f3) {
                        f4 = f12;
                    } else if (fD > f3) {
                        f4 = 2.0f;
                    } else {
                        f4 = f3;
                    }
                    if (f4 <= f3) {
                        gdgVar = null;
                    } else {
                        if (k35Var != null) {
                            gdgVarG = k35Var.g();
                        } else {
                            gdgVarG = null;
                        }
                        if (gdgVarG == null) {
                            gdgVar = new gdg(f4 * 2.0f, 0.0f, 0, 0, null, 30);
                        } else {
                            gdgVar = new gdg(f4 * 2.0f, 0.0f, 0, 0, null, 30);
                        }
                    }
                    if (fD <= f3) {
                        f5 = f3;
                        f7 = fD;
                        h1gVar = null;
                    } else {
                        if (k35Var != null) {
                            fValueOf = Float.valueOf(k35Var.e());
                        } else {
                            fValueOf = null;
                        }
                        if (e77.h(fValueOf, fD)) {
                            f5 = f3;
                            f6 = fD;
                            j3 = j5;
                            if (ili.a(k35Var.p().c, j3)) {
                                h1gVar = k35Var.f();
                                f7 = f6;
                            }
                        } else {
                            f5 = f3;
                            f6 = fD;
                            j3 = j5;
                        }
                        f7 = f6;
                        h1gVar = new h1g(wl2.c(f7, j3));
                    }
                    f8 = jz5VarX.c * 0.32f * f2;
                    if (jz5VarX.a()) {
                        jz5Var = jz5VarX;
                        xo1Var2 = fv7Var;
                        f9 = f8;
                        xpcVar = null;
                    } else {
                        jz5Var = jz5VarX;
                        xo1Var2 = fv7Var;
                        f9 = f8;
                        xpcVar = null;
                    }
                    this.b = new k35(p86Var.i(), uadVarE, ewVar, f, fMax2, xo1Var, fJ2, xo1Var2, f18, fv7Var2, gdgVar, f7, h1gVar, jz5Var, f9, xpcVar);
                } else {
                    j = j6;
                }
                if (ewVarN == null) {
                    if (mb3Var.equals(mb3.e)) {
                        mb3Var = null;
                    }
                    if (mb3Var != null) {
                        long jI2 = p86Var.i();
                        j2 = 4294967295L;
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jI2 >> 32));
                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jI2 & 4294967295L));
                        float f19 = mb3Var.a;
                        c = ' ';
                        long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(f19)) << 32) | (((long) Float.floatToRawIntBits(f19)) & 4294967295L);
                        float f110 = mb3Var.b;
                        long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(f110)) << 32) | (((long) Float.floatToRawIntBits(f110)) & 4294967295L);
                        float f111 = mb3Var.c;
                        long jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(f111)) << 32) | (((long) Float.floatToRawIntBits(f111)) & 4294967295L);
                        float f112 = mb3Var.d;
                        ghd ghdVar2 = new ghd(0.0f, 0.0f, fIntBitsToFloat3, fIntBitsToFloat4, jFloatToRawIntBits4, jFloatToRawIntBits5, jFloatToRawIntBits6, (((long) Float.floatToRawIntBits(f112)) << 32) | (((long) Float.floatToRawIntBits(f112)) & 4294967295L));
                        ewVarN = hw.a();
                        ew.d(ewVarN, ghdVar2);
                    } else {
                        c = ' ';
                        j2 = 4294967295L;
                        ewVar = null;
                    }
                    f = uadVarE.b * 0.25f * f10;
                    float fMax3 = Math.max(ysf.b(p86Var.i()) / 2.0f, 4.0f * f12);
                    if (f > 0.0f) {
                        xo1VarI = null;
                    } else {
                        xo1VarI = null;
                    }
                    float fJ3 = as4.J(uadVarE.d);
                    if (f12 > 0.0f) {
                        f2 = f10;
                        xo1Var = xo1VarI;
                        fv7Var = null;
                    } else {
                        f2 = f10;
                        xo1Var = xo1VarI;
                        fv7Var = null;
                    }
                    float f113 = fJ3 * f2;
                    if (f12 > 0.0f) {
                        f3 = 0.0f;
                        fv7Var2 = null;
                    } else {
                        f3 = 0.0f;
                        fv7Var2 = null;
                    }
                    fD = wl2.d(j5) * f2;
                    if (r15 > f3) {
                        f4 = f12;
                    } else if (fD > f3) {
                        f4 = 2.0f;
                    } else {
                        f4 = f3;
                    }
                    if (f4 <= f3) {
                        gdgVar = null;
                    } else {
                        if (k35Var != null) {
                            gdgVarG = k35Var.g();
                        } else {
                            gdgVarG = null;
                        }
                        if (gdgVarG == null) {
                            gdgVar = new gdg(f4 * 2.0f, 0.0f, 0, 0, null, 30);
                        } else {
                            gdgVar = new gdg(f4 * 2.0f, 0.0f, 0, 0, null, 30);
                        }
                    }
                    if (fD <= f3) {
                        f5 = f3;
                        f7 = fD;
                        h1gVar = null;
                    } else {
                        if (k35Var != null) {
                            fValueOf = Float.valueOf(k35Var.e());
                        } else {
                            fValueOf = null;
                        }
                        if (e77.h(fValueOf, fD)) {
                            f5 = f3;
                            f6 = fD;
                            j3 = j5;
                            if (ili.a(k35Var.p().c, j3)) {
                                h1gVar = k35Var.f();
                                f7 = f6;
                            }
                        } else {
                            f5 = f3;
                            f6 = fD;
                            j3 = j5;
                        }
                        f7 = f6;
                        h1gVar = new h1g(wl2.c(f7, j3));
                    }
                    f8 = jz5VarX.c * 0.32f * f2;
                    if (jz5VarX.a()) {
                        jz5Var = jz5VarX;
                        xo1Var2 = fv7Var;
                        f9 = f8;
                        xpcVar = null;
                    } else {
                        jz5Var = jz5VarX;
                        xo1Var2 = fv7Var;
                        f9 = f8;
                        xpcVar = null;
                    }
                    this.b = new k35(p86Var.i(), uadVarE, ewVar, f, fMax3, xo1Var, fJ3, xo1Var2, f113, fv7Var2, gdgVar, f7, h1gVar, jz5Var, f9, xpcVar);
                } else {
                    c = ' ';
                    j2 = 4294967295L;
                }
                ewVar = ewVarN;
                f = uadVarE.b * 0.25f * f10;
                float fMax4 = Math.max(ysf.b(p86Var.i()) / 2.0f, 4.0f * f12);
                if (f > 0.0f) {
                    xo1VarI = null;
                } else {
                    xo1VarI = null;
                }
                float fJ4 = as4.J(uadVarE.d);
                if (f12 > 0.0f) {
                    f2 = f10;
                    xo1Var = xo1VarI;
                    fv7Var = null;
                } else {
                    f2 = f10;
                    xo1Var = xo1VarI;
                    fv7Var = null;
                }
                float f114 = fJ4 * f2;
                if (f12 > 0.0f) {
                    f3 = 0.0f;
                    fv7Var2 = null;
                } else {
                    f3 = 0.0f;
                    fv7Var2 = null;
                }
                fD = wl2.d(j5) * f2;
                if (r15 > f3) {
                    f4 = f12;
                } else if (fD > f3) {
                    f4 = 2.0f;
                } else {
                    f4 = f3;
                }
                if (f4 <= f3) {
                    gdgVar = null;
                } else {
                    if (k35Var != null) {
                        gdgVarG = k35Var.g();
                    } else {
                        gdgVarG = null;
                    }
                    if (gdgVarG == null) {
                        gdgVar = new gdg(f4 * 2.0f, 0.0f, 0, 0, null, 30);
                    } else {
                        gdgVar = new gdg(f4 * 2.0f, 0.0f, 0, 0, null, 30);
                    }
                }
                if (fD <= f3) {
                    f5 = f3;
                    f7 = fD;
                    h1gVar = null;
                } else {
                    if (k35Var != null) {
                        fValueOf = Float.valueOf(k35Var.e());
                    } else {
                        fValueOf = null;
                    }
                    if (e77.h(fValueOf, fD)) {
                        f5 = f3;
                        f6 = fD;
                        j3 = j5;
                        if (ili.a(k35Var.p().c, j3)) {
                            h1gVar = k35Var.f();
                            f7 = f6;
                        }
                    } else {
                        f5 = f3;
                        f6 = fD;
                        j3 = j5;
                    }
                    f7 = f6;
                    h1gVar = new h1g(wl2.c(f7, j3));
                }
                f8 = jz5VarX.c * 0.32f * f2;
                if (jz5VarX.a()) {
                    jz5Var = jz5VarX;
                    xo1Var2 = fv7Var;
                    f9 = f8;
                    xpcVar = null;
                } else {
                    jz5Var = jz5VarX;
                    xo1Var2 = fv7Var;
                    f9 = f8;
                    xpcVar = null;
                }
                this.b = new k35(p86Var.i(), uadVarE, ewVar, f, fMax4, xo1Var, fJ4, xo1Var2, f114, fv7Var2, gdgVar, f7, h1gVar, jz5Var, f9, xpcVar);
            }
            long jL = d26.L(p86Var.i());
            f56 f56VarQ = rn3.Q(p86Var2.t);
            this.d = f56VarQ;
            if (bki.W(f2) && dtk.j(jL)) {
                z = true;
            }
            f56VarQ.getClass();
            pq6 pq6Var = this.c;
            if (!z) {
                pq6Var.I(f56VarQ);
                return;
            }
            j56 j56Var = (j56) pq6Var.t;
            if (j56Var == null || j56Var.s) {
                pq6Var.t = f56VarQ.b();
                pq6Var.u = f56VarQ;
            }
        }
    }

    @Override // defpackage.e16
    public final void l(p86 p86Var, p86 p86Var2) {
        k35 k35Var = this.b;
        if (k35Var != null) {
            uad uadVarP = k35Var.p();
            if (uadVarP.f == 16 || uadVarP.l <= 0.0f) {
                return;
            }
            Trace.beginSection("HazeGlass.fallbackForeground");
            try {
                ew ewVarN = k35Var.n();
                as4.x(p86Var, k35Var.k(), k35Var.m(), ewVarN);
                xo1 xo1VarF = k35Var.f();
                if (xo1VarF != null) {
                    gdg gdgVarG = k35Var.g();
                    if (gdgVarG == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    as4.w(p86Var, xo1VarF, gdgVarG, ewVarN);
                }
                xo1 xo1VarI = k35Var.i();
                if (xo1VarI != null) {
                    if (ewVarN != null) {
                        ai2 ai2VarE0 = p86Var.E0();
                        long jO = ai2VarE0.O();
                        ai2VarE0.H().j();
                        try {
                            ((p26) ai2VarE0.t).g(ewVarN, 1);
                            ph4.C0(p86Var, xo1VarI, k35Var.j(), uadVarP.h, null, 120);
                            ai2VarE0.H().q();
                            ai2VarE0.j0(jO);
                        } catch (Throwable th) {
                            ai2VarE0.H().q();
                            ai2VarE0.j0(jO);
                            throw th;
                        }
                    } else {
                        ph4.C0(p86Var, xo1VarI, k35Var.j(), uadVarP.h, null, 120);
                    }
                }
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
    }

    public final void m(p86 p86Var, p86 p86Var2, boolean z) {
        pq6 pq6Var = this.c;
        k35 k35Var = this.b;
        if (k35Var != null) {
            uad uadVarP = k35Var.p();
            long j = uadVarP.e;
            float f = uadVarP.l;
            long j2 = uadVarP.f;
            if (j == 16 || j2 == 16 || f <= 0.0f) {
                return;
            }
            Trace.beginSection("HazeGlass.fallbackDraw");
            try {
                ew ewVarN = k35Var.n();
                b1d b1dVarM = this.a.M();
                b1d b1dVarM2 = ry1.M(qgl.g(0L, p86Var.i()), b1dVarM);
                if (z && uadVarP.t == null && wl2.d(j) <= 0.0f && !b1dVarM2.j()) {
                    ry1.r(p86Var, p86Var2, 1.0f, b1dVarM2);
                }
                if (f >= 1.0f) {
                    n(p86Var, p86Var2, ewVarN, k35Var, uadVarP, j, b1dVarM2, j2, 1.0f);
                } else {
                    j56 j56Var = (j56) pq6Var.t;
                    if (!((j56Var == null || j56Var.s) ? false : true)) {
                        n(p86Var, p86Var2, ewVarN, k35Var, uadVarP, j, b1dVarM2, j2, uadVarP.l);
                    } else {
                        if (j56Var == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        long jL = d26.L(p86Var.i());
                        j56Var.g(f);
                        j56Var.h(3);
                        j56Var.j(1);
                        j56Var.l(null);
                        p86Var.q.A(jL, new i35(p86Var2, z, b1dVarM, ewVarN, k35Var, uadVarP, j, b1dVarM2, j2), j56Var);
                        j56Var.m(0L, d26.P(jL), 0.0f);
                        qt.t(p86Var, j56Var);
                    }
                }
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }
}
