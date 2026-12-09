package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z5e implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ cz2 t;
    public final /* synthetic */ cz2 u;
    public final /* synthetic */ s1b v;

    public /* synthetic */ z5e(cz2 cz2Var, cz2 cz2Var2, s1b s1bVar) {
        this.t = cz2Var;
        this.u = cz2Var2;
        this.v = s1bVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        s1b s1bVar = this.v;
        cz2 cz2Var = this.u;
        cz2 cz2Var2 = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    c6e.q(cz2Var2, cz2Var, s1bVar, uu5Var, 0);
                }
                break;
            default:
                num.getClass();
                c6e.q(cz2Var2, cz2Var, s1bVar, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ z5e(cz2 cz2Var, cz2 cz2Var2, s1b s1bVar, int i) {
        this.t = cz2Var;
        this.u = cz2Var2;
        this.v = s1bVar;
    }
}
