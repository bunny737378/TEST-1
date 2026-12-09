package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class r4c {
    public static final sh3 a = new sh3(0.3f, 0.0f, 0.8f, 0.15f);
    public static final sh3 b = new sh3(0.2f, 0.0f, 0.0f, 1.0f);

    /* JADX WARN: Code duplicated, block: B:108:0x022d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0258  */
    /* JADX WARN: Code duplicated, block: B:113:0x026a  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01da  */
    /* JADX WARN: Code duplicated, block: B:86:0x01dc  */
    public static final void a(sr9 sr9Var, long j, float f, long j2, int i, float f2, uu5 uu5Var, final int i2, final int i3) {
        sr9 sr9Var2;
        int i4;
        long j3;
        float f3;
        long j4;
        int i5;
        boolean z;
        final sr9 sr9Var3;
        final long j5;
        final float f4;
        final long j6;
        final int i6;
        final float f5;
        f0d f0dVarW;
        sr9 sr9Var4;
        long jE;
        final float f6;
        final int i7;
        final gdg gdgVar;
        final m07 m07VarF;
        final m07 m07VarF2;
        final m07 m07VarF3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zG;
        Object objT;
        final long j7;
        final float f7;
        final long j8;
        int i8;
        uu5Var.k0(333154241);
        int i9 = i3 & 1;
        if (i9 != 0) {
            i4 = i2 | 6;
            sr9Var2 = sr9Var;
        } else if ((i2 & 6) == 0) {
            sr9Var2 = sr9Var;
            i4 = (uu5Var.g(sr9Var2) ? 4 : 2) | i2;
        } else {
            sr9Var2 = sr9Var;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            j3 = j;
            i4 |= ((i3 & 2) == 0 && uu5Var.f(j3)) ? 32 : 16;
        } else {
            j3 = j;
        }
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & 384) == 0) {
                f3 = f;
                i4 |= uu5Var.d(f3) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                j4 = j2;
                if ((i3 & 8) == 0 || !uu5Var.f(j4)) {
                    i8 = 1024;
                } else {
                    i8 = 2048;
                }
                i4 |= i8;
            } else {
                j4 = j2;
            }
            i5 = i4 | 221184;
            if ((74899 & i5) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i5 & 1, z)) {
                uu5Var.d0();
                if ((i2 & 1) != 0 || uu5Var.D()) {
                    if (i9 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i3 & 2) != 0) {
                        jE = dn2.e(25, uu5Var);
                        i5 &= -113;
                    } else {
                        jE = j3;
                    }
                    if (i10 != 0) {
                        f3 = 4.0f;
                    }
                    if ((i3 & 8) != 0) {
                        i5 &= -7169;
                        j4 = 0;
                    }
                    f6 = 4.0f;
                    j3 = jE;
                    i7 = 1;
                    sr9Var2 = sr9Var4;
                } else {
                    uu5Var.b0();
                    if ((i3 & 2) != 0) {
                        i5 &= -113;
                    }
                    if ((i3 & 8) != 0) {
                        i5 &= -7169;
                    }
                    i7 = i;
                    f6 = f2;
                }
                uu5Var.s();
                gdgVar = new gdg(((w04) uu5Var.k(x13.e)).y0(f3), 0.0f, i7, 0, null, 26);
                o07 o07VarK0 = s06.k0(1, uu5Var, null);
                m07VarF = s06.f(o07VarK0, 0.0f, 1080.0f, ayc.I(ayc.o0(6000, 0, ol4.d, 2), null, 6), uu5Var, 4536, 8);
                x5a x5aVar = new x5a((byte) 25);
                ae7 ae7Var = new ae7();
                x5aVar.j(ae7Var);
                m07VarF2 = s06.f(o07VarK0, 0.0f, 360.0f, ayc.I(new be7(ae7Var), null, 6), uu5Var, 4536, 8);
                ae7 ae7Var2 = new ae7();
                ae7Var2.a = (short) 6000;
                ae7Var2.a(Float.valueOf(0.87f), 3000).b = b;
                ae7Var2.a(Float.valueOf(0.1f), 6000);
                m07VarF3 = s06.f(o07VarK0, 0.1f, 0.87f, ayc.I(new be7(ae7Var2), null, 6), uu5Var, 4536, 8);
                sr9 sr9VarP = ttf.p(a8e.b(sr9Var2, true, new x5a((byte) 26)), 40.0f);
                boolean zG2 = uu5Var.g(m07VarF3);
                sr9 sr9Var5 = sr9Var2;
                if ((i5 & 57344) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z5 = zG2 | z2;
                if ((458752 & i5) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z6 = z5 | z3;
                if ((i5 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zG = z6 | z4 | uu5Var.g(m07VarF) | uu5Var.g(m07VarF2) | ((((i5 & 7168) ^ 3072) <= 2048 && uu5Var.f(j4)) || (i5 & 3072) == 2048) | uu5Var.i(gdgVar) | ((((i5 & 112) ^ 48) <= 32 && uu5Var.f(j3)) || (i5 & 48) == 32);
                objT = uu5Var.T();
                if (!zG || objT == a13.a) {
                    j7 = j3;
                    f7 = f3;
                    j8 = j4;
                    objT = new gt5() { // from class: h4c
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            long j9 = j8;
                            gdg gdgVar2 = gdgVar;
                            long j10 = j7;
                            ph4 ph4Var = (ph4) obj;
                            float fFloatValue = ((Number) m07VarF3.v.getValue()).floatValue() * 360.0f;
                            boolean z7 = i7;
                            float f8 = f6;
                            if (z7 && Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) <= Float.intBitsToFloat((int) (ph4Var.i() >> 32))) {
                                f8 += f7;
                            }
                            float fK0 = (f8 / ((float) (((double) ph4Var.k0(Float.intBitsToFloat((int) (ph4Var.i() >> 32)))) * 3.141592653589793d))) * 360.0f;
                            float fFloatValue2 = ((Number) m07VarF2.v.getValue()).floatValue() + ((Number) m07VarF.v.getValue()).floatValue();
                            long jQ0 = ph4Var.Q0();
                            ai2 ai2VarE0 = ph4Var.E0();
                            long jO = ai2VarE0.O();
                            ai2VarE0.H().j();
                            try {
                                ((p26) ai2VarE0.t).z(fFloatValue2, jQ0);
                                r4c.e(ph4Var, Math.min(fFloatValue, fK0) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fK0) * 2.0f), j9, gdgVar2);
                                r4c.e(ph4Var, 0.0f, fFloatValue, j10, gdgVar2);
                                return woi.a;
                            } finally {
                                lra.v(ai2VarE0, jO);
                            }
                        }
                    };
                    uu5Var.t0(objT);
                } else {
                    j7 = j3;
                    f7 = f3;
                    j8 = j4;
                }
                bn1.a(sr9VarP, (gt5) objT, uu5Var, 0);
                sr9Var3 = sr9Var5;
                i6 = i7;
                f5 = f6;
                f4 = f7;
                j6 = j8;
                j5 = j7;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                j5 = j3;
                f4 = f3;
                j6 = j4;
                i6 = i;
                f5 = f2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: l4c
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i2 | 1);
                        sr9 sr9Var6 = sr9Var3;
                        long j9 = j5;
                        float f8 = f4;
                        long j10 = j6;
                        boolean z7 = i6;
                        float f9 = f5;
                        r4c.a(sr9Var6, j9, f8, j10, z7 ? 1 : 0, f9, (uu5) obj, iK, i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 384;
        f3 = f;
        if ((i2 & 3072) == 0) {
            j4 = j2;
            if ((i3 & 8) == 0) {
                i8 = 1024;
            } else {
                i8 = 1024;
            }
            i4 |= i8;
        } else {
            j4 = j2;
        }
        i5 = i4 | 221184;
        if ((74899 & i5) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i5 & 1, z)) {
            uu5Var.d0();
            if ((i2 & 1) != 0) {
                if (i9 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if ((i3 & 2) != 0) {
                    jE = dn2.e(25, uu5Var);
                    i5 &= -113;
                } else {
                    jE = j3;
                }
                if (i10 != 0) {
                    f3 = 4.0f;
                }
                if ((i3 & 8) != 0) {
                    i5 &= -7169;
                    j4 = 0;
                }
                f6 = 4.0f;
                j3 = jE;
                i7 = 1;
                sr9Var2 = sr9Var4;
            } else {
                if (i9 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if ((i3 & 2) != 0) {
                    jE = dn2.e(25, uu5Var);
                    i5 &= -113;
                } else {
                    jE = j3;
                }
                if (i10 != 0) {
                    f3 = 4.0f;
                }
                if ((i3 & 8) != 0) {
                    i5 &= -7169;
                    j4 = 0;
                }
                f6 = 4.0f;
                j3 = jE;
                i7 = 1;
                sr9Var2 = sr9Var4;
            }
            uu5Var.s();
            gdgVar = new gdg(((w04) uu5Var.k(x13.e)).y0(f3), 0.0f, i7, 0, null, 26);
            o07 o07VarK1 = s06.k0(1, uu5Var, null);
            m07VarF = s06.f(o07VarK1, 0.0f, 1080.0f, ayc.I(ayc.o0(6000, 0, ol4.d, 2), null, 6), uu5Var, 4536, 8);
            x5a x5aVar2 = new x5a((byte) 25);
            ae7 ae7Var3 = new ae7();
            x5aVar2.j(ae7Var3);
            m07VarF2 = s06.f(o07VarK1, 0.0f, 360.0f, ayc.I(new be7(ae7Var3), null, 6), uu5Var, 4536, 8);
            ae7 ae7Var4 = new ae7();
            ae7Var4.a = (short) 6000;
            ae7Var4.a(Float.valueOf(0.87f), 3000).b = b;
            ae7Var4.a(Float.valueOf(0.1f), 6000);
            m07VarF3 = s06.f(o07VarK1, 0.1f, 0.87f, ayc.I(new be7(ae7Var4), null, 6), uu5Var, 4536, 8);
            sr9 sr9VarP2 = ttf.p(a8e.b(sr9Var2, true, new x5a((byte) 26)), 40.0f);
            boolean zG3 = uu5Var.g(m07VarF3);
            sr9 sr9Var6 = sr9Var2;
            if ((i5 & 57344) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z7 = zG3 | z2;
            if ((458752 & i5) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z8 = z7 | z3;
            if ((i5 & 896) == 256) {
                z4 = true;
            } else {
                z4 = false;
            }
            zG = z8 | z4 | uu5Var.g(m07VarF) | uu5Var.g(m07VarF2) | ((((i5 & 7168) ^ 3072) <= 2048 && uu5Var.f(j4)) || (i5 & 3072) == 2048) | uu5Var.i(gdgVar) | ((((i5 & 112) ^ 48) <= 32 && uu5Var.f(j3)) || (i5 & 48) == 32);
            objT = uu5Var.T();
            if (zG) {
                j7 = j3;
                f7 = f3;
                j8 = j4;
                objT = new gt5() { // from class: h4c
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        long j9 = j8;
                        gdg gdgVar2 = gdgVar;
                        long j10 = j7;
                        ph4 ph4Var = (ph4) obj;
                        float fFloatValue = ((Number) m07VarF3.v.getValue()).floatValue() * 360.0f;
                        boolean z9 = i7;
                        float f8 = f6;
                        if (z9 && Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) <= Float.intBitsToFloat((int) (ph4Var.i() >> 32))) {
                            f8 += f7;
                        }
                        float fK0 = (f8 / ((float) (((double) ph4Var.k0(Float.intBitsToFloat((int) (ph4Var.i() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fFloatValue2 = ((Number) m07VarF2.v.getValue()).floatValue() + ((Number) m07VarF.v.getValue()).floatValue();
                        long jQ0 = ph4Var.Q0();
                        ai2 ai2VarE0 = ph4Var.E0();
                        long jO = ai2VarE0.O();
                        ai2VarE0.H().j();
                        try {
                            ((p26) ai2VarE0.t).z(fFloatValue2, jQ0);
                            r4c.e(ph4Var, Math.min(fFloatValue, fK0) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fK0) * 2.0f), j9, gdgVar2);
                            r4c.e(ph4Var, 0.0f, fFloatValue, j10, gdgVar2);
                            return woi.a;
                        } finally {
                            lra.v(ai2VarE0, jO);
                        }
                    }
                };
                uu5Var.t0(objT);
            } else {
                j7 = j3;
                f7 = f3;
                j8 = j4;
                objT = new gt5() { // from class: h4c
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        long j9 = j8;
                        gdg gdgVar2 = gdgVar;
                        long j10 = j7;
                        ph4 ph4Var = (ph4) obj;
                        float fFloatValue = ((Number) m07VarF3.v.getValue()).floatValue() * 360.0f;
                        boolean z9 = i7;
                        float f8 = f6;
                        if (z9 && Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) <= Float.intBitsToFloat((int) (ph4Var.i() >> 32))) {
                            f8 += f7;
                        }
                        float fK0 = (f8 / ((float) (((double) ph4Var.k0(Float.intBitsToFloat((int) (ph4Var.i() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fFloatValue2 = ((Number) m07VarF2.v.getValue()).floatValue() + ((Number) m07VarF.v.getValue()).floatValue();
                        long jQ0 = ph4Var.Q0();
                        ai2 ai2VarE0 = ph4Var.E0();
                        long jO = ai2VarE0.O();
                        ai2VarE0.H().j();
                        try {
                            ((p26) ai2VarE0.t).z(fFloatValue2, jQ0);
                            r4c.e(ph4Var, Math.min(fFloatValue, fK0) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fK0) * 2.0f), j9, gdgVar2);
                            r4c.e(ph4Var, 0.0f, fFloatValue, j10, gdgVar2);
                            return woi.a;
                        } finally {
                            lra.v(ai2VarE0, jO);
                        }
                    }
                };
                uu5Var.t0(objT);
            }
            bn1.a(sr9VarP2, (gt5) objT, uu5Var, 0);
            sr9Var3 = sr9Var6;
            i6 = i7;
            f5 = f6;
            f4 = f7;
            j6 = j8;
            j5 = j7;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            j5 = j3;
            f4 = f3;
            j6 = j4;
            i6 = i;
            f5 = f2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: l4c
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i2 | 1);
                    sr9 sr9Var7 = sr9Var3;
                    long j9 = j5;
                    float f8 = f4;
                    long j10 = j6;
                    boolean z9 = i6;
                    float f9 = f5;
                    r4c.a(sr9Var7, j9, f8, j10, z9 ? 1 : 0, f9, (uu5) obj, iK, i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void b(final et5 et5Var, final sr9 sr9Var, long j, final float f, long j2, int i, float f2, uu5 uu5Var, final int i2) {
        final long j3;
        final long j4;
        final int i3;
        final float f3;
        long jE;
        long jE2;
        int i4;
        float f4;
        int i5;
        final long j5;
        final long j6;
        uu5Var.k0(-1798883595);
        byte b2 = 2;
        int i6 = i2 | (uu5Var.i(et5Var) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i6 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        int i7 = i6 | 1777792;
        byte b3 = 1;
        if (uu5Var.Y(i7 & 1, (599187 & i7) != 599186)) {
            uu5Var.d0();
            if ((i2 & 1) == 0 || uu5Var.D()) {
                jE = dn2.e(25, uu5Var);
                jE2 = dn2.e(31, uu5Var);
                i4 = i7 & (-58241);
                f4 = 4.0f;
                i5 = 1;
            } else {
                uu5Var.b0();
                i4 = i7 & (-58241);
                jE = j;
                jE2 = j2;
                i5 = i;
                f4 = f2;
            }
            uu5Var.s();
            boolean z = (i4 & 14) == 4;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z || objT == obj) {
                objT = new c4c(et5Var, b2);
                uu5Var.t0(objT);
            }
            final et5 et5Var2 = (et5) objT;
            final int i8 = i5;
            final gdg gdgVar = new gdg(((w04) uu5Var.k(x13.e)).y0(f), 0.0f, i8, 0, null, 26);
            boolean zG = uu5Var.g(et5Var2);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                objT2 = new i4c(et5Var2, b3);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarP = ttf.p(a8e.b(sr9Var, true, (gt5) objT2), 40.0f);
            boolean zG2 = uu5Var.g(et5Var2) | uu5Var.f(jE2) | uu5Var.i(gdgVar) | uu5Var.f(jE);
            Object objT3 = uu5Var.T();
            if (zG2 || objT3 == obj) {
                j5 = jE;
                j6 = jE2;
                final float f5 = f4;
                Object obj2 = new gt5() { // from class: o4c
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        ph4 ph4Var = (ph4) obj3;
                        float fFloatValue = ((Number) et5Var2.b()).floatValue() * 360.0f;
                        boolean z2 = i8;
                        float f6 = f5;
                        if (z2 && Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) <= Float.intBitsToFloat((int) (ph4Var.i() >> 32))) {
                            f6 += f;
                        }
                        float fK0 = (f6 / ((float) (((double) ph4Var.k0(Float.intBitsToFloat((int) (ph4Var.i() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fMin = Math.min(fFloatValue, fK0) + 270.0f + fFloatValue;
                        float fMin2 = (360.0f - fFloatValue) - (Math.min(fFloatValue, fK0) * 2.0f);
                        long j7 = j6;
                        gdg gdgVar2 = gdgVar;
                        r4c.e(ph4Var, fMin, fMin2, j7, gdgVar2);
                        r4c.e(ph4Var, 270.0f, fFloatValue, j5, gdgVar2);
                        return woi.a;
                    }
                };
                i8 = i8;
                uu5Var.t0(obj2);
                objT3 = obj2;
            } else {
                j5 = jE;
                j6 = jE2;
            }
            bn1.a(sr9VarP, (gt5) objT3, uu5Var, 0);
            f3 = f4;
            i3 = i8;
            j4 = j6;
            j3 = j5;
        } else {
            uu5Var.b0();
            j3 = j;
            j4 = j2;
            i3 = i;
            f3 = f2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: p4c
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(i2 | 1);
                    et5 et5Var3 = et5Var;
                    sr9 sr9Var2 = sr9Var;
                    long j7 = j3;
                    float f6 = f;
                    long j8 = j4;
                    boolean z2 = i3;
                    float f7 = f3;
                    r4c.b(et5Var3, sr9Var2, j7, f6, j8, z2 ? 1 : 0, f7, (uu5) obj3, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0124 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:103:0x0126  */
    /* JADX WARN: Code duplicated, block: B:108:0x0140  */
    /* JADX WARN: Code duplicated, block: B:109:0x0142  */
    /* JADX WARN: Code duplicated, block: B:113:0x014b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0169  */
    /* JADX WARN: Code duplicated, block: B:120:0x0186  */
    /* JADX WARN: Code duplicated, block: B:121:0x0188  */
    /* JADX WARN: Code duplicated, block: B:124:0x0190  */
    /* JADX WARN: Code duplicated, block: B:125:0x0192  */
    /* JADX WARN: Code duplicated, block: B:154:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:156:0x020e  */
    /* JADX WARN: Code duplicated, block: B:159:0x021d  */
    /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x0101  */
    /* JADX WARN: Code duplicated, block: B:90:0x0107  */
    /* JADX WARN: Code duplicated, block: B:92:0x010d  */
    /* JADX WARN: Code duplicated, block: B:98:0x011a  */
    /* JADX WARN: Code duplicated, block: B:99:0x011c  */
    public static final void c(final et5 et5Var, final sr9 sr9Var, long j, long j2, int i, float f, gt5 gt5Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        final long jE;
        long jE2;
        final int i5;
        int i6;
        gt5 gt5Var2;
        byte b2;
        boolean z;
        final long j3;
        final long j4;
        final int i7;
        final gt5 gt5Var3;
        final float f2;
        f0d f0dVarW;
        int i8;
        final int i9;
        final float f3;
        boolean z2;
        boolean z3;
        Object objT;
        boolean z4;
        Object objT2;
        final et5 et5Var2;
        boolean zG;
        Object objT3;
        boolean z5;
        boolean z6;
        boolean zG2;
        Object objT4;
        final long j5;
        final long j6;
        final gt5 gt5Var4;
        int i10;
        uu5Var.k0(-339970038);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.i(et5Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            jE = j;
            i4 |= ((i3 & 4) == 0 && uu5Var.f(jE)) ? 256 : 128;
        } else {
            jE = j;
        }
        if ((i2 & 3072) == 0) {
            jE2 = j2;
            i4 |= ((i3 & 8) == 0 && uu5Var.f(jE2)) ? 2048 : 1024;
        } else {
            jE2 = j2;
        }
        int i11 = i3 & 16;
        if (i11 == 0) {
            if ((i2 & 24576) == 0) {
                i5 = i;
                i4 |= uu5Var.e(i5) ? 16384 : 8192;
            }
            i6 = i4 | 196608;
            if ((i2 & 1572864) == 0) {
                gt5Var2 = gt5Var;
                if ((i3 & 64) == 0 || !uu5Var.i(gt5Var2)) {
                    i10 = 524288;
                } else {
                    i10 = 1048576;
                }
                i6 |= i10;
            } else {
                gt5Var2 = gt5Var;
            }
            b2 = 1;
            if ((i6 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i6 & 1, z)) {
                uu5Var.d0();
                i8 = i2 & 1;
                Object obj = a13.a;
                if (i8 != 0 || uu5Var.D()) {
                    if ((i3 & 4) != 0) {
                        jE = dn2.e(25, uu5Var);
                        i6 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        jE2 = dn2.e(31, uu5Var);
                        i6 &= -7169;
                    }
                    if (i11 != 0) {
                        i5 = 1;
                    }
                    if ((i3 & 64) != 0) {
                        boolean z7 = (((i6 & 896) ^ 384) <= 256 && uu5Var.f(jE)) || (i6 & 384) == 256;
                        if ((i6 & 57344) == 16384) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = z7 | z2;
                        objT = uu5Var.T();
                        if (z3 || objT == obj) {
                            objT = new gt5() { // from class: q4c
                                @Override // defpackage.gt5
                                public final Object j(Object obj2) {
                                    ph4 ph4Var = (ph4) obj2;
                                    float fMin = Math.min(ph4Var.y0(4.0f), Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)));
                                    float fY0 = ph4Var.y0(6.0f);
                                    float fIntBitsToFloat = (Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) - fMin) / 2.0f;
                                    float f4 = fIntBitsToFloat > fY0 ? fY0 : fIntBitsToFloat;
                                    eh7 layoutDirection = ph4Var.getLayoutDirection();
                                    eh7 eh7Var = eh7.t;
                                    long j7 = jE;
                                    int i12 = i5;
                                    if (layoutDirection == eh7Var) {
                                        long jQ0 = ph4Var.Q0();
                                        ai2 ai2VarE0 = ph4Var.E0();
                                        long jO = ai2VarE0.O();
                                        ai2VarE0.H().j();
                                        try {
                                            ((p26) ai2VarE0.t).A(-1.0f, 1.0f, jQ0);
                                            tl8.l(ph4Var, i12, j7, fMin, f4);
                                        } finally {
                                            lra.v(ai2VarE0, jO);
                                        }
                                    } else {
                                        tl8.l(ph4Var, i12, j7, fMin, f4);
                                    }
                                    return woi.a;
                                }
                            };
                            uu5Var.t0(objT);
                        }
                        i6 &= -3670017;
                        gt5Var2 = (gt5) objT;
                    }
                    i9 = i5;
                    f3 = 4.0f;
                } else {
                    uu5Var.b0();
                    if ((i3 & 4) != 0) {
                        i6 &= -897;
                    }
                    if ((i3 & 8) != 0) {
                        i6 &= -7169;
                    }
                    if ((i3 & 64) != 0) {
                        i6 &= -3670017;
                    }
                    f3 = f;
                    i9 = i5;
                }
                uu5Var.s();
                if ((i6 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objT2 = uu5Var.T();
                if (z4 || objT2 == obj) {
                    objT2 = new c4c(et5Var, b2);
                    uu5Var.t0(objT2);
                }
                et5Var2 = (et5) objT2;
                sr9 sr9VarK = sr9Var.K(m5.a());
                zG = uu5Var.g(et5Var2);
                objT3 = uu5Var.T();
                if (zG || objT3 == obj) {
                    objT3 = new i4c(et5Var2, (byte) 0);
                    uu5Var.t0(objT3);
                }
                sr9 sr9VarQ = ttf.q(a8e.b(sr9VarK, true, (gt5) objT3), 240.0f, 4.0f);
                if ((i6 & 57344) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if ((458752 & i6) == 131072) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zG2 = z5 | z6 | uu5Var.g(et5Var2) | ((((i6 & 7168) ^ 3072) <= 2048 && uu5Var.f(jE2)) || (i6 & 3072) == 2048) | ((((i6 & 896) ^ 384) <= 256 && uu5Var.f(jE)) || (i6 & 384) == 256) | ((((3670016 & i6) ^ 1572864) <= 1048576 && uu5Var.g(gt5Var2)) || (i6 & 1572864) == 1048576);
                objT4 = uu5Var.T();
                if (!zG2 || objT4 == obj) {
                    j5 = jE;
                    j6 = jE2;
                    gt5Var4 = gt5Var2;
                    objT4 = new gt5() { // from class: j4c
                        @Override // defpackage.gt5
                        public final Object j(Object obj2) {
                            ph4 ph4Var = (ph4) obj2;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                            boolean z8 = i9;
                            float fK0 = f3;
                            if (z8 && Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) <= Float.intBitsToFloat((int) (ph4Var.i() >> 32))) {
                                fK0 += ph4Var.k0(fIntBitsToFloat);
                            }
                            float fK1 = fK0 / ph4Var.k0(Float.intBitsToFloat((int) (ph4Var.i() >> 32)));
                            float fFloatValue = ((Number) et5Var2.b()).floatValue();
                            float fMin = Math.min(fFloatValue, fK1) + fFloatValue;
                            if (fMin <= 1.0f) {
                                r4c.f(ph4Var, fMin, 1.0f, j6, fIntBitsToFloat, z8 ? 1 : 0);
                            }
                            r4c.f(ph4Var, 0.0f, fFloatValue, j5, fIntBitsToFloat, z8 ? 1 : 0);
                            gt5Var4.j(ph4Var);
                            return woi.a;
                        }
                    };
                    uu5Var.t0(objT4);
                } else {
                    j5 = jE;
                    j6 = jE2;
                    gt5Var4 = gt5Var2;
                }
                bn1.a(sr9VarQ, (gt5) objT4, uu5Var, 0);
                i7 = i9;
                f2 = f3;
                j4 = j6;
                j3 = j5;
                gt5Var3 = gt5Var4;
            } else {
                uu5Var.b0();
                j3 = jE;
                j4 = jE2;
                i7 = i5;
                gt5Var3 = gt5Var2;
                f2 = f;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: k4c
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iK = nal.K(i2 | 1);
                        et5 et5Var3 = et5Var;
                        sr9 sr9Var2 = sr9Var;
                        long j7 = j3;
                        long j8 = j4;
                        boolean z8 = i7;
                        float f4 = f2;
                        gt5 gt5Var5 = gt5Var3;
                        r4c.c(et5Var3, sr9Var2, j7, j8, z8 ? 1 : 0, f4, gt5Var5, (uu5) obj2, iK, i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 24576;
        i5 = i;
        i6 = i4 | 196608;
        if ((i2 & 1572864) == 0) {
            gt5Var2 = gt5Var;
            if ((i3 & 64) == 0) {
                i10 = 524288;
            } else {
                i10 = 524288;
            }
            i6 |= i10;
        } else {
            gt5Var2 = gt5Var;
        }
        b2 = 1;
        if ((i6 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i6 & 1, z)) {
            uu5Var.d0();
            i8 = i2 & 1;
            Object obj2 = a13.a;
            if (i8 != 0) {
                if ((i3 & 4) != 0) {
                    jE = dn2.e(25, uu5Var);
                    i6 &= -897;
                }
                if ((i3 & 8) != 0) {
                    jE2 = dn2.e(31, uu5Var);
                    i6 &= -7169;
                }
                if (i11 != 0) {
                    i5 = 1;
                }
                if ((i3 & 64) != 0) {
                    if (((i6 & 896) ^ 384) <= 256) {
                    }
                    if ((i6 & 57344) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z7 | z2;
                    objT = uu5Var.T();
                    if (z3) {
                        objT = new gt5() { // from class: q4c
                            @Override // defpackage.gt5
                            public final Object j(Object obj3) {
                                ph4 ph4Var = (ph4) obj3;
                                float fMin = Math.min(ph4Var.y0(4.0f), Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)));
                                float fY0 = ph4Var.y0(6.0f);
                                float fIntBitsToFloat = (Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) - fMin) / 2.0f;
                                float f4 = fIntBitsToFloat > fY0 ? fY0 : fIntBitsToFloat;
                                eh7 layoutDirection = ph4Var.getLayoutDirection();
                                eh7 eh7Var = eh7.t;
                                long j7 = jE;
                                int i12 = i5;
                                if (layoutDirection == eh7Var) {
                                    long jQ0 = ph4Var.Q0();
                                    ai2 ai2VarE0 = ph4Var.E0();
                                    long jO = ai2VarE0.O();
                                    ai2VarE0.H().j();
                                    try {
                                        ((p26) ai2VarE0.t).A(-1.0f, 1.0f, jQ0);
                                        tl8.l(ph4Var, i12, j7, fMin, f4);
                                    } finally {
                                        lra.v(ai2VarE0, jO);
                                    }
                                } else {
                                    tl8.l(ph4Var, i12, j7, fMin, f4);
                                }
                                return woi.a;
                            }
                        };
                        uu5Var.t0(objT);
                    } else {
                        objT = new gt5() { // from class: q4c
                            @Override // defpackage.gt5
                            public final Object j(Object obj3) {
                                ph4 ph4Var = (ph4) obj3;
                                float fMin = Math.min(ph4Var.y0(4.0f), Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)));
                                float fY0 = ph4Var.y0(6.0f);
                                float fIntBitsToFloat = (Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) - fMin) / 2.0f;
                                float f4 = fIntBitsToFloat > fY0 ? fY0 : fIntBitsToFloat;
                                eh7 layoutDirection = ph4Var.getLayoutDirection();
                                eh7 eh7Var = eh7.t;
                                long j7 = jE;
                                int i12 = i5;
                                if (layoutDirection == eh7Var) {
                                    long jQ0 = ph4Var.Q0();
                                    ai2 ai2VarE0 = ph4Var.E0();
                                    long jO = ai2VarE0.O();
                                    ai2VarE0.H().j();
                                    try {
                                        ((p26) ai2VarE0.t).A(-1.0f, 1.0f, jQ0);
                                        tl8.l(ph4Var, i12, j7, fMin, f4);
                                    } finally {
                                        lra.v(ai2VarE0, jO);
                                    }
                                } else {
                                    tl8.l(ph4Var, i12, j7, fMin, f4);
                                }
                                return woi.a;
                            }
                        };
                        uu5Var.t0(objT);
                    }
                    i6 &= -3670017;
                    gt5Var2 = (gt5) objT;
                }
                i9 = i5;
                f3 = 4.0f;
            } else {
                if ((i3 & 4) != 0) {
                    jE = dn2.e(25, uu5Var);
                    i6 &= -897;
                }
                if ((i3 & 8) != 0) {
                    jE2 = dn2.e(31, uu5Var);
                    i6 &= -7169;
                }
                if (i11 != 0) {
                    i5 = 1;
                }
                if ((i3 & 64) != 0) {
                    if (((i6 & 896) ^ 384) <= 256) {
                    }
                    if ((i6 & 57344) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = z7 | z2;
                    objT = uu5Var.T();
                    if (z3) {
                        objT = new gt5() { // from class: q4c
                            @Override // defpackage.gt5
                            public final Object j(Object obj3) {
                                ph4 ph4Var = (ph4) obj3;
                                float fMin = Math.min(ph4Var.y0(4.0f), Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)));
                                float fY0 = ph4Var.y0(6.0f);
                                float fIntBitsToFloat = (Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) - fMin) / 2.0f;
                                float f4 = fIntBitsToFloat > fY0 ? fY0 : fIntBitsToFloat;
                                eh7 layoutDirection = ph4Var.getLayoutDirection();
                                eh7 eh7Var = eh7.t;
                                long j7 = jE;
                                int i12 = i5;
                                if (layoutDirection == eh7Var) {
                                    long jQ0 = ph4Var.Q0();
                                    ai2 ai2VarE0 = ph4Var.E0();
                                    long jO = ai2VarE0.O();
                                    ai2VarE0.H().j();
                                    try {
                                        ((p26) ai2VarE0.t).A(-1.0f, 1.0f, jQ0);
                                        tl8.l(ph4Var, i12, j7, fMin, f4);
                                    } finally {
                                        lra.v(ai2VarE0, jO);
                                    }
                                } else {
                                    tl8.l(ph4Var, i12, j7, fMin, f4);
                                }
                                return woi.a;
                            }
                        };
                        uu5Var.t0(objT);
                    } else {
                        objT = new gt5() { // from class: q4c
                            @Override // defpackage.gt5
                            public final Object j(Object obj3) {
                                ph4 ph4Var = (ph4) obj3;
                                float fMin = Math.min(ph4Var.y0(4.0f), Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)));
                                float fY0 = ph4Var.y0(6.0f);
                                float fIntBitsToFloat = (Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) - fMin) / 2.0f;
                                float f4 = fIntBitsToFloat > fY0 ? fY0 : fIntBitsToFloat;
                                eh7 layoutDirection = ph4Var.getLayoutDirection();
                                eh7 eh7Var = eh7.t;
                                long j7 = jE;
                                int i12 = i5;
                                if (layoutDirection == eh7Var) {
                                    long jQ0 = ph4Var.Q0();
                                    ai2 ai2VarE0 = ph4Var.E0();
                                    long jO = ai2VarE0.O();
                                    ai2VarE0.H().j();
                                    try {
                                        ((p26) ai2VarE0.t).A(-1.0f, 1.0f, jQ0);
                                        tl8.l(ph4Var, i12, j7, fMin, f4);
                                    } finally {
                                        lra.v(ai2VarE0, jO);
                                    }
                                } else {
                                    tl8.l(ph4Var, i12, j7, fMin, f4);
                                }
                                return woi.a;
                            }
                        };
                        uu5Var.t0(objT);
                    }
                    i6 &= -3670017;
                    gt5Var2 = (gt5) objT;
                }
                i9 = i5;
                f3 = 4.0f;
            }
            uu5Var.s();
            if ((i6 & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            objT2 = uu5Var.T();
            if (z4) {
                objT2 = new c4c(et5Var, b2);
                uu5Var.t0(objT2);
            } else {
                objT2 = new c4c(et5Var, b2);
                uu5Var.t0(objT2);
            }
            et5Var2 = (et5) objT2;
            sr9 sr9VarK2 = sr9Var.K(m5.a());
            zG = uu5Var.g(et5Var2);
            objT3 = uu5Var.T();
            if (zG) {
                objT3 = new i4c(et5Var2, (byte) 0);
                uu5Var.t0(objT3);
            } else {
                objT3 = new i4c(et5Var2, (byte) 0);
                uu5Var.t0(objT3);
            }
            sr9 sr9VarQ2 = ttf.q(a8e.b(sr9VarK2, true, (gt5) objT3), 240.0f, 4.0f);
            if ((i6 & 57344) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            if ((458752 & i6) == 131072) {
                z6 = true;
            } else {
                z6 = false;
            }
            zG2 = z5 | z6 | uu5Var.g(et5Var2) | ((((i6 & 7168) ^ 3072) <= 2048 && uu5Var.f(jE2)) || (i6 & 3072) == 2048) | ((((i6 & 896) ^ 384) <= 256 && uu5Var.f(jE)) || (i6 & 384) == 256) | ((((3670016 & i6) ^ 1572864) <= 1048576 && uu5Var.g(gt5Var2)) || (i6 & 1572864) == 1048576);
            objT4 = uu5Var.T();
            if (zG2) {
                j5 = jE;
                j6 = jE2;
                gt5Var4 = gt5Var2;
                objT4 = new gt5() { // from class: j4c
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        ph4 ph4Var = (ph4) obj3;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                        boolean z8 = i9;
                        float fK0 = f3;
                        if (z8 && Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) <= Float.intBitsToFloat((int) (ph4Var.i() >> 32))) {
                            fK0 += ph4Var.k0(fIntBitsToFloat);
                        }
                        float fK1 = fK0 / ph4Var.k0(Float.intBitsToFloat((int) (ph4Var.i() >> 32)));
                        float fFloatValue = ((Number) et5Var2.b()).floatValue();
                        float fMin = Math.min(fFloatValue, fK1) + fFloatValue;
                        if (fMin <= 1.0f) {
                            r4c.f(ph4Var, fMin, 1.0f, j6, fIntBitsToFloat, z8 ? 1 : 0);
                        }
                        r4c.f(ph4Var, 0.0f, fFloatValue, j5, fIntBitsToFloat, z8 ? 1 : 0);
                        gt5Var4.j(ph4Var);
                        return woi.a;
                    }
                };
                uu5Var.t0(objT4);
            } else {
                j5 = jE;
                j6 = jE2;
                gt5Var4 = gt5Var2;
                objT4 = new gt5() { // from class: j4c
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        ph4 ph4Var = (ph4) obj3;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                        boolean z8 = i9;
                        float fK0 = f3;
                        if (z8 && Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) <= Float.intBitsToFloat((int) (ph4Var.i() >> 32))) {
                            fK0 += ph4Var.k0(fIntBitsToFloat);
                        }
                        float fK1 = fK0 / ph4Var.k0(Float.intBitsToFloat((int) (ph4Var.i() >> 32)));
                        float fFloatValue = ((Number) et5Var2.b()).floatValue();
                        float fMin = Math.min(fFloatValue, fK1) + fFloatValue;
                        if (fMin <= 1.0f) {
                            r4c.f(ph4Var, fMin, 1.0f, j6, fIntBitsToFloat, z8 ? 1 : 0);
                        }
                        r4c.f(ph4Var, 0.0f, fFloatValue, j5, fIntBitsToFloat, z8 ? 1 : 0);
                        gt5Var4.j(ph4Var);
                        return woi.a;
                    }
                };
                uu5Var.t0(objT4);
            }
            bn1.a(sr9VarQ2, (gt5) objT4, uu5Var, 0);
            i7 = i9;
            f2 = f3;
            j4 = j6;
            j3 = j5;
            gt5Var3 = gt5Var4;
        } else {
            uu5Var.b0();
            j3 = jE;
            j4 = jE2;
            i7 = i5;
            gt5Var3 = gt5Var2;
            f2 = f;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: k4c
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(i2 | 1);
                    et5 et5Var3 = et5Var;
                    sr9 sr9Var2 = sr9Var;
                    long j7 = j3;
                    long j8 = j4;
                    boolean z8 = i7;
                    float f4 = f2;
                    gt5 gt5Var5 = gt5Var3;
                    r4c.c(et5Var3, sr9Var2, j7, j8, z8 ? 1 : 0, f4, gt5Var5, (uu5) obj3, iK, i3);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:67:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:72:0x0201  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void d(final sr9 sr9Var, long j, long j2, int i, float f, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        long jE;
        long jE2;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        final int i7;
        final long j3;
        final long j4;
        final float f2;
        f0d f0dVarW;
        int i8;
        long j5;
        long j6;
        final int i9;
        final float f3;
        final long j7;
        long j8;
        final m07 m07VarF;
        final m07 m07VarF2;
        final m07 m07VarF3;
        final m07 m07VarF4;
        boolean zG;
        Object objT;
        final long j9;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        uu5Var.k0(567589233);
        if ((i2 & 6) == 0) {
            i4 = i2 | (uu5Var.g(sr9Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i3 & 2) == 0) {
            jE = j;
            int i10 = uu5Var.f(jE) ? 32 : 16;
            int i11 = i4 | i10;
            jE2 = j2;
            if ((i3 & 4) == 0 || !uu5Var.f(jE2)) {
                i5 = 128;
            } else {
                i5 = 256;
            }
            i6 = i11 | i5 | 27648;
            z = true;
            if ((i6 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i6 & 1, z2)) {
                uu5Var.d0();
                if ((i2 & 1) != 0 || uu5Var.D()) {
                    if ((i3 & 2) != 0) {
                        jE = dn2.e(25, uu5Var);
                        i6 &= -113;
                    }
                    if ((i3 & 4) != 0) {
                        jE2 = dn2.e(31, uu5Var);
                        i6 &= -897;
                    }
                    i8 = i6;
                    j5 = jE;
                    j6 = jE2;
                    i9 = 1;
                    f3 = 4.0f;
                } else {
                    uu5Var.b0();
                    if ((i3 & 2) != 0) {
                        i6 &= -113;
                    }
                    if ((i3 & 4) != 0) {
                        i6 &= -897;
                    }
                    i9 = i;
                    f3 = f;
                    i8 = i6;
                    j5 = jE;
                    j6 = jE2;
                }
                uu5Var.s();
                o07 o07VarK0 = s06.k0(1, uu5Var, null);
                ae7 ae7Var = new ae7();
                ae7Var.a = (short) 1750;
                zd7 zd7VarA = ae7Var.a(fValueOf2, 0);
                sh3 sh3Var = a;
                zd7VarA.b = sh3Var;
                ae7Var.a(fValueOf, 1000);
                j7 = j6;
                j8 = j5;
                m07VarF = s06.f(o07VarK0, 0.0f, 1.0f, ayc.I(new be7(ae7Var), null, 6), uu5Var, 4536, 8);
                ae7 ae7Var2 = new ae7();
                ae7Var2.a = (short) 1750;
                ae7Var2.a(fValueOf2, 250).b = sh3Var;
                ae7Var2.a(fValueOf, 1250);
                m07VarF2 = s06.f(o07VarK0, 0.0f, 1.0f, ayc.I(new be7(ae7Var2), null, 6), uu5Var, 4536, 8);
                ae7 ae7Var3 = new ae7();
                ae7Var3.a = (short) 1750;
                ae7Var3.a(fValueOf2, 650).b = sh3Var;
                ae7Var3.a(fValueOf, 1500);
                m07VarF3 = s06.f(o07VarK0, 0.0f, 1.0f, ayc.I(new be7(ae7Var3), null, 6), uu5Var, 4536, 8);
                ae7 ae7Var4 = new ae7();
                ae7Var4.a = (short) 1750;
                ae7Var4.a(fValueOf2, 900).b = sh3Var;
                ae7Var4.a(fValueOf, 1750);
                m07VarF4 = s06.f(o07VarK0, 0.0f, 1.0f, ayc.I(new be7(ae7Var4), null, 6), uu5Var, 4536, 8);
                sr9 sr9VarQ = ttf.q(a8e.b(sr9Var.K(m5.a()), true, new x5a((byte) 26)), 240.0f, 4.0f);
                boolean zG2 = uu5Var.g(m07VarF) | ((((i8 & 896) ^ 384) <= 256 && uu5Var.f(j7)) || (i8 & 384) == 256) | uu5Var.g(m07VarF2);
                if ((((i8 & 112) ^ 48) > 32 || !uu5Var.f(j8)) && (i8 & 48) != 32) {
                }
                zG = zG2 | z | uu5Var.g(m07VarF3) | uu5Var.g(m07VarF4);
                objT = uu5Var.T();
                if (!zG || objT == a13.a) {
                    j9 = j8;
                    Object obj = new gt5() { // from class: m4c
                        @Override // defpackage.gt5
                        public final Object j(Object obj2) {
                            long j10;
                            ph4 ph4Var = (ph4) obj2;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                            boolean z3 = i9;
                            float fK0 = f3;
                            if (z3 && Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) <= Float.intBitsToFloat((int) (ph4Var.i() >> 32))) {
                                fK0 += ph4Var.k0(fIntBitsToFloat);
                            }
                            float fK1 = fK0 / ph4Var.k0(Float.intBitsToFloat((int) (ph4Var.i() >> 32)));
                            m07 m07Var = m07VarF;
                            f4b f4bVar = m07Var.v;
                            f4b f4bVar2 = m07Var.v;
                            float fFloatValue = ((Number) f4bVar.getValue()).floatValue();
                            float f4 = 1.0f - fK1;
                            long j11 = j7;
                            if (fFloatValue < f4) {
                                r4c.f(ph4Var, ((Number) f4bVar2.getValue()).floatValue() > 0.0f ? ((Number) f4bVar2.getValue()).floatValue() + fK1 : 0.0f, 1.0f, j11, fIntBitsToFloat, z3 ? 1 : 0);
                            }
                            long j12 = j11;
                            float fFloatValue2 = ((Number) f4bVar2.getValue()).floatValue();
                            m07 m07Var2 = m07VarF2;
                            f4b f4bVar3 = m07Var2.v;
                            f4b f4bVar4 = m07Var2.v;
                            float fFloatValue3 = fFloatValue2 - ((Number) f4bVar3.getValue()).floatValue();
                            long j13 = j9;
                            if (fFloatValue3 > 0.0f) {
                                r4c.f(ph4Var, ((Number) f4bVar2.getValue()).floatValue(), ((Number) f4bVar4.getValue()).floatValue(), j13, fIntBitsToFloat, z3 ? 1 : 0);
                                j10 = j13;
                            } else {
                                j10 = j13;
                            }
                            float fFloatValue4 = ((Number) f4bVar4.getValue()).floatValue();
                            m07 m07Var3 = m07VarF3;
                            if (fFloatValue4 > fK1) {
                                r4c.f(ph4Var, ((Number) m07Var3.v.getValue()).floatValue() > 0.0f ? ((Number) m07Var3.v.getValue()).floatValue() + fK1 : 0.0f, ((Number) f4bVar4.getValue()).floatValue() < 1.0f ? ((Number) f4bVar4.getValue()).floatValue() - fK1 : 1.0f, j12, fIntBitsToFloat, z3 ? 1 : 0);
                                j12 = j12;
                            }
                            float fFloatValue5 = ((Number) m07Var3.v.getValue()).floatValue();
                            m07 m07Var4 = m07VarF4;
                            f4b f4bVar5 = m07Var4.v;
                            f4b f4bVar6 = m07Var4.v;
                            if (fFloatValue5 - ((Number) f4bVar5.getValue()).floatValue() > 0.0f) {
                                r4c.f(ph4Var, ((Number) m07Var3.v.getValue()).floatValue(), ((Number) f4bVar6.getValue()).floatValue(), j10, fIntBitsToFloat, z3 ? 1 : 0);
                                ph4Var = ph4Var;
                                fIntBitsToFloat = fIntBitsToFloat;
                            }
                            if (((Number) f4bVar6.getValue()).floatValue() > fK1) {
                                r4c.f(ph4Var, 0.0f, ((Number) f4bVar6.getValue()).floatValue() < 1.0f ? ((Number) f4bVar6.getValue()).floatValue() - fK1 : 1.0f, j12, fIntBitsToFloat, z3 ? 1 : 0);
                            }
                            return woi.a;
                        }
                    };
                    uu5Var.t0(obj);
                    objT = obj;
                } else {
                    j9 = j8;
                }
                bn1.a(sr9VarQ, (gt5) objT, uu5Var, 0);
                j4 = j7;
                i7 = i9;
                f2 = f3;
                j3 = j9;
            } else {
                uu5Var.b0();
                i7 = i;
                j3 = jE;
                j4 = jE2;
                f2 = f;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: n4c
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iK = nal.K(i2 | 1);
                        sr9 sr9Var2 = sr9Var;
                        long j10 = j3;
                        long j11 = j4;
                        boolean z3 = i7;
                        float f4 = f2;
                        r4c.d(sr9Var2, j10, j11, z3 ? 1 : 0, f4, (uu5) obj2, iK, i3);
                        return woi.a;
                    }
                };
            }
        }
        jE = j;
        int i12 = i4 | i10;
        jE2 = j2;
        if ((i3 & 4) == 0) {
            i5 = 128;
        } else {
            i5 = 128;
        }
        i6 = i12 | i5 | 27648;
        z = true;
        if ((i6 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var.Y(i6 & 1, z2)) {
            uu5Var.d0();
            if ((i2 & 1) != 0) {
                if ((i3 & 2) != 0) {
                    jE = dn2.e(25, uu5Var);
                    i6 &= -113;
                }
                if ((i3 & 4) != 0) {
                    jE2 = dn2.e(31, uu5Var);
                    i6 &= -897;
                }
                i8 = i6;
                j5 = jE;
                j6 = jE2;
                i9 = 1;
                f3 = 4.0f;
            } else {
                if ((i3 & 2) != 0) {
                    jE = dn2.e(25, uu5Var);
                    i6 &= -113;
                }
                if ((i3 & 4) != 0) {
                    jE2 = dn2.e(31, uu5Var);
                    i6 &= -897;
                }
                i8 = i6;
                j5 = jE;
                j6 = jE2;
                i9 = 1;
                f3 = 4.0f;
            }
            uu5Var.s();
            o07 o07VarK1 = s06.k0(1, uu5Var, null);
            ae7 ae7Var5 = new ae7();
            ae7Var5.a = (short) 1750;
            zd7 zd7VarA2 = ae7Var5.a(fValueOf2, 0);
            sh3 sh3Var2 = a;
            zd7VarA2.b = sh3Var2;
            ae7Var5.a(fValueOf, 1000);
            j7 = j6;
            j8 = j5;
            m07VarF = s06.f(o07VarK1, 0.0f, 1.0f, ayc.I(new be7(ae7Var5), null, 6), uu5Var, 4536, 8);
            ae7 ae7Var6 = new ae7();
            ae7Var6.a = (short) 1750;
            ae7Var6.a(fValueOf2, 250).b = sh3Var2;
            ae7Var6.a(fValueOf, 1250);
            m07VarF2 = s06.f(o07VarK1, 0.0f, 1.0f, ayc.I(new be7(ae7Var6), null, 6), uu5Var, 4536, 8);
            ae7 ae7Var7 = new ae7();
            ae7Var7.a = (short) 1750;
            ae7Var7.a(fValueOf2, 650).b = sh3Var2;
            ae7Var7.a(fValueOf, 1500);
            m07VarF3 = s06.f(o07VarK1, 0.0f, 1.0f, ayc.I(new be7(ae7Var7), null, 6), uu5Var, 4536, 8);
            ae7 ae7Var8 = new ae7();
            ae7Var8.a = (short) 1750;
            ae7Var8.a(fValueOf2, 900).b = sh3Var2;
            ae7Var8.a(fValueOf, 1750);
            m07VarF4 = s06.f(o07VarK1, 0.0f, 1.0f, ayc.I(new be7(ae7Var8), null, 6), uu5Var, 4536, 8);
            sr9 sr9VarQ2 = ttf.q(a8e.b(sr9Var.K(m5.a()), true, new x5a((byte) 26)), 240.0f, 4.0f);
            boolean zG3 = uu5Var.g(m07VarF) | ((((i8 & 896) ^ 384) <= 256 && uu5Var.f(j7)) || (i8 & 384) == 256) | uu5Var.g(m07VarF2);
            z = ((i8 & 112) ^ 48) > 32 ? false : false;
            zG = zG3 | z | uu5Var.g(m07VarF3) | uu5Var.g(m07VarF4);
            objT = uu5Var.T();
            if (zG) {
                j9 = j8;
                Object obj2 = new gt5() { // from class: m4c
                    @Override // defpackage.gt5
                    public final Object j(Object obj3) {
                        long j10;
                        ph4 ph4Var = (ph4) obj3;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                        boolean z3 = i9;
                        float fK0 = f3;
                        if (z3 && Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) <= Float.intBitsToFloat((int) (ph4Var.i() >> 32))) {
                            fK0 += ph4Var.k0(fIntBitsToFloat);
                        }
                        float fK1 = fK0 / ph4Var.k0(Float.intBitsToFloat((int) (ph4Var.i() >> 32)));
                        m07 m07Var = m07VarF;
                        f4b f4bVar = m07Var.v;
                        f4b f4bVar2 = m07Var.v;
                        float fFloatValue = ((Number) f4bVar.getValue()).floatValue();
                        float f4 = 1.0f - fK1;
                        long j11 = j7;
                        if (fFloatValue < f4) {
                            r4c.f(ph4Var, ((Number) f4bVar2.getValue()).floatValue() > 0.0f ? ((Number) f4bVar2.getValue()).floatValue() + fK1 : 0.0f, 1.0f, j11, fIntBitsToFloat, z3 ? 1 : 0);
                        }
                        long j12 = j11;
                        float fFloatValue2 = ((Number) f4bVar2.getValue()).floatValue();
                        m07 m07Var2 = m07VarF2;
                        f4b f4bVar3 = m07Var2.v;
                        f4b f4bVar4 = m07Var2.v;
                        float fFloatValue3 = fFloatValue2 - ((Number) f4bVar3.getValue()).floatValue();
                        long j13 = j9;
                        if (fFloatValue3 > 0.0f) {
                            r4c.f(ph4Var, ((Number) f4bVar2.getValue()).floatValue(), ((Number) f4bVar4.getValue()).floatValue(), j13, fIntBitsToFloat, z3 ? 1 : 0);
                            j10 = j13;
                        } else {
                            j10 = j13;
                        }
                        float fFloatValue4 = ((Number) f4bVar4.getValue()).floatValue();
                        m07 m07Var3 = m07VarF3;
                        if (fFloatValue4 > fK1) {
                            r4c.f(ph4Var, ((Number) m07Var3.v.getValue()).floatValue() > 0.0f ? ((Number) m07Var3.v.getValue()).floatValue() + fK1 : 0.0f, ((Number) f4bVar4.getValue()).floatValue() < 1.0f ? ((Number) f4bVar4.getValue()).floatValue() - fK1 : 1.0f, j12, fIntBitsToFloat, z3 ? 1 : 0);
                            j12 = j12;
                        }
                        float fFloatValue5 = ((Number) m07Var3.v.getValue()).floatValue();
                        m07 m07Var4 = m07VarF4;
                        f4b f4bVar5 = m07Var4.v;
                        f4b f4bVar6 = m07Var4.v;
                        if (fFloatValue5 - ((Number) f4bVar5.getValue()).floatValue() > 0.0f) {
                            r4c.f(ph4Var, ((Number) m07Var3.v.getValue()).floatValue(), ((Number) f4bVar6.getValue()).floatValue(), j10, fIntBitsToFloat, z3 ? 1 : 0);
                            ph4Var = ph4Var;
                            fIntBitsToFloat = fIntBitsToFloat;
                        }
                        if (((Number) f4bVar6.getValue()).floatValue() > fK1) {
                            r4c.f(ph4Var, 0.0f, ((Number) f4bVar6.getValue()).floatValue() < 1.0f ? ((Number) f4bVar6.getValue()).floatValue() - fK1 : 1.0f, j12, fIntBitsToFloat, z3 ? 1 : 0);
                        }
                        return woi.a;
                    }
                };
                uu5Var.t0(obj2);
                objT = obj2;
            } else {
                j9 = j8;
                Object obj3 = new gt5() { // from class: m4c
                    @Override // defpackage.gt5
                    public final Object j(Object obj4) {
                        long j10;
                        ph4 ph4Var = (ph4) obj4;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                        boolean z3 = i9;
                        float fK0 = f3;
                        if (z3 && Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) <= Float.intBitsToFloat((int) (ph4Var.i() >> 32))) {
                            fK0 += ph4Var.k0(fIntBitsToFloat);
                        }
                        float fK1 = fK0 / ph4Var.k0(Float.intBitsToFloat((int) (ph4Var.i() >> 32)));
                        m07 m07Var = m07VarF;
                        f4b f4bVar = m07Var.v;
                        f4b f4bVar2 = m07Var.v;
                        float fFloatValue = ((Number) f4bVar.getValue()).floatValue();
                        float f4 = 1.0f - fK1;
                        long j11 = j7;
                        if (fFloatValue < f4) {
                            r4c.f(ph4Var, ((Number) f4bVar2.getValue()).floatValue() > 0.0f ? ((Number) f4bVar2.getValue()).floatValue() + fK1 : 0.0f, 1.0f, j11, fIntBitsToFloat, z3 ? 1 : 0);
                        }
                        long j12 = j11;
                        float fFloatValue2 = ((Number) f4bVar2.getValue()).floatValue();
                        m07 m07Var2 = m07VarF2;
                        f4b f4bVar3 = m07Var2.v;
                        f4b f4bVar4 = m07Var2.v;
                        float fFloatValue3 = fFloatValue2 - ((Number) f4bVar3.getValue()).floatValue();
                        long j13 = j9;
                        if (fFloatValue3 > 0.0f) {
                            r4c.f(ph4Var, ((Number) f4bVar2.getValue()).floatValue(), ((Number) f4bVar4.getValue()).floatValue(), j13, fIntBitsToFloat, z3 ? 1 : 0);
                            j10 = j13;
                        } else {
                            j10 = j13;
                        }
                        float fFloatValue4 = ((Number) f4bVar4.getValue()).floatValue();
                        m07 m07Var3 = m07VarF3;
                        if (fFloatValue4 > fK1) {
                            r4c.f(ph4Var, ((Number) m07Var3.v.getValue()).floatValue() > 0.0f ? ((Number) m07Var3.v.getValue()).floatValue() + fK1 : 0.0f, ((Number) f4bVar4.getValue()).floatValue() < 1.0f ? ((Number) f4bVar4.getValue()).floatValue() - fK1 : 1.0f, j12, fIntBitsToFloat, z3 ? 1 : 0);
                            j12 = j12;
                        }
                        float fFloatValue5 = ((Number) m07Var3.v.getValue()).floatValue();
                        m07 m07Var4 = m07VarF4;
                        f4b f4bVar5 = m07Var4.v;
                        f4b f4bVar6 = m07Var4.v;
                        if (fFloatValue5 - ((Number) f4bVar5.getValue()).floatValue() > 0.0f) {
                            r4c.f(ph4Var, ((Number) m07Var3.v.getValue()).floatValue(), ((Number) f4bVar6.getValue()).floatValue(), j10, fIntBitsToFloat, z3 ? 1 : 0);
                            ph4Var = ph4Var;
                            fIntBitsToFloat = fIntBitsToFloat;
                        }
                        if (((Number) f4bVar6.getValue()).floatValue() > fK1) {
                            r4c.f(ph4Var, 0.0f, ((Number) f4bVar6.getValue()).floatValue() < 1.0f ? ((Number) f4bVar6.getValue()).floatValue() - fK1 : 1.0f, j12, fIntBitsToFloat, z3 ? 1 : 0);
                        }
                        return woi.a;
                    }
                };
                uu5Var.t0(obj3);
                objT = obj3;
            }
            bn1.a(sr9VarQ2, (gt5) objT, uu5Var, 0);
            j4 = j7;
            i7 = i9;
            f2 = f3;
            j3 = j9;
        } else {
            uu5Var.b0();
            i7 = i;
            j3 = jE;
            j4 = jE2;
            f2 = f;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: n4c
                @Override // defpackage.ut5
                public final Object p(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iK = nal.K(i2 | 1);
                    sr9 sr9Var2 = sr9Var;
                    long j10 = j3;
                    long j11 = j4;
                    boolean z3 = i7;
                    float f4 = f2;
                    r4c.d(sr9Var2, j10, j11, z3 ? 1 : 0, f4, (uu5) obj4, iK, i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void e(ph4 ph4Var, float f, float f2, long j, gdg gdgVar) {
        float f3 = gdgVar.a / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - (2.0f * f3);
        ph4.V(ph4Var, j, f, f2, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), 0.0f, gdgVar, 832);
    }

    public static final void f(ph4 ph4Var, float f, float f2, long j, float f3, int i) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
        float f4 = fIntBitsToFloat2 / 2.0f;
        boolean z = ph4Var.getLayoutDirection() == eh7.q;
        float f5 = (z ? f : 1.0f - f2) * fIntBitsToFloat;
        float f6 = (z ? f2 : 1.0f - f) * fIntBitsToFloat;
        if (i == 0 || fIntBitsToFloat2 > fIntBitsToFloat) {
            ph4.x(ph4Var, j, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), f3, 0, null, 0.0f, 496);
            return;
        }
        float f7 = f3 / 2.0f;
        float f8 = fIntBitsToFloat - f7;
        if (f5 < f7) {
            f5 = f7;
        }
        if (f5 > f8) {
            f5 = f8;
        }
        if (f6 < f7) {
            f6 = f7;
        }
        if (f6 <= f8) {
            f8 = f6;
        }
        if (Math.abs(f2 - f) > 0.0f) {
            ph4.x(ph4Var, j, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), (((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L), f3, i, null, 0.0f, 480);
        }
    }
}
