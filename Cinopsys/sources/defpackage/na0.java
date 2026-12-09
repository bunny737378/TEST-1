package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class na0 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ et5 u;

    public /* synthetic */ na0(et5 et5Var, gt5 gt5Var) {
        this.q = (byte) 3;
        this.u = et5Var;
        this.t = gt5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.t;
        et5 et5Var = this.u;
        switch (b) {
            case 0:
                gt5Var.j(et5Var);
                break;
            case 1:
                gt5Var.j(et5Var);
                break;
            case 2:
                gt5Var.j(yvd.a);
                et5Var.b();
                break;
            default:
                et5Var.b();
                gt5Var.j(wve.a);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ na0(gt5 gt5Var, et5 et5Var, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = et5Var;
    }
}
