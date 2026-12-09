package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x71 {
    public static final List a;
    public static final List b;

    static {
        w81 w81Var = w81.t;
        w81 w81Var2 = w81.u;
        w81 w81Var3 = w81.v;
        w81 w81Var4 = w81.A;
        a = bn1.O(w81Var, w81Var2, w81Var3, w81Var4);
        b = bn1.O(w81Var, w81Var2, w81Var3, w81.w, w81.x, w81.y, w81.z, w81Var4);
    }

    public static final w81 a(s6 s6Var, int i) {
        List listN;
        s6Var.getClass();
        int size = s6Var.q.size();
        if (size == 1) {
            listN = bn1.N(w81.v);
        } else if (size == 4) {
            listN = a;
        } else {
            if (size != 8) {
                ds.r(bjb.n("A badge ladder has 1, 4 or 8 levels, not ", size));
                return null;
            }
            listN = b;
        }
        if (i <= 0) {
            return w81.B;
        }
        int i2 = i - 1;
        int iG = bn1.G(listN);
        if (i2 > iG) {
            i2 = iG;
        }
        return (w81) listN.get(i2);
    }

    public static final w81 b(ae0 ae0Var, qb1 qb1Var) {
        ae0Var.getClass();
        qb1Var.getClass();
        return qb1Var.c != z8h.q ? w81.B : a(qb1Var.a, qb1Var.b);
    }
}
