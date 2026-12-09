package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l2k {
    public static final long a;

    static {
        xw2 xw2Var = uk4.t;
        a = bki.d0(1, yk4.MINUTES);
    }

    public static final String a(o37 o37Var, String str) {
        o37Var.getClass();
        long j = a;
        if (str != null) {
            if (xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                gu3 gu3Var = gu3.a;
                o37 o37VarE = gu3.E(str);
                if (o37VarE != null) {
                    o37 o37VarB = o37VarE.b(j);
                    if (o37Var.compareTo(o37VarE) <= 0) {
                        return o37VarB.toString();
                    }
                    xw2 xw2Var = uk4.t;
                    return ((o37) pv2.m0(o37VarB, o37Var.b(bki.d0(1, yk4.DAYS)))).toString();
                }
            }
        }
        return o37Var.b(j).toString();
    }
}
