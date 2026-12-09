package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pb implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ nb1 t;
    public final /* synthetic */ qb1 u;

    public /* synthetic */ pb(nb1 nb1Var, qb1 qb1Var, byte b) {
        this.q = b;
        this.t = nb1Var;
        this.u = qb1Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        qb1 qb1Var = this.u;
        nb1 nb1Var = this.t;
        switch (b) {
            case 0:
                nb1Var.c(qb1Var, x81.u, false);
                break;
            case 1:
                nb1Var.c(qb1Var, x81.t, false);
                break;
            default:
                nb1Var.c(qb1Var, x81.q, true);
                break;
        }
        return woiVar;
    }
}
