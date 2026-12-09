package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class loc implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ fj3 t;
    public final /* synthetic */ nj3 u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ loc(fj3 fj3Var, nj3 nj3Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = fj3Var;
        this.u = nj3Var;
        this.v = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.v;
        nj3 nj3Var = this.u;
        fj3 fj3Var = this.t;
        switch (b) {
            case 0:
                fj3Var.i(nj3Var);
                e4aVar.setValue(Boolean.TRUE);
                break;
            default:
                fj3Var.i(nj3Var);
                e4aVar.setValue(Boolean.TRUE);
                break;
        }
        return woiVar;
    }
}
