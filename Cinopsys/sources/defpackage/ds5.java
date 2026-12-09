package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ds5 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ eg u;

    public /* synthetic */ ds5(gt5 gt5Var, eg egVar, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = egVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        eg egVar = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(egVar);
                break;
            default:
                gt5Var.j(egVar.b.a);
                break;
        }
        return woiVar;
    }
}
