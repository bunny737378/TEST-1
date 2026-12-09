package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mhc {
    public static final mhc a = new mhc();
    public static final jhd b = khd.a;
    public static final float c = 80.0f;
    public static final float d = 80.0f;
    public static final float e = 3.0f;

    public final void a(final whc whcVar, final boolean z, sr9 sr9Var, long j, long j2, float f, uu5 uu5Var, final int i, final int i2) {
        sr9 sr9Var2;
        int i3;
        final long j3;
        final long j4;
        final float f2;
        long j5;
        int i4;
        final long j6;
        float f3;
        uu5Var.k0(-1076870256);
        int i5 = i | (uu5Var.g(whcVar) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 = i5 | 384;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i3 = i5 | (uu5Var.g(sr9Var2) ? 256 : 128);
        }
        int i7 = i3 | 74752;
        if (uu5Var.Y(i7 & 1, (599187 & i7) != 599186)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                sr9 sr9Var3 = i6 != 0 ? pr9.q : sr9Var2;
                zk4 zk4Var = sl8.a;
                j5 = ((pl8) uu5Var.k(zk4Var)).a.G;
                i4 = i7 & (-523265);
                j6 = ((pl8) uu5Var.k(zk4Var)).a.s;
                f3 = d;
                sr9Var2 = sr9Var3;
            } else {
                uu5Var.b0();
                i4 = i7 & (-523265);
                j5 = j;
                j6 = j2;
                f3 = f;
            }
            uu5Var.s();
            b(whcVar, z, sr9Var2, f3, null, j5, 0.0f, ul8.N(298232649, new vt5() { // from class: ehc
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        Boolean boolValueOf = Boolean.valueOf(z);
                        id5 id5VarI0 = jn4.i0(3, uu5Var2);
                        final long j7 = j6;
                        final whc whcVar2 = whcVar;
                        v76.d(boolValueOf, null, id5VarI0, null, ul8.N(-2064098104, new vt5() { // from class: ghc
                            @Override // defpackage.vt5
                            public final Object g(Object obj4, Object obj5, Object obj6) {
                                boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                uu5 uu5Var3 = (uu5) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= uu5Var3.h(zBooleanValue) ? 4 : 2;
                                }
                                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    long j8 = j7;
                                    if (zBooleanValue) {
                                        uu5Var3.i0(-499763759);
                                        r4c.a(ttf.p(pr9.q, 16.0f), j8, 2.5f, 0L, 0, 0.0f, uu5Var3, 6, 56);
                                        uu5Var3.r(false);
                                    } else {
                                        uu5Var3.i0(-499540745);
                                        final whc whcVar3 = whcVar2;
                                        boolean zG = uu5Var3.g(whcVar3);
                                        Object objT = uu5Var3.T();
                                        if (zG || objT == a13.a) {
                                            objT = new lg5() { // from class: jhc
                                                @Override // defpackage.lg5
                                                public final float b() {
                                                    return ((Number) whcVar3.a.d()).floatValue();
                                                }
                                            };
                                            uu5Var3.t0(objT);
                                        }
                                        leg.J((lg5) objT, j8, uu5Var3, 0);
                                        uu5Var3.r(false);
                                    }
                                } else {
                                    uu5Var3.b0();
                                }
                                return woi.a;
                            }
                        }, uu5Var2), uu5Var2, 24576, 10);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, (i4 & 14) | 12582912 | (i4 & 112) | (i4 & 896) | 100663296);
            f2 = f3;
            j3 = j5;
            j4 = j6;
        } else {
            uu5Var.b0();
            j3 = j;
            j4 = j2;
            f2 = f;
        }
        final sr9 sr9Var4 = sr9Var2;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(whcVar, z, sr9Var4, j3, j4, f2, i, i2) { // from class: fhc
                public final /* synthetic */ whc t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ sr9 v;
                public final /* synthetic */ long w;
                public final /* synthetic */ long x;
                public final /* synthetic */ float y;
                public final /* synthetic */ byte z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.z = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1572865);
                    this.q.a(this.t, this.u, this.v, this.w, this.x, this.y, (uu5) obj, iK, this.z);
                    return woi.a;
                }
            };
        }
    }

    public final void b(final whc whcVar, final boolean z, final sr9 sr9Var, final float f, jhd jhdVar, final long j, float f2, final cz2 cz2Var, uu5 uu5Var, final int i) {
        final whc whcVar2;
        int i2;
        mhc mhcVar;
        final jhd jhdVar2;
        final float f3;
        int i3;
        jhd jhdVar3;
        final jhd jhdVar4;
        uu5Var.k0(-1341144489);
        if ((i & 6) == 0) {
            whcVar2 = whcVar;
            i2 = (uu5Var.g(whcVar2) ? 4 : 2) | i;
        } else {
            whcVar2 = whcVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.d(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.f(j) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            mhcVar = this;
            i2 |= uu5Var.g(mhcVar) ? 67108864 : 33554432;
        } else {
            mhcVar = this;
        }
        if (uu5Var.Y(i2 & 1, (38347923 & i2) != 38347922)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                i3 = i2 & (-3727361);
                jhdVar3 = b;
                f3 = e;
            } else {
                uu5Var.b0();
                i3 = i2 & (-3727361);
                jhdVar3 = jhdVar;
                f3 = f2;
            }
            int i4 = i3;
            uu5Var.s();
            sr9 sr9VarP = ttf.p(sr9Var, 40.0f);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new x5a((byte) 27);
                uu5Var.t0(objT);
            }
            sr9 sr9VarT = bv3.t(sr9VarP, (gt5) objT);
            boolean zD = ((i4 & 14) == 4) | ((i4 & 112) == 32) | ((((i4 & 7168) ^ 3072) > 2048 && uu5Var.d(f)) || (i4 & 3072) == 2048) | uu5Var.d(f3) | uu5Var.g(jhdVar3);
            Object objT2 = uu5Var.T();
            if (zD || objT2 == jy1Var) {
                jhdVar4 = jhdVar3;
                vt5 vt5Var = new vt5() { // from class: hhc
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        final lib libVarI = ((sa9) obj2).I(((g63) obj3).a);
                        int i5 = libVarI.q;
                        int i6 = libVarI.t;
                        final whc whcVar3 = whcVar2;
                        final boolean z2 = z;
                        final float f4 = f;
                        final float f5 = f3;
                        final jhd jhdVar5 = jhdVar4;
                        return ((ab9) obj).a0(i5, i6, np4.q, new gt5() { // from class: khc
                            @Override // defpackage.gt5
                            public final Object j(Object obj4) {
                                final whc whcVar4 = whcVar3;
                                final boolean z3 = z2;
                                final float f6 = f4;
                                final float f7 = f5;
                                final jhd jhdVar6 = jhdVar5;
                                kib.s((kib) obj4, libVarI, 0, 0, new gt5() { // from class: lhc
                                    @Override // defpackage.gt5
                                    public final Object j(Object obj5) {
                                        xcd xcdVar = (xcd) obj5;
                                        whc whcVar5 = whcVar4;
                                        boolean z4 = ((Number) whcVar5.a.d()).floatValue() > 0.0f || z3;
                                        xcdVar.D((((Number) whcVar5.a.d()).floatValue() * xcdVar.N0(f6)) - Float.intBitsToFloat((int) (xcdVar.I & 4294967295L)));
                                        xcdVar.r(z4 ? xcdVar.K.b() * f7 : 0.0f);
                                        xcdVar.s(jhdVar6);
                                        xcdVar.f(true);
                                        return woi.a;
                                    }
                                }, 4);
                                return woi.a;
                            }
                        });
                    }
                };
                uu5Var.t0(vt5Var);
                objT2 = vt5Var;
            } else {
                jhdVar4 = jhdVar3;
            }
            sr9 sr9VarW = v76.w(qt.J(sr9VarT, (vt5) objT2), j, jhdVar4);
            int i5 = ((i4 >> 12) & 7168) | 48;
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            cz2Var.g(yn1.a, uu5Var, Integer.valueOf(((i5 >> 6) & 112) | 6));
            uu5Var.r(true);
            jhdVar2 = jhdVar4;
        } else {
            uu5Var.b0();
            jhdVar2 = jhdVar;
            f3 = f2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final mhc mhcVar2 = mhcVar;
            f0dVarW.d = new ut5() { // from class: ihc
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.q.b(whcVar, z, sr9Var, f, jhdVar2, j, f3, cz2Var, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }
}
