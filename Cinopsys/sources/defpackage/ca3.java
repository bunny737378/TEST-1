package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ca3 {
    public static final y93 a;

    static {
        zk4 zk4Var = ww.a;
        a = new y93(-4294967296L, -72057594037927936L, -72057594037927936L, wl2.c(0.38f, -72057594037927936L), wl2.c(0.38f, -72057594037927936L));
    }

    public static final void a(y93 y93Var, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-527864079);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(y93Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            qg1 qg1Var = ba3.a;
            sr9 sr9VarC0 = bf3.c0(leg.H0(lyb.z(v76.w(q6e.T(sr9Var, 3.0f, khd.b(4.0f), 0L, 0L, 28), y93Var.a, qt.e), y67.t), 0.0f, ba3.d, 1), bf3.a0(uu5Var), true);
            int i3 = (i2 << 3) & 7168;
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarC0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            cz2Var.g(do2.a, uu5Var, Integer.valueOf(((i3 >> 6) & 112) | 6));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) y93Var, (Object) sr9Var, (Object) cz2Var, i, (byte) 7);
        }
    }

    public static final void b(sr9 sr9Var, y93 y93Var, gt5 gt5Var, uu5 uu5Var, int i, int i2) {
        int i3;
        int i4;
        uu5Var.k0(-625529233);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
        } else {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (uu5Var.g(y93Var) ? 32 : 16);
        }
        int i7 = i4 | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i7 & 1, (i7 & 147) != 146)) {
            if (i5 != 0) {
                sr9Var = pr9.q;
            }
            if (i6 != 0) {
                y93Var = a;
            }
            a(y93Var, sr9Var, ul8.N(-250345048, new nb(gt5Var, y93Var, (byte) 17), uu5Var), uu5Var, ((i7 >> 3) & 14) | 384 | ((i7 << 3) & 112));
        } else {
            uu5Var.b0();
        }
        sr9 sr9Var2 = sr9Var;
        y93 y93Var2 = y93Var;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zs0(sr9Var2, y93Var2, gt5Var, i, i2);
        }
    }

    public static final void c(String str, boolean z, y93 y93Var, sr9 sr9Var, vt5 vt5Var, et5 et5Var, uu5 uu5Var, int i) {
        String str2;
        int i2;
        sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-2001167027);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (uu5Var2.g(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.g(y93Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            sr9Var2 = sr9Var;
            i2 |= uu5Var2.g(sr9Var2) ? 2048 : 1024;
        } else {
            sr9Var2 = sr9Var;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var2.i(vt5Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var2.i(et5Var) ? 131072 : 65536;
        }
        int i3 = i2;
        if (uu5Var2.Y(i3 & 1, (74899 & i3) != 74898)) {
            qg1 qg1Var = ba3.a;
            float f = ba3.c;
            ee0 ee0Var = new ee0(f, true, new ds());
            boolean z2 = ((i3 & 112) == 32) | ((i3 & 458752) == 131072);
            Object objT = uu5Var2.T();
            if (z2 || objT == a13.a) {
                objT = new k20((byte) 4, et5Var, z);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarH0 = leg.H0(ttf.r(112.0f, 48.0f, 280.0f, 48.0f, ttf.f(ayc.q(sr9Var2, z, str2, null, (et5) objT, 12), 1.0f)), f, 0.0f, 2);
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            if (vt5Var == null) {
                uu5Var2.i0(-1597947094);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1597947093);
                float f2 = ba3.e;
                sr9 sr9VarN = ttf.n(pr9.q, f2, 0.0f, f2, f2, 2);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarN);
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
                vt5Var.g(new wl2(z ? y93Var.c : y93Var.e), uu5Var2, 0);
                uu5Var2.r(true);
                uu5Var2.r(false);
            }
            long j = z ? y93Var.b : y93Var.d;
            leg.I(str, new xj7(1.0f, true), new t5h(j, ba3.h, ba3.i, null, null, ba3.k, 0L, ba3.b, 0, ba3.j, null, null, 0, 16613240), null, 0, false, 1, 0, null, uu5Var2, (i3 & 14) | 1572864, 952);
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qf1(str, z, y93Var, sr9Var, vt5Var, et5Var, i);
        }
    }
}
