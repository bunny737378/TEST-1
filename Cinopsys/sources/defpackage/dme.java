package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dme implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ az1 t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ dme(az1 az1Var, gt5 gt5Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = az1Var;
        this.u = gt5Var;
        this.v = e4aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.v;
        gt5 gt5Var = this.u;
        az1 az1Var = this.t;
        switch (b) {
            case 0:
                az1Var.a(gt5Var, new ixa(e4aVar, (byte) 27), true);
                break;
            default:
                az1Var.a(gt5Var, new ixa(e4aVar, (byte) 28), false);
                break;
        }
        return woiVar;
    }
}
