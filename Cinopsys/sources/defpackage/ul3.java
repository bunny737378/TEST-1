package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ul3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ ujc u;

    public /* synthetic */ ul3(gt5 gt5Var, ujc ujcVar, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = ujcVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        ujc ujcVar = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(new zbd(ujcVar));
                break;
            default:
                gt5Var.j(new zbd(ujcVar));
                break;
        }
        return woiVar;
    }
}
