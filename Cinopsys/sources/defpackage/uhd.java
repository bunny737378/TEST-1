package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class uhd {
    public static final xhd a = new xhd(jn4.a, xe8.D);

    public static final xhd a(de0 de0Var, qg1 qg1Var, uu5 uu5Var, int i) {
        if (e77.i(de0Var, jn4.a) && e77.i(qg1Var, xe8.D)) {
            uu5Var.i0(-1073830487);
            uu5Var.r(false);
            return a;
        }
        uu5Var.i0(-1073779616);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && uu5Var.g(de0Var)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !uu5Var.g(qg1Var)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objT = uu5Var.T();
        if (z3 || objT == a13.a) {
            objT = new xhd(de0Var, qg1Var);
            uu5Var.t0(objT);
        }
        xhd xhdVar = (xhd) objT;
        uu5Var.r(false);
        return xhdVar;
    }
}
