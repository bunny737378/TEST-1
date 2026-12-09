package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qxd implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ nx4 u;

    public /* synthetic */ qxd(gt5 gt5Var, nx4 nx4Var, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = nx4Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        nx4 nx4Var = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(new twd(nx4Var.a));
                break;
            case 1:
                gt5Var.j(new uvd(nx4Var.a));
                break;
            case 2:
                gt5Var.j(nx4Var);
                break;
            default:
                gt5Var.j(nx4Var);
                break;
        }
        return woiVar;
    }
}
