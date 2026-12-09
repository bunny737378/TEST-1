package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lkc implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ pq6 t;

    public /* synthetic */ lkc(pq6 pq6Var, byte b) {
        this.q = b;
        this.t = pq6Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        pq6 pq6Var = this.t;
        switch (b) {
            case 0:
                pl3 pl3Var = (pl3) obj;
                pl3Var.getClass();
                if (pq6Var != null) {
                    ((pn6) pq6Var.t).j(pl3Var);
                }
                break;
            default:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                if (pq6Var != null) {
                    ((pn6) pq6Var.u).j(ujcVar);
                }
                break;
        }
        return woiVar;
    }
}
