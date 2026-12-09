package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tk1 {
    public static final mp7 a;
    public static final fv7 b;

    static {
        ta1 ta1Var = new ta1((byte) 11);
        zk4 zk4Var = a86.a;
        a = new mp7(ta1Var);
        b = new fv7(bn1.O(new wl2(0L), new wl2(wl2.c(0.55f, -72057594037927936L))), null, 0L, 2139095040L);
    }

    public static final void a(String str, ea6 ea6Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        ea6Var.getClass();
        uu5Var2.k0(1386434229);
        int i2 = i | (uu5Var2.g(str) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            rg1 rg1Var = xe8.A;
            yn1 yn1Var = yn1.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(yn1Var.a(pr9Var, rg1Var), 1.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            tn1.a(0, uu5Var2, v76.v(gq4.Y(yn1Var.b(pr9Var), new j96(ea6Var, null, 6), a), b, null, 6));
            r4h.b(str, leg.I0(8.0f, 28.0f, 8.0f, 6.0f, pr9Var), -4294967296L, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.o, uu5Var, ((i2 >> 3) & 14) | 384, 24960, 110584);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c6((Object) str, (Object) ea6Var, i, (byte) 14);
        }
    }
}
