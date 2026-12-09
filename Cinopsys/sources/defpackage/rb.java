package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rb implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qb1 t;
    public final /* synthetic */ nb1 u;

    public /* synthetic */ rb(qb1 qb1Var, nb1 nb1Var, int i, byte b) {
        this.q = b;
        this.t = qb1Var;
        this.u = nb1Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        nb1 nb1Var = this.u;
        qb1 qb1Var = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                u6e.n(qb1Var, nb1Var, uu5Var, nal.K(1));
                break;
            default:
                ac.d(qb1Var, nb1Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
