package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gkg implements et5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ rkg u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ kie w;
    public final /* synthetic */ wv0 x;

    public /* synthetic */ gkg(gt5 gt5Var, wv0 wv0Var, rkg rkgVar, kie kieVar, et5 et5Var) {
        this.t = gt5Var;
        this.x = wv0Var;
        this.u = rkgVar;
        this.w = kieVar;
        this.v = et5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        wv0 wv0Var = this.x;
        kie kieVar = this.w;
        et5 et5Var = this.v;
        rkg rkgVar = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                gt5Var.j(null);
                wv0 wv0Var2 = rkgVar.a;
                boolean z = rkgVar.c;
                wv0Var.getClass();
                wv0Var2.getClass();
                if (wv0Var != wv0Var2 && z) {
                    et5Var.b();
                } else {
                    kieVar.getClass();
                    i53.A(kieVar.Y, null, null, new sbe((byte) 4, (ja3) null, kieVar, wv0Var), 3);
                }
                break;
            default:
                gt5Var.j(null);
                if (!rkgVar.c) {
                    kieVar.k(wv0Var);
                } else {
                    et5Var.b();
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ gkg(gt5 gt5Var, rkg rkgVar, et5 et5Var, kie kieVar, wv0 wv0Var) {
        this.t = gt5Var;
        this.u = rkgVar;
        this.v = et5Var;
        this.w = kieVar;
        this.x = wv0Var;
    }
}
