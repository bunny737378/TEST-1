package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class aj2 {
    public static final t5h a = new t5h(0, 0, null, null, gn5.v, 0, 0, 0, 0, 0, null, null, 0, 16777183);
    public static final long b;
    public static final sr9 c;
    public static final long d;

    static {
        long jC = wl2.c(0.5f, -14411522243559424L);
        b = jC;
        c = v76.w(pr9.q, jC, qt.e);
        d = qt.D(16);
    }

    public static final void a(ued uedVar, final cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(1957181635);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(uedVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(null) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            bj2 bj2Var = hfd.c(hfd.b(uedVar, uu5Var)).e;
            bj2Var.getClass();
            final t5h t5hVarE = ted.d(uedVar, uu5Var).e(bj2Var.a);
            final sr9 sr9Var = bj2Var.b;
            sr9Var.getClass();
            w04 w04Var = (w04) uu5Var.k(x13.e);
            e6h e6hVar = bj2Var.c;
            e6hVar.getClass();
            final float fN = w04Var.N(e6hVar.a);
            Boolean bool = bj2Var.d;
            bool.getClass();
            cz1.f(uedVar, bool.booleanValue(), ul8.N(1968694299, new wt5() { // from class: yi2
                @Override // defpackage.wt5
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    int i3;
                    ued uedVar2 = (ued) obj;
                    sr9 sr9Var2 = (sr9) obj2;
                    uu5 uu5Var2 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    uedVar2.getClass();
                    sr9Var2.getClass();
                    if ((iIntValue & 6) == 0) {
                        i3 = (uu5Var2.g(uedVar2) ? 4 : 2) | iIntValue;
                    } else {
                        i3 = iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i3 |= uu5Var2.g(sr9Var2) ? 32 : 16;
                    }
                    byte b3 = 0;
                    if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
                        sr9 sr9VarF0 = leg.F0(sr9Var2.K(sr9Var), fN);
                        wa9 wa9VarC = tn1.c(xe8.u, false);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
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
                        tl8.P(akd.w, uu5Var2, sr9VarF1);
                        ((ifd) uu5Var2.k(jfd.a)).b.n(t5hVarE, ul8.N(-375984849, new zi2(cz2Var, uedVar2, b3), uu5Var2), uu5Var2, 48);
                        uu5Var2.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, (i2 & 14) | 384);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gj1(uedVar, cz2Var, i, b2);
        }
    }

    public static final void b(ued uedVar, String str, uu5 uu5Var, int i) {
        int i2;
        str.getClass();
        uu5Var.k0(-1183188838);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(uedVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(str) ? 32 : 16;
        }
        int i3 = i2 | 384;
        byte b2 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            a(uedVar, ul8.N(1557188131, new df2(str, b2), uu5Var), uu5Var, (i3 & 14) | 384 | ((i3 >> 3) & 112));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40((Object) uedVar, (Object) str, i, (byte) 5);
        }
    }
}
