package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tg1 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lke t;
    public final /* synthetic */ fz1 u;

    public /* synthetic */ tg1(lke lkeVar, fz1 fz1Var, int i, byte b) {
        this.q = b;
        this.t = lkeVar;
        this.u = fz1Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        fz1 fz1Var = this.u;
        lke lkeVar = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                k2g.j(lkeVar, fz1Var, uu5Var, nal.K(1));
                break;
            case 1:
                dbb.j(lkeVar, fz1Var, uu5Var, nal.K(1));
                break;
            case 2:
                fke.g(lkeVar, fz1Var, uu5Var, nal.K(1));
                break;
            default:
                g9h.i(lkeVar, fz1Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
