package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lkg implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ i41 t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ et5 v;

    public /* synthetic */ lkg(i41 i41Var, gt5 gt5Var, et5 et5Var, int i, byte b) {
        this.q = b;
        this.t = i41Var;
        this.u = gt5Var;
        this.v = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.v;
        gt5 gt5Var = this.u;
        i41 i41Var = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                qkg.c(i41Var, gt5Var, et5Var, uu5Var, nal.K(1));
                break;
            default:
                qkg.e(i41Var, gt5Var, et5Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
