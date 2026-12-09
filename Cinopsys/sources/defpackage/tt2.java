package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tt2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ oei t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ tt2(oei oeiVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = oeiVar;
        this.u = gt5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        String strC;
        String strC2;
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.u;
        oei oeiVar = this.t;
        switch (b) {
            case 0:
                if (oeiVar != null && (strC = oeiVar.c()) != null && gt5Var != null) {
                    gt5Var.j(strC);
                }
                break;
            default:
                if (oeiVar != null && (strC2 = oeiVar.c()) != null && gt5Var != null) {
                    gt5Var.j(strC2);
                }
                break;
        }
        return woiVar;
    }
}
