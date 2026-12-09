package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p65 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hc3 t;
    public final /* synthetic */ qx3 u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ p65(hc3 hc3Var, qx3 qx3Var, e4a e4aVar, byte b) {
        this.q = b;
        this.t = hc3Var;
        this.u = qx3Var;
        this.v = e4aVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        hc3 hc3Var = this.t;
        switch (b) {
            case 0:
                g75 g75Var = (g75) obj;
                g75Var.getClass();
                i53.A(hc3Var, null, null, new xg3(this.u, g75Var, this.v, null, (byte) 12), 3);
                break;
            default:
                z68 z68Var = (z68) obj;
                z68Var.getClass();
                i53.A(hc3Var, null, null, new it7(this.u, z68Var, this.v, null, (byte) 4), 3);
                break;
        }
        return woiVar;
    }
}
