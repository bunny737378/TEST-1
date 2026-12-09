package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class zn2 {
    public static final bo2 a = new bo2(jn4.c, xe8.G);

    public static final bo2 a(ge0 ge0Var, pg1 pg1Var, uu5 uu5Var, int i) {
        if (ge0Var.equals(jn4.c) && pg1Var.equals(xe8.G)) {
            uu5Var.i0(-1446604504);
            uu5Var.r(false);
            return a;
        }
        uu5Var.i0(-1446550657);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && uu5Var.g(ge0Var)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !uu5Var.g(pg1Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objT = uu5Var.T();
        if (z3 || objT == a13.a) {
            objT = new bo2(ge0Var, pg1Var);
            uu5Var.t0(objT);
        }
        bo2 bo2Var = (bo2) objT;
        uu5Var.r(false);
        return bo2Var;
    }
}
