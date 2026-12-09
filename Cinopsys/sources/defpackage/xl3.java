package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xl3 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vl3 t;
    public final /* synthetic */ pl3 u;

    public /* synthetic */ xl3(vl3 vl3Var, pl3 pl3Var, byte b) {
        this.q = b;
        this.t = vl3Var;
        this.u = pl3Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        pl3 pl3Var = this.u;
        vl3 vl3Var = this.t;
        switch (b) {
            case 0:
                if (vl3Var != null) {
                    vl3Var.j(new ql3(new bcd(pl3Var)));
                }
                break;
            default:
                vl3Var.j(new ql3(new bcd(pl3Var)));
                break;
        }
        return woiVar;
    }
}
