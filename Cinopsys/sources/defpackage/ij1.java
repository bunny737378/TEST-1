package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ij1 {
    public static final fj1 a = new fj1();

    public static final void a(ued uedVar, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(917212583);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(uedVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 & 14;
            fj1 fj1Var = hfd.c(hfd.b(uedVar, uu5Var)).d;
            fj1Var.getClass();
            uu5Var.i0(973002064);
            w04 w04Var = (w04) uu5Var.k(x13.e);
            e6h e6hVar = hfd.c(hfd.b(uedVar, uu5Var)).a;
            e6hVar.getClass();
            float fN = w04Var.N(e6hVar.a) / 2.0f;
            uu5Var.r(false);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = ou.f;
                uu5Var.t0(objT);
            }
            wa9 wa9Var = (wa9) objT;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9Var);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            uu5Var.i0(1403188091);
            fj1Var.a(uedVar, uu5Var, i3);
            uu5Var.r(false);
            k2g.i(leg.J0(pr9Var, 0.0f, fN, 0.0f, fN, 5), null, cz2Var, uu5Var, (i2 << 3) & 896, 2);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gj1(uedVar, cz2Var, i, (byte) 0);
        }
    }
}
