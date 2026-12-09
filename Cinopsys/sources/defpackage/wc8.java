package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class wc8 {
    public static final zk4 a = new zk4(new za7((byte) 11), (byte) 0);

    public static final void a(puc pucVar, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5Var.k0(1696479241);
        int i2 = i | 2;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                uu5Var2 = uu5Var;
                pucVar = (puc) d26.R(r1d.a(puc.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var2);
            } else {
                uu5Var.b0();
                uu5Var2 = uu5Var;
            }
            uu5Var2.s();
            ick.c(a.a((ouc) zsk.B(pucVar.c, uu5Var2).getValue()), cz2Var, uu5Var2, 56);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new oa0((byte) 14, i, cz2Var, pucVar);
        }
    }
}
