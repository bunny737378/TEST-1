package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pm {
    public static final s1b a;

    static {
        leg.M(0.0f, 0.0f, 0.0f, 16.0f, 7);
        a = leg.M(0.0f, 0.0f, 0.0f, 16.0f, 7);
    }

    public static final void a(final cz2 cz2Var, sr9 sr9Var, final cz2 cz2Var2, final cz2 cz2Var3, final fje fjeVar, final long j, final long j2, final long j3, final long j4, final long j5, uu5 uu5Var, final int i) {
        final sr9 sr9Var2;
        uu5Var.k0(1378716401);
        int i2 = i | 48 | (uu5Var.i(null) ? 256 : 128) | (uu5Var.i(cz2Var2) ? 2048 : 1024) | (uu5Var.i(cz2Var3) ? 16384 : 8192) | (uu5Var.g(fjeVar) ? 131072 : 65536) | (uu5Var.f(j) ? 1048576 : 524288) | (uu5Var.d(0.0f) ? 8388608 : 4194304) | (uu5Var.f(j2) ? 67108864 : 33554432) | (uu5Var.f(j3) ? 536870912 : 268435456);
        if (uu5Var.Y(i2 & 1, ((306783379 & i2) == 306783378 && (((uu5Var.f(j4) ? (char) 4 : (char) 2) | (uu5Var.f(j5) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            cz2 cz2VarN = ul8.N(-652798794, new ut5(cz2Var3, j3, j4, j5, j2, cz2Var) { // from class: nm
                public final /* synthetic */ cz2 t;
                public final /* synthetic */ long u;
                public final /* synthetic */ long v;
                public final /* synthetic */ long w;
                public final /* synthetic */ cz2 x;

                {
                    this.u = j4;
                    this.v = j5;
                    this.w = j2;
                    this.x = cz2Var;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    t5h t5hVarA;
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        f4b f4bVar = cpb.a;
                        float f = ((Boolean) f4bVar.getValue()).booleanValue() ? 20.0f : 24.0f;
                        sr9 sr9VarE0 = leg.E0(pr9.q, new s1b(f, f, f, f));
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarE0);
                        u03.d.getClass();
                        uu5Var2.m0();
                        boolean z = uu5Var2.T;
                        za7 za7Var = ci7.l0;
                        if (z) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var2, bo2VarA);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var2, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var2, numValueOf);
                        tl8.K(uu5Var2);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var2, sr9VarF0);
                        uu5Var2.i0(346092326);
                        uu5Var2.r(false);
                        cz2 cz2Var4 = this.q;
                        if (cz2Var4 == null) {
                            uu5Var2.i0(346408309);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(346408310);
                            if (((Boolean) f4bVar.getValue()).booleanValue()) {
                                uu5Var2.i0(1812109189);
                                t5hVarA = t5h.a(((pl8) uu5Var2.k(sl8.a)).b.f, 0L, qt.D(20), null, null, 0L, null, qt.D(26), null, null, 0, 16646141);
                                uu5Var2.r(false);
                            } else {
                                uu5Var2.i0(1812321322);
                                t5hVarA = wki.a(8, uu5Var2);
                                uu5Var2.r(false);
                            }
                            fcb.m(this.u, t5hVarA, ul8.N(71284337, new gm(cz2Var4, (byte) 1), uu5Var2), uu5Var2, 384);
                            uu5Var2.r(false);
                        }
                        cz2 cz2Var5 = this.t;
                        if (cz2Var5 == null) {
                            uu5Var2.i0(347551589);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(347551590);
                            fcb.m(this.v, wki.a(1, uu5Var2), ul8.N(705583346, new gm(cz2Var5, (byte) 0), uu5Var2), uu5Var2, 384);
                            uu5Var2.r(false);
                        }
                        tk6 tk6Var = new tk6(xe8.I);
                        wa9 wa9VarC = tn1.c(xe8.u, false);
                        int iHashCode2 = Long.hashCode(uu5Var2.U);
                        scb scbVarM2 = uu5Var2.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var2, tk6Var);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, wa9VarC);
                        tl8.P(e00Var2, uu5Var2, scbVarM2);
                        tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF1);
                        fcb.m(this.w, wki.a(9, uu5Var2), this.x, uu5Var2, 0);
                        uu5Var2.r(true);
                        uu5Var2.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var);
            int i3 = i2 >> 12;
            int i4 = 12582918 | (i3 & 112) | (i3 & 896) | ((i2 >> 9) & 57344);
            pr9 pr9Var = pr9.q;
            gjg.a(pr9Var, fjeVar, j, 0L, 0.0f, 0.0f, null, cz2VarN, uu5Var, i4, 104);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(sr9Var2, cz2Var2, cz2Var3, fjeVar, j, j2, j3, j4, j5, i) { // from class: om
                public final /* synthetic */ long A;
                public final /* synthetic */ long B;
                public final /* synthetic */ sr9 t;
                public final /* synthetic */ cz2 u;
                public final /* synthetic */ cz2 v;
                public final /* synthetic */ fje w;
                public final /* synthetic */ long x;
                public final /* synthetic */ long y;
                public final /* synthetic */ long z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(7);
                    pm.a(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void b(float f, cz2 cz2Var, uu5 uu5Var, int i) {
        eh7 eh7Var;
        uu5Var.k0(-917637668);
        int i2 = (uu5Var.d(8.0f) ? 4 : 2) | i | (uu5Var.d(f) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            l6g l6gVar = x13.j;
            eh7 eh7Var2 = (eh7) uu5Var.k(l6gVar);
            int iOrdinal = eh7Var2.ordinal();
            if (iOrdinal == 0) {
                eh7Var = eh7.t;
            } else {
                if (iOrdinal != 1) {
                    qp3.c();
                    return;
                }
                eh7Var = eh7.q;
            }
            ick.c(l6gVar.a(eh7Var), ul8.N(-1986402020, new hm(f, eh7Var2, cz2Var), uu5Var), uu5Var, 56);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new im(f, cz2Var, i);
        }
    }

    public static final void c(et5 et5Var, cz2 cz2Var, sr9 sr9Var, cz2 cz2Var2, final cz2 cz2Var3, final cz2 cz2Var4, final fje fjeVar, final long j, final long j2, final long j3, final long j4, v64 v64Var, uu5 uu5Var, int i, int i2) {
        int i3;
        cz2 cz2Var5;
        cz2 cz2Var6;
        int i4;
        uu5Var.k0(-867616355);
        if ((i & 6) == 0) {
            i3 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            cz2Var5 = cz2Var;
            i3 |= uu5Var.i(cz2Var5) ? 32 : 16;
        } else {
            cz2Var5 = cz2Var;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            cz2Var6 = cz2Var2;
            i3 |= uu5Var.i(cz2Var6) ? 2048 : 1024;
        } else {
            cz2Var6 = cz2Var2;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= uu5Var.i(cz2Var3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= uu5Var.i(cz2Var4) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= uu5Var.g(fjeVar) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= uu5Var.f(j) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= uu5Var.f(j2) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (uu5Var.f(j3) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.f(j4) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.d(0.0f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var.g(v64Var) ? 2048 : 1024;
        }
        int i5 = i4;
        if (uu5Var.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (i5 & 1171) == 1170) ? false : true)) {
            final cz2 cz2Var7 = cz2Var5;
            final cz2 cz2Var8 = cz2Var6;
            d(et5Var, sr9Var, v64Var, ul8.N(527420759, new ut5() { // from class: fm
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    byte b = 0;
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        pm.a(ul8.N(1367541877, new mm(cz2Var7, cz2Var8, b), uu5Var2), null, cz2Var3, cz2Var4, fjeVar, j, dn2.e(25, uu5Var2), j2, j3, j4, uu5Var2, 6);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, (i3 & 14) | 3072 | ((i3 >> 3) & 112) | ((i5 >> 3) & 896));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jm(et5Var, cz2Var, sr9Var, cz2Var2, cz2Var3, cz2Var4, fjeVar, j, j2, j3, j4, v64Var, i, i2, (byte) 0);
        }
    }

    public static final void d(et5 et5Var, sr9 sr9Var, v64 v64Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(24925658);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(v64Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            h8e.h(et5Var, v64Var, ul8.N(784693091, new km(sr9Var, cz2Var), uu5Var), uu5Var, (i2 & 14) | 384 | ((i2 >> 3) & 112));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm((byte) 0, i, (Object) et5Var, (Object) sr9Var, (Object) v64Var, (Object) cz2Var);
        }
    }
}
