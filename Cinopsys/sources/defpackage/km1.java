package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class km1 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hc3 t;
    public final /* synthetic */ xqe u;

    public /* synthetic */ km1(xqe xqeVar, hc3 hc3Var) {
        this.q = (byte) 0;
        this.u = xqeVar;
        this.t = hc3Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        xqe xqeVar = this.u;
        hc3 hc3Var = this.t;
        switch (b) {
            case 0:
                if (((Boolean) xqeVar.c.j(yqe.u)).booleanValue()) {
                    i53.A(hc3Var, null, null, new sa0(xqeVar, null, (byte) 6), 3);
                }
                break;
            case 1:
                i53.A(hc3Var, null, null, new sa0(xqeVar, null, (byte) 11), 3);
                break;
            default:
                i53.A(hc3Var, null, null, new sa0(xqeVar, null, (byte) 12), 3);
                break;
        }
        return Boolean.TRUE;
    }

    public /* synthetic */ km1(hc3 hc3Var, xqe xqeVar, byte b) {
        this.q = b;
        this.t = hc3Var;
        this.u = xqeVar;
    }
}
