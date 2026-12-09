package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uje implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ vke t;
    public final /* synthetic */ fz1 u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ uje(vke vkeVar, fz1 fz1Var, gt5 gt5Var) {
        this.t = vkeVar;
        this.u = fz1Var;
        this.v = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.v;
        fz1 fz1Var = this.u;
        vke vkeVar = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else if (vkeVar instanceof rke) {
                    uu5Var.i0(1649333311);
                    fke.m((rke) vkeVar, fz1Var, gt5Var, uu5Var, 0);
                    uu5Var.r(false);
                } else {
                    if (!(vkeVar instanceof lke)) {
                        throw q8k.g(1649331715, uu5Var, false);
                    }
                    uu5Var.i0(1649335766);
                    fke.g((lke) vkeVar, fz1Var, uu5Var, 0);
                    uu5Var.r(false);
                }
                return woiVar;
            default:
                num.getClass();
                fke.k(vkeVar, fz1Var, gt5Var, uu5Var, nal.K(1));
                return woiVar;
        }
    }

    public /* synthetic */ uje(vke vkeVar, fz1 fz1Var, gt5 gt5Var, int i) {
        this.t = vkeVar;
        this.u = fz1Var;
        this.v = gt5Var;
    }
}
