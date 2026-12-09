package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class dwa {
    public static final z13 a = new z13(new x5a((byte) 12));

    public static final sr9 a(sr9 sr9Var) {
        return sr9Var.K(new ewa());
    }

    public static final vu b(uu5 uu5Var) {
        uu5Var.i0(282942128);
        wu wuVar = (wu) uu5Var.k(a);
        if (wuVar == null) {
            uu5Var.r(false);
            return null;
        }
        boolean zG = uu5Var.g(wuVar);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new vu(wuVar.a, wuVar.b, wuVar.c);
            uu5Var.t0(objT);
        }
        vu vuVar = (vu) objT;
        uu5Var.r(false);
        return vuVar;
    }
}
