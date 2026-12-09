package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tl3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ pl3 u;

    public /* synthetic */ tl3(gt5 gt5Var, pl3 pl3Var, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = pl3Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        pl3 pl3Var = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(new bcd(pl3Var));
                break;
            default:
                gt5Var.j(new bcd(pl3Var));
                break;
        }
        return woiVar;
    }
}
