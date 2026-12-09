package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mw4 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ gvc u;

    public /* synthetic */ mw4(gvc gvcVar, gt5 gt5Var) {
        this.q = (byte) 2;
        this.u = gvcVar;
        this.t = gt5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.t;
        gvc gvcVar = this.u;
        switch (b) {
            case 0:
                gt5Var.j(gvcVar);
                break;
            case 1:
                gt5Var.j(gvcVar);
                break;
            default:
                if (gvcVar != null) {
                    gt5Var.j(gvcVar);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ mw4(gt5 gt5Var, gvc gvcVar, byte b) {
        this.q = b;
        this.t = gt5Var;
        this.u = gvcVar;
    }
}
