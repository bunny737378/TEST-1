package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class b00 {
    public static final x3g a = ayc.e0(0.0f, 0.0f, null, 7);
    public static final x3g b = ayc.e0(0.0f, 0.0f, new cf4(0.4f), 3);

    public static final zz a(float f, id5 id5Var, String str, uu5 uu5Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            id5Var = b;
        }
        id5 id5Var2 = id5Var;
        if ((i2 & 4) != 0) {
            str = "DpAnimation";
        }
        cf4 cf4Var = new cf4(f);
        int i3 = (i & 14) | ((i << 3) & 896);
        int i4 = i << 6;
        return c(cf4Var, ick.k, id5Var2, null, str, null, uu5Var, i3 | (57344 & i4) | (i4 & 458752), 8);
    }

    public static final zz b(float f, id5 id5Var, String str, gt5 gt5Var, uu5 uu5Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            id5Var = a;
        }
        id5 id5Var2 = id5Var;
        if ((i2 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        gt5 gt5Var2 = (i2 & 16) != 0 ? null : gt5Var;
        uu5Var.i0(1144320933);
        uu5Var.r(false);
        return c(Float.valueOf(f), ick.i, id5Var2, null, str2, gt5Var2, uu5Var, (i << 3) & 516096, 0);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008d A[PHI: r6
      0x008d: PHI (r6v9 b30) = (r6v6 b30), (r6v10 b30) binds: [B:38:0x008b, B:34:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c0 A[PHI: r8
      0x00c0: PHI (r8v16 java.lang.String) = (r8v13 java.lang.String), (r8v17 java.lang.String) binds: [B:56:0x00be, B:52:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x00e6  */
    public static final zz c(final Object obj, final zji zjiVar, b30 b30Var, Float f, String str, gt5 gt5Var, uu5 uu5Var, int i, int i2) {
        boolean z;
        b30 b30Var2;
        boolean z2;
        String str2;
        boolean z3;
        gt5 gt5Var2;
        boolean z4;
        Object objT;
        Object obj2 = (i2 & 8) != 0 ? null : f;
        Object objT2 = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT2 == jy1Var) {
            objT2 = jn4.B(uu5Var);
            uu5Var.t0(objT2);
        }
        hc3 hc3Var = (hc3) objT2;
        Object objT3 = uu5Var.T();
        boolean z5 = true;
        if (objT3 == jy1Var) {
            zz zzVar = new zz(obj, zjiVar, b30Var, obj2, str, gt5Var, hc3Var);
            uu5Var.t0(zzVar);
            objT3 = zzVar;
            z = false;
        } else {
            z = true;
        }
        final zz zzVar2 = (zz) objT3;
        if (!z) {
            uu5Var.i0(-2111593986);
            uu5Var.r(false);
            return zzVar2;
        }
        uu5Var.i0(-2111846729);
        boolean z6 = ((((i & 14) ^ 6) > 4 && uu5Var.i(obj)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && uu5Var.i(zjiVar)) || (i & 48) == 32);
        if (((i & 896) ^ 384) > 256) {
            b30Var2 = b30Var;
            if (uu5Var.i(b30Var2)) {
                z2 = true;
            }
            boolean z7 = z6 | z2 | ((((i & 7168) ^ 3072) <= 2048 && uu5Var.i(obj2)) || (i & 3072) == 2048);
            if (((57344 & i) ^ 24576) > 16384) {
                str2 = str;
                if (!uu5Var.g(str2)) {
                    z3 = true;
                }
                boolean z8 = z7 | z3;
                if (((458752 & i) ^ 196608) > 131072) {
                    gt5Var2 = gt5Var;
                    if (!uu5Var.g(gt5Var2)) {
                    }
                    z4 = z8 | z5;
                    objT = uu5Var.T();
                    if (z4 || objT == jy1Var) {
                        final gt5 gt5Var3 = gt5Var2;
                        final String str3 = str2;
                        final Object obj3 = obj2;
                        final b30 b30Var3 = b30Var2;
                        et5 et5Var = new et5() { // from class: a00
                            @Override // defpackage.et5
                            public final Object b() {
                                zzVar2.b(obj, zjiVar, b30Var3, obj3, str3, gt5Var3);
                                return woi.a;
                            }
                        };
                        uu5Var.t0(et5Var);
                        objT = et5Var;
                    }
                    jn4.p((et5) objT, uu5Var);
                    uu5Var.r(false);
                    return zzVar2;
                }
                gt5Var2 = gt5Var;
                if ((i & 196608) != 131072) {
                    z5 = false;
                }
                z4 = z8 | z5;
                objT = uu5Var.T();
                if (z4) {
                    final gt5 gt5Var4 = gt5Var2;
                    final String str4 = str2;
                    final Object obj4 = obj2;
                    final b30 b30Var4 = b30Var2;
                    et5 et5Var2 = new et5() { // from class: a00
                        @Override // defpackage.et5
                        public final Object b() {
                            zzVar2.b(obj, zjiVar, b30Var4, obj4, str4, gt5Var4);
                            return woi.a;
                        }
                    };
                    uu5Var.t0(et5Var2);
                    objT = et5Var2;
                } else {
                    final gt5 gt5Var5 = gt5Var2;
                    final String str5 = str2;
                    final Object obj5 = obj2;
                    final b30 b30Var5 = b30Var2;
                    et5 et5Var3 = new et5() { // from class: a00
                        @Override // defpackage.et5
                        public final Object b() {
                            zzVar2.b(obj, zjiVar, b30Var5, obj5, str5, gt5Var5);
                            return woi.a;
                        }
                    };
                    uu5Var.t0(et5Var3);
                    objT = et5Var3;
                }
                jn4.p((et5) objT, uu5Var);
                uu5Var.r(false);
                return zzVar2;
            }
            str2 = str;
            if ((i & 24576) == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z9 = z7 | z3;
            if (((458752 & i) ^ 196608) > 131072) {
                gt5Var2 = gt5Var;
                if (!uu5Var.g(gt5Var2)) {
                }
                z4 = z9 | z5;
                objT = uu5Var.T();
                if (z4) {
                    final gt5 gt5Var6 = gt5Var2;
                    final String str6 = str2;
                    final Object obj6 = obj2;
                    final b30 b30Var6 = b30Var2;
                    et5 et5Var4 = new et5() { // from class: a00
                        @Override // defpackage.et5
                        public final Object b() {
                            zzVar2.b(obj, zjiVar, b30Var6, obj6, str6, gt5Var6);
                            return woi.a;
                        }
                    };
                    uu5Var.t0(et5Var4);
                    objT = et5Var4;
                } else {
                    final gt5 gt5Var7 = gt5Var2;
                    final String str7 = str2;
                    final Object obj7 = obj2;
                    final b30 b30Var7 = b30Var2;
                    et5 et5Var5 = new et5() { // from class: a00
                        @Override // defpackage.et5
                        public final Object b() {
                            zzVar2.b(obj, zjiVar, b30Var7, obj7, str7, gt5Var7);
                            return woi.a;
                        }
                    };
                    uu5Var.t0(et5Var5);
                    objT = et5Var5;
                }
                jn4.p((et5) objT, uu5Var);
                uu5Var.r(false);
                return zzVar2;
            }
            gt5Var2 = gt5Var;
            if ((i & 196608) != 131072) {
                z5 = false;
            }
            z4 = z9 | z5;
            objT = uu5Var.T();
            if (z4) {
                final gt5 gt5Var8 = gt5Var2;
                final String str8 = str2;
                final Object obj8 = obj2;
                final b30 b30Var8 = b30Var2;
                et5 et5Var6 = new et5() { // from class: a00
                    @Override // defpackage.et5
                    public final Object b() {
                        zzVar2.b(obj, zjiVar, b30Var8, obj8, str8, gt5Var8);
                        return woi.a;
                    }
                };
                uu5Var.t0(et5Var6);
                objT = et5Var6;
            } else {
                final gt5 gt5Var9 = gt5Var2;
                final String str9 = str2;
                final Object obj9 = obj2;
                final b30 b30Var9 = b30Var2;
                et5 et5Var7 = new et5() { // from class: a00
                    @Override // defpackage.et5
                    public final Object b() {
                        zzVar2.b(obj, zjiVar, b30Var9, obj9, str9, gt5Var9);
                        return woi.a;
                    }
                };
                uu5Var.t0(et5Var7);
                objT = et5Var7;
            }
            jn4.p((et5) objT, uu5Var);
            uu5Var.r(false);
            return zzVar2;
        }
        b30Var2 = b30Var;
        if ((i & 384) == 256) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z10 = z6 | z2 | ((((i & 7168) ^ 3072) <= 2048 && uu5Var.i(obj2)) || (i & 3072) == 2048);
        if (((57344 & i) ^ 24576) > 16384) {
            str2 = str;
            if (!uu5Var.g(str2)) {
                z3 = true;
            }
            boolean z11 = z10 | z3;
            if (((458752 & i) ^ 196608) > 131072) {
                gt5Var2 = gt5Var;
                if (!uu5Var.g(gt5Var2)) {
                }
                z4 = z11 | z5;
                objT = uu5Var.T();
                if (z4) {
                    final gt5 gt5Var10 = gt5Var2;
                    final String str10 = str2;
                    final Object obj10 = obj2;
                    final b30 b30Var10 = b30Var2;
                    et5 et5Var8 = new et5() { // from class: a00
                        @Override // defpackage.et5
                        public final Object b() {
                            zzVar2.b(obj, zjiVar, b30Var10, obj10, str10, gt5Var10);
                            return woi.a;
                        }
                    };
                    uu5Var.t0(et5Var8);
                    objT = et5Var8;
                } else {
                    final gt5 gt5Var11 = gt5Var2;
                    final String str11 = str2;
                    final Object obj11 = obj2;
                    final b30 b30Var11 = b30Var2;
                    et5 et5Var9 = new et5() { // from class: a00
                        @Override // defpackage.et5
                        public final Object b() {
                            zzVar2.b(obj, zjiVar, b30Var11, obj11, str11, gt5Var11);
                            return woi.a;
                        }
                    };
                    uu5Var.t0(et5Var9);
                    objT = et5Var9;
                }
                jn4.p((et5) objT, uu5Var);
                uu5Var.r(false);
                return zzVar2;
            }
            gt5Var2 = gt5Var;
            if ((i & 196608) != 131072) {
                z5 = false;
            }
            z4 = z11 | z5;
            objT = uu5Var.T();
            if (z4) {
                final gt5 gt5Var12 = gt5Var2;
                final String str12 = str2;
                final Object obj12 = obj2;
                final b30 b30Var12 = b30Var2;
                et5 et5Var10 = new et5() { // from class: a00
                    @Override // defpackage.et5
                    public final Object b() {
                        zzVar2.b(obj, zjiVar, b30Var12, obj12, str12, gt5Var12);
                        return woi.a;
                    }
                };
                uu5Var.t0(et5Var10);
                objT = et5Var10;
            } else {
                final gt5 gt5Var13 = gt5Var2;
                final String str13 = str2;
                final Object obj13 = obj2;
                final b30 b30Var13 = b30Var2;
                et5 et5Var11 = new et5() { // from class: a00
                    @Override // defpackage.et5
                    public final Object b() {
                        zzVar2.b(obj, zjiVar, b30Var13, obj13, str13, gt5Var13);
                        return woi.a;
                    }
                };
                uu5Var.t0(et5Var11);
                objT = et5Var11;
            }
            jn4.p((et5) objT, uu5Var);
            uu5Var.r(false);
            return zzVar2;
        }
        str2 = str;
        if ((i & 24576) == 16384) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z12 = z10 | z3;
        if (((458752 & i) ^ 196608) > 131072) {
            gt5Var2 = gt5Var;
            if (!uu5Var.g(gt5Var2)) {
            }
            z4 = z12 | z5;
            objT = uu5Var.T();
            if (z4) {
                final gt5 gt5Var14 = gt5Var2;
                final String str14 = str2;
                final Object obj14 = obj2;
                final b30 b30Var14 = b30Var2;
                et5 et5Var12 = new et5() { // from class: a00
                    @Override // defpackage.et5
                    public final Object b() {
                        zzVar2.b(obj, zjiVar, b30Var14, obj14, str14, gt5Var14);
                        return woi.a;
                    }
                };
                uu5Var.t0(et5Var12);
                objT = et5Var12;
            } else {
                final gt5 gt5Var15 = gt5Var2;
                final String str15 = str2;
                final Object obj15 = obj2;
                final b30 b30Var15 = b30Var2;
                et5 et5Var13 = new et5() { // from class: a00
                    @Override // defpackage.et5
                    public final Object b() {
                        zzVar2.b(obj, zjiVar, b30Var15, obj15, str15, gt5Var15);
                        return woi.a;
                    }
                };
                uu5Var.t0(et5Var13);
                objT = et5Var13;
            }
            jn4.p((et5) objT, uu5Var);
            uu5Var.r(false);
            return zzVar2;
        }
        gt5Var2 = gt5Var;
        if ((i & 196608) != 131072) {
            z5 = false;
        }
        z4 = z12 | z5;
        objT = uu5Var.T();
        if (z4) {
            final gt5 gt5Var16 = gt5Var2;
            final String str16 = str2;
            final Object obj16 = obj2;
            final b30 b30Var16 = b30Var2;
            et5 et5Var14 = new et5() { // from class: a00
                @Override // defpackage.et5
                public final Object b() {
                    zzVar2.b(obj, zjiVar, b30Var16, obj16, str16, gt5Var16);
                    return woi.a;
                }
            };
            uu5Var.t0(et5Var14);
            objT = et5Var14;
        } else {
            final gt5 gt5Var17 = gt5Var2;
            final String str17 = str2;
            final Object obj17 = obj2;
            final b30 b30Var17 = b30Var2;
            et5 et5Var15 = new et5() { // from class: a00
                @Override // defpackage.et5
                public final Object b() {
                    zzVar2.b(obj, zjiVar, b30Var17, obj17, str17, gt5Var17);
                    return woi.a;
                }
            };
            uu5Var.t0(et5Var15);
            objT = et5Var15;
        }
        jn4.p((et5) objT, uu5Var);
        uu5Var.r(false);
        return zzVar2;
    }
}
