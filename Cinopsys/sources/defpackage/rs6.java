package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class rs6 {
    public static final sr9 a = ttf.p(pr9.q, 24.0f);

    public static final void a(final jw6 jw6Var, String str, sr9 sr9Var, long j, uu5 uu5Var, final int i, final int i2) {
        int i3;
        String str2;
        uu5 uu5Var2;
        final long j2;
        final sr9 sr9Var2;
        uu5Var.k0(-126890956);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(jw6Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(str) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ((i2 & 8) == 0 && uu5Var.f(j)) ? 2048 : 1024;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                if (i4 != 0) {
                    sr9Var = pr9.q;
                }
                if ((i2 & 8) != 0) {
                    j = ((wl2) uu5Var.k(a73.a)).a;
                    i3 &= -7169;
                }
            } else {
                uu5Var.b0();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            }
            sr9 sr9Var3 = sr9Var;
            long j3 = j;
            uu5Var.s();
            str2 = str;
            uu5Var2 = uu5Var;
            b(i53.M(jw6Var, uu5Var), str2, sr9Var3, j3, uu5Var2, 8 | (i3 & 112) | (i3 & 896) | (i3 & 7168));
            sr9Var2 = sr9Var3;
            j2 = j3;
        } else {
            str2 = str;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            j2 = j;
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final String str3 = str2;
            f0dVarW.d = new ut5() { // from class: ps6
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rs6.a(jw6Var, str3, sr9Var2, j2, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0126  */
    public static final void b(final h3b h3bVar, final String str, final sr9 sr9Var, final long j, uu5 uu5Var, final int i) {
        int i2;
        sr9 sr9Var2;
        uu5Var.k0(-2142239481);
        byte b = 4;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(h3bVar) : uu5Var.i(h3bVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.f(j) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            boolean z = (((i2 & 7168) ^ 3072) > 2048 && uu5Var.f(j)) || (i2 & 3072) == 2048;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = ili.a(j, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u)) ? null : new yi1(5, j);
                uu5Var.t0(objT);
            }
            dm2 dm2Var = (dm2) objT;
            sr9 sr9Var3 = pr9.q;
            if (str != null) {
                uu5Var.i0(-537002883);
                boolean z2 = (i2 & 112) == 32;
                Object objT2 = uu5Var.T();
                if (z2 || objT2 == jy1Var) {
                    objT2 = new e60(str, b);
                    uu5Var.t0(objT2);
                }
                sr9 sr9VarB = a8e.b(sr9Var3, false, (gt5) objT2);
                uu5Var.r(false);
                sr9Var2 = sr9VarB;
            } else {
                uu5Var.i0(-536844101);
                uu5Var.r(false);
                sr9Var2 = sr9Var3;
            }
            if (ysf.a(h3bVar.h(), 9205357640488583168L)) {
                sr9Var3 = a;
            } else {
                long jH = h3bVar.h();
                if (Float.isInfinite(Float.intBitsToFloat((int) (jH >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (jH & 4294967295L)))) {
                    sr9Var3 = a;
                }
            }
            tn1.a(0, uu5Var, v7h.k0(sr9Var.K(sr9Var3), h3bVar, null, s73.b, 0.0f, dm2Var, 22).K(sr9Var2));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: qs6
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rs6.b(h3bVar, str, sr9Var, j, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }
}
