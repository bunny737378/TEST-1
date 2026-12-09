package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s8g {
    public static final z3g a = new z3g(4.0f, 4.0f, 4.0f, 4.0f);
    public static final z3g b;
    public static final float c;

    static {
        float f = h9g.a;
        b = new z3g(f, f, f, f);
        c = 4.0f;
    }

    public static final void a(sr9 sr9Var, fje fjeVar, uu5 uu5Var, int i, int i2) {
        int i3;
        uu5Var.k0(-1729678041);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= uu5Var.g(fjeVar) ? 32 : 16;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            if (i4 != 0) {
                fjeVar = a;
            }
            tn1.a(0, uu5Var, ere.g(uu5Var, dtk.g(sr9Var, fjeVar)));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c08(sr9Var, fjeVar, i, i2);
        }
    }

    public static final void b(float f, int i, uu5 uu5Var) {
        uu5Var.k0(-1904057739);
        if (uu5Var.Y(i & 1, (i & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(pr9Var, 16.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            a(ttf.p(pr9Var, 18.0f), khd.a, uu5Var, 6, 0);
            a(ttf.h(ttf.t(pr9Var, f), 14.0f), null, uu5Var, 0, 2);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pf0(f, i, (byte) 12);
        }
    }

    public static final void c(int i, uu5 uu5Var) {
        uu5 uu5Var2;
        uu5Var.k0(68051782);
        byte b2 = 1;
        if (uu5Var.Y(i & 1, i != 0)) {
            uu5Var2 = uu5Var;
            h9g.g(null, null, null, pyk.e0, uu5Var2, 24576, 15);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r8g(i, b2);
        }
    }

    public static final void d(int i, uu5 uu5Var) {
        uu5 uu5Var2;
        uu5Var.k0(980865055);
        byte b2 = 0;
        if (uu5Var.Y(i & 1, i != 0)) {
            uu5Var2 = uu5Var;
            h9g.g(null, null, null, pyk.g0, uu5Var2, 24576, 15);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r8g(i, b2);
        }
    }

    public static final void e(float f, int i, uu5 uu5Var, sr9 sr9Var) {
        uu5Var.k0(625968833);
        int i2 = (uu5Var.d(f) ? 4 : 2) | i | 48;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            String strD0 = ual.d0(R.string.loading, uu5Var);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            float f2 = c44.b;
            sr9 sr9VarJ0 = leg.J0(sr9VarD, f2, f + f2 + 0.0f, f2, 0.0f, 8);
            boolean zG = uu5Var.g(strD0);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new b5f(strD0, (byte) 12);
                uu5Var.t0(objT);
            }
            sr9 sr9VarB = a8e.b(sr9VarJ0, true, (gt5) objT);
            bo2 bo2VarA = zn2.a(new ee0(f2, true, new ds()), xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarB);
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
            c(0, uu5Var);
            f(0, uu5Var);
            d(0, uu5Var);
            uu5Var.r(true);
            sr9Var = pr9Var;
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ub(f, sr9Var, i, (byte) 2);
        }
    }

    public static final void f(int i, uu5 uu5Var) {
        uu5 uu5Var2;
        uu5Var.k0(1457391757);
        if (uu5Var.Y(i & 1, i != 0)) {
            uu5Var2 = uu5Var;
            h9g.g(null, null, null, pyk.f0, uu5Var2, 24576, 15);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lnd(i, (byte) 29);
        }
    }
}
