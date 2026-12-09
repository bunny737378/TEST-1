package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kuf {
    public static final kuf a = new kuf();
    public static final ew b = hw.a();

    public static void e(ph4 ph4Var, long j, long j2, long j3, float f, float f2) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        ghd ghdVarI = ayc.i(qgl.g(j, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)), jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits2, jFloatToRawIntBits);
        ew ewVar = b;
        ew.d(ewVar, ghdVarI);
        ph4.d1(ph4Var, ewVar, j3, 0.0f, null, 60);
        ewVar.m();
    }

    public final void a(c3a c3aVar, sr9 sr9Var, guf gufVar, boolean z, long j, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        long j2;
        int i3;
        sr9 sr9Var3;
        long j3;
        uu5Var.k0(-290277409);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var.g(c3aVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        int i4 = i2 | 48 | (uu5Var.g(gufVar) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024) | 8192;
        if (uu5Var.Y(i4 & 1, (74899 & i4) != 74898)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                gyi gyiVar = uuf.a;
                long jG = ayc.g(4.0f, 44.0f);
                i3 = i4 & (-57345);
                sr9Var3 = pr9.q;
                j3 = jG;
            } else {
                uu5Var.b0();
                i3 = i4 & (-57345);
                sr9Var3 = sr9Var;
                j3 = j;
            }
            uu5Var.s();
            int i5 = i3 & 14;
            int i6 = i3 << 3;
            b(c3aVar, sr9Var3, gufVar, z, j3, uu5Var, i5 | 432 | (i6 & 7168) | (i6 & 57344) | 1572864);
            sr9Var2 = sr9Var3;
            j2 = j3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            j2 = j;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new huf(this, c3aVar, sr9Var2, gufVar, z, j2, i, (byte) 0);
        }
    }

    public final void b(c3a c3aVar, sr9 sr9Var, guf gufVar, boolean z, long j, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-949601789);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(c3aVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(false) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(gufVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.h(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.f(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.g(this) ? 1048576 : 524288;
        }
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            int i3 = i2 >> 3;
            uuf.e(c3aVar, sr9Var, gufVar, z, j, uu5Var, (i2 & 14) | (i3 & 112) | (i3 & 896) | (i3 & 7168) | (i3 & 57344) | ((i2 << 12) & 458752));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new huf(this, c3aVar, sr9Var, gufVar, z, j, i, (byte) 1);
        }
    }

    public final void c(hqc hqcVar, sr9 sr9Var, boolean z, guf gufVar, ut5 ut5Var, vt5 vt5Var, float f, float f2, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        ut5 ut5Var2;
        vt5 vt5Var2;
        float f3;
        float f4;
        int i3;
        sr9 sr9Var3;
        ut5 ut5Var3;
        float f5;
        float f6;
        vt5 vt5Var3;
        uu5Var.k0(-541824132);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(hqcVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i4 = i2 | 48;
        if ((i & 384) == 0) {
            i4 |= uu5Var.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= uu5Var.g(gufVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i4 |= 8192;
        }
        int i5 = 196608 | i4;
        if ((1572864 & i) == 0) {
            i5 = 720896 | i4;
        }
        if ((12582912 & i) == 0) {
            i5 |= 4194304;
        }
        if ((100663296 & i) == 0) {
            i5 |= uu5Var.g(this) ? 67108864 : 33554432;
        }
        if (uu5Var.Y(i5 & 1, (38347923 & i5) != 38347922)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                boolean z2 = ((((i5 & 7168) ^ 3072) > 2048 && uu5Var.g(gufVar)) || (i5 & 3072) == 2048) | ((i5 & 896) == 256);
                Object objT = uu5Var.T();
                jy1 jy1Var = a13.a;
                if (z2 || objT == jy1Var) {
                    objT = new uh(gufVar, z, (byte) 12);
                    uu5Var.t0(objT);
                }
                ut5 ut5Var4 = (ut5) objT;
                Object objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = qx1.u;
                    uu5Var.t0(objT2);
                }
                gyi gyiVar = uuf.a;
                i3 = i5 & (-33087489);
                sr9Var3 = pr9.q;
                ut5Var3 = ut5Var4;
                f5 = 6.0f;
                f6 = 2.0f;
                vt5Var3 = (vt5) objT2;
            } else {
                uu5Var.b0();
                i3 = i5 & (-33087489);
                sr9Var3 = sr9Var;
                ut5Var3 = ut5Var;
                vt5Var3 = vt5Var;
                f5 = f;
                f6 = f2;
            }
            uu5Var.s();
            int i6 = (i3 & 14) | 48;
            int i7 = i3 << 3;
            d(hqcVar, sr9Var3, z, gufVar, ut5Var3, vt5Var3, f5, f6, uu5Var, i6 | (i7 & 896) | (i7 & 7168) | (57344 & i7) | (3670016 & i7) | (i7 & 1879048192));
            sr9Var2 = sr9Var3;
            f4 = f6;
            f3 = f5;
            vt5Var2 = vt5Var3;
            ut5Var2 = ut5Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            ut5Var2 = ut5Var;
            vt5Var2 = vt5Var;
            f3 = f;
            f4 = f2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new iuf(this, hqcVar, sr9Var2, z, gufVar, ut5Var2, vt5Var2, f3, f4, i, (byte) 0);
        }
    }

    public final void d(final hqc hqcVar, sr9 sr9Var, boolean z, guf gufVar, final ut5 ut5Var, final vt5 vt5Var, final float f, final float f2, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2;
        long j;
        long j2;
        uu5Var.k0(-1719396904);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(hqcVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.d(Float.NaN) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(gufVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(ut5Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.i(vt5Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var.d(f) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= uu5Var.d(f2) ? 67108864 : 33554432;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 38347923) != 38347922)) {
            final long jA = gufVar.a(z, false);
            int i3 = i2;
            final long jA2 = gufVar.a(z, true);
            if (z) {
                j = gufVar.e;
                j2 = gufVar.c;
            } else {
                j = gufVar.j;
                j2 = gufVar.h;
            }
            ((ggd) uu5Var.k(sfd.a)).getClass();
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            gyi gyiVar = uuf.a;
            sr9 sr9VarH = ttf.h(sr9VarF, 16.0f);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new np6((byte) 27);
                uu5Var.t0(objT);
            }
            sr9 sr9VarJ = qt.J(sr9VarH, (vt5) objT);
            boolean zI = ((i3 & 112) == 32) | uu5Var.i(hqcVar) | uu5Var.f(jA) | uu5Var.f(jA2) | uu5Var.f(j) | uu5Var.f(j2) | ((i3 & 29360128) == 8388608) | uu5Var.d(0.0f) | uu5Var.d(0.0f) | ((i3 & 234881024) == 67108864) | ((i3 & 458752) == 131072) | ((i3 & 3670016) == 1048576);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                uu5Var2 = uu5Var;
                final long j3 = j;
                final long j4 = j2;
                objT2 = new gt5() { // from class: juf
                    /* JADX WARN: Code duplicated, block: B:96:0x02c2  */
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        float fY0;
                        float fY1;
                        float f3;
                        boolean z2;
                        ut5 ut5Var2;
                        long jFloatToRawIntBits;
                        float f4;
                        float f5;
                        long jFloatToRawIntBits2;
                        float f6;
                        float f7;
                        long jFloatToRawIntBits3;
                        int iFloatToRawIntBits;
                        ph4 ph4Var = (ph4) obj;
                        float fIntBitsToFloat = cf4.c(Float.NaN, Float.NaN) ? Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) / 2.0f : ph4Var.y0(Float.NaN);
                        kuf kufVar = kuf.a;
                        hqc hqcVar2 = hqcVar;
                        float[] fArr = hqcVar2.d;
                        float fB = hqcVar2.b();
                        float fA = hqcVar2.a();
                        float fK0 = ph4Var.k0(hqcVar2.e.h());
                        ph4Var.k0(hqcVar2.f.h());
                        float fK1 = ph4Var.k0(hqcVar2.g.h());
                        ph4Var.k0(hqcVar2.h.h());
                        float f8 = f + 0.0f;
                        float fK2 = ph4Var.k0(fIntBitsToFloat);
                        boolean z3 = ph4Var.getLayoutDirection() == eh7.t;
                        float fY2 = ph4Var.y0(fK2);
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                        boolean z4 = e77.f(fB, ze0.O0(fArr)) || e77.f(fB, ze0.X0(fArr));
                        float fC = (fArr.length == 0 || (e77.f(fA, ze0.O0(fArr)) || e77.f(fA, ze0.X0(fArr)))) ? lra.c(fIntBitsToFloat2, 0.0f, fA, 0.0f) : (((fIntBitsToFloat2 - 0.0f) - (fY2 * 2.0f)) * fA) + 0.0f + fY2;
                        float fC2 = (fArr.length == 0 || z4) ? lra.c(fIntBitsToFloat2, 0.0f, fB, 0.0f) : (((fIntBitsToFloat2 - 0.0f) - (fY2 * 2.0f)) * fB) + 0.0f + fY2;
                        float fY3 = ph4Var.y0(f2);
                        if (cf4.b(f8, 0.0f) > 0) {
                            fY0 = ph4Var.y0(f8) + (ph4Var.y0(fK0) / 2.0f);
                        } else {
                            fY0 = 0.0f;
                        }
                        if (cf4.b(f8, 0.0f) > 0) {
                            fY1 = ph4Var.y0(f8) + (ph4Var.y0(fK1) / 2.0f);
                        } else {
                            fY1 = 0.0f;
                        }
                        ph4Var.Q0();
                        float f9 = fY0 + 0.0f + fY2;
                        long j5 = jA;
                        ut5 ut5Var3 = ut5Var;
                        if (fC2 > f9) {
                            if (z3) {
                                f7 = fY2;
                                f6 = fY3;
                            } else {
                                f6 = fY2;
                                f7 = fY3;
                            }
                            float f10 = fC2 - fY0;
                            long jFloatToRawIntBits4 = z3 ? ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - f10)) << 32 : 0L;
                            f3 = 0.0f;
                            z2 = z3;
                            long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(f10 - 0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)))) & 4294967295L);
                            ut5Var2 = ut5Var3;
                            ph4Var = ph4Var;
                            kuf.e(ph4Var, jFloatToRawIntBits4, jFloatToRawIntBits5, j5, f6, f7);
                            if (z2) {
                                float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - 0.0f) - fY2;
                                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (ph4Var.Q0() & 4294967295L));
                                jFloatToRawIntBits3 = Float.floatToRawIntBits(fIntBitsToFloat3);
                                iFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat4);
                            } else {
                                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (ph4Var.Q0() & 4294967295L));
                                jFloatToRawIntBits3 = Float.floatToRawIntBits(fY2 + 0.0f);
                                iFloatToRawIntBits = Float.floatToRawIntBits(fIntBitsToFloat5);
                            }
                            long j6 = (jFloatToRawIntBits3 << 32) | (((long) iFloatToRawIntBits) & 4294967295L);
                            if (ut5Var2 != null) {
                                ut5Var2.p(ph4Var, new rma(j6));
                            }
                        } else {
                            f3 = 0.0f;
                            z2 = z3;
                            ut5Var2 = ut5Var3;
                        }
                        if (fC < (fIntBitsToFloat2 - fY1) - fY2) {
                            if (z2) {
                                f5 = fY2;
                                f4 = fY3;
                            } else {
                                f4 = fY2;
                                f5 = fY3;
                            }
                            float f11 = fC + fY1;
                            float f12 = fIntBitsToFloat2 - f11;
                            long jFloatToRawIntBits6 = z2 ? 0L : ((long) Float.floatToRawIntBits(f11)) << 32;
                            float fIntBitsToFloat6 = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                            ph4Var = ph4Var;
                            kuf.e(ph4Var, jFloatToRawIntBits6, (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat6)) & 4294967295L), j5, f5, f4);
                            if (z2) {
                                jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fY2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.Q0() & 4294967295L)))) & 4294967295L);
                            } else {
                                jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - fY2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.Q0() & 4294967295L)))) & 4294967295L);
                            }
                            if (ut5Var2 != null) {
                                ut5Var2.p(ph4Var, new rma(jFloatToRawIntBits2));
                            }
                        }
                        float f13 = fC2 + fY0;
                        float f14 = fC - fY1;
                        float f15 = f14 - f13;
                        if (f15 > fY3) {
                            kuf.e(ph4Var, ((long) (z2 ? Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - f14) : Float.floatToRawIntBits(f13))) << 32, (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)))) & 4294967295L), jA2, fY3, fY3);
                        }
                        float f16 = f3 + fY2;
                        float f17 = fIntBitsToFloat2 - fY2;
                        float f18 = fC2 - fY0;
                        float f19 = fC + fY1;
                        int length = fArr.length;
                        int i4 = 0;
                        int i5 = 0;
                        while (i4 < length) {
                            float f20 = fArr[i4];
                            int i6 = i5 + 1;
                            if (ut5Var2 == null || !(i5 == 0 || i5 == fArr.length - 1)) {
                                float fW = tl8.w(f16, f17, f20);
                                if ((fW < f18 || fW > f13) && (fW < f14 || fW > f19)) {
                                    if (z2) {
                                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - fW)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.Q0() & 4294967295L)))) & 4294967295L);
                                    } else {
                                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.Q0() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fW)) << 32);
                                    }
                                    vt5Var.g(ph4Var, new rma(jFloatToRawIntBits), new wl2((fW < f13 || fW > f14) ? j3 : j4));
                                } else {
                                    f16 = f16;
                                    length = length;
                                }
                            } else {
                                f16 = f16;
                                length = length;
                            }
                            i4++;
                            f16 = f16;
                            length = length;
                            i5 = i6;
                        }
                        return woi.a;
                    }
                };
                uu5Var2.t0(objT2);
            } else {
                uu5Var2 = uu5Var;
            }
            bn1.a(sr9VarJ, (gt5) objT2, uu5Var2, 0);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new iuf(this, hqcVar, sr9Var, z, gufVar, ut5Var, vt5Var, f, f2, i, (byte) 1);
        }
    }
}
