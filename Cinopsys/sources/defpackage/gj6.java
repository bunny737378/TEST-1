package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gj6 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ gj6(gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = gt5Var2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.u;
        gt5 gt5Var2 = this.t;
        switch (b) {
            case 0:
                qh9 qh9Var = (qh9) obj;
                qh9Var.getClass();
                if (qh9Var.b != wh9.t) {
                    gt5Var.j(qh9Var);
                } else {
                    gt5Var2.j(qh9Var);
                }
                break;
            case 1:
                obj.getClass();
                if (gt5Var2 != null) {
                    gt5Var2.j(obj);
                }
                gt5Var.j(obj);
                break;
            case 2:
                gt5Var2.j(obj);
                gt5Var.j(obj);
                break;
            default:
                gt5Var2.j(obj);
                gt5Var.j(obj);
                break;
        }
        return woiVar;
    }
}
