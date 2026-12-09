package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sf1 implements et5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ lqh t;
    public final /* synthetic */ hc3 u;

    public /* synthetic */ sf1(hc3 hc3Var, lqh lqhVar) {
        this.u = hc3Var;
        this.t = lqhVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        hc3 hc3Var = this.u;
        lqh lqhVar = this.t;
        ja3 ja3Var = null;
        byte b2 = 3;
        switch (b) {
            case 0:
                i53.A(hc3Var, null, null, new uf1(lqhVar, ja3Var, (byte) 0), 3);
                return Boolean.TRUE;
            default:
                if (lqhVar.b()) {
                    lqhVar.a();
                } else {
                    i53.A(hc3Var, null, null, new uf1(lqhVar, ja3Var, b2), 3);
                }
                return woi.a;
        }
    }

    public /* synthetic */ sf1(lqh lqhVar, hc3 hc3Var) {
        this.t = lqhVar;
        this.u = hc3Var;
    }
}
