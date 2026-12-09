package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yl7 extends rr9 implements qh7 {
    public static final wl7 J = new wl7();
    public zl7 G;
    public p26 H;
    public dsa I;

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        lib libVarI = sa9Var.I(j);
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new p0(libVarI, (byte) 6));
    }

    public final boolean t1(ul7 ul7Var, int i) {
        if (!hoe.B(i, 5) && !hoe.B(i, 6)) {
            if (hoe.B(i, 3) || hoe.B(i, 4)) {
                if (this.I != dsa.q) {
                }
            } else if (!hoe.B(i, 1) && !hoe.B(i, 2)) {
                ds.r("Lazy list does not support beyond bounds layout for the specified direction");
                return false;
            }
            if (u1(i)) {
            }
        } else if (this.I != dsa.t) {
            if (u1(i) ? ul7Var.a > 0 : ul7Var.b < this.G.b() - 1) {
                return true;
            }
        }
        return false;
    }

    public final boolean u1(int i) {
        if (hoe.B(i, 1)) {
            return false;
        }
        if (hoe.B(i, 2)) {
            return true;
        }
        if (hoe.B(i, 5)) {
            return false;
        }
        if (hoe.B(i, 6)) {
            return true;
        }
        if (hoe.B(i, 3)) {
            int iOrdinal = rn3.S(this).S.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal == 1) {
                return true;
            }
            qp3.c();
            return false;
        }
        if (!hoe.B(i, 4)) {
            ds.r("Lazy list does not support beyond bounds layout for the specified direction");
            return false;
        }
        int iOrdinal2 = rn3.S(this).S.ordinal();
        if (iOrdinal2 == 0) {
            return true;
        }
        if (iOrdinal2 == 1) {
            return false;
        }
        qp3.c();
        return false;
    }
}
