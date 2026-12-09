package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class hqe {
    public static final x3g a = ayc.e0(0.0f, 400.0f, dtk.C, 1);
    public static final y3a b = new y3a();

    public static final void a(sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(646379026);
        int i2 = i | 6;
        byte b2 = 1;
        byte b3 = 18;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            b(ul8.N(1948801580, new zjc(pr9Var, cz2Var, b2), uu5Var), uu5Var, 6);
            sr9Var = pr9Var;
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new oa0(b3, i, cz2Var, sr9Var);
        }
    }

    public static final void b(cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(1908320054);
        byte b2 = 0;
        if (uu5Var.Y(i & 1, (i & 3) != 2)) {
            e9e.c(ul8.N(2062852661, new fqe(cz2Var, b2), uu5Var), uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new h26(cz2Var, i, (byte) 5);
        }
    }
}
