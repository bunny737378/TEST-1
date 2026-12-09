package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gk9 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ ut5 t;
    public final /* synthetic */ ut5 u;
    public final /* synthetic */ cz2 v;

    public /* synthetic */ gk9(ut5 ut5Var, cz2 cz2Var, ut5 ut5Var2) {
        this.t = ut5Var;
        this.v = cz2Var;
        this.u = ut5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        cz2 cz2Var = this.v;
        ut5 ut5Var = this.u;
        ut5 ut5Var2 = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    sr9 sr9VarJ0 = leg.J0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), ut5Var2 != null ? 12.0f : 0.0f, 0.0f, cz2Var != null ? 12.0f : 0.0f, 0.0f, 10);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    ut5Var.p(uu5Var, 0);
                    uu5Var.r(true);
                }
                break;
            default:
                num.getClass();
                fcb.s(ut5Var2, ut5Var, cz2Var, uu5Var, nal.K(24577));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ gk9(ut5 ut5Var, ut5 ut5Var2, cz2 cz2Var, int i) {
        this.t = ut5Var;
        this.u = ut5Var2;
        this.v = cz2Var;
    }
}
