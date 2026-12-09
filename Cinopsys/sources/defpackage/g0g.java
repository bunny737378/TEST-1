package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g0g implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ sui u;

    public /* synthetic */ g0g(gt5 gt5Var, sui suiVar, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = suiVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        sui suiVar = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(suiVar.d);
                break;
            case 1:
                gt5Var.j(new tzf(suiVar.d));
                break;
            case 2:
                gt5Var.j(new yzf(suiVar.d));
                break;
            default:
                gt5Var.j(new vzf(suiVar.d));
                break;
        }
        return woiVar;
    }
}
