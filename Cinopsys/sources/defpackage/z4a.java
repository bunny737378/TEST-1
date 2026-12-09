package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z4a implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qti t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ z4a(gt5 gt5Var, qti qtiVar, byte b) {
        this.q = b;
        this.u = gt5Var;
        this.t = qtiVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.u;
        qti qtiVar = this.t;
        switch (b) {
            case 0:
                uc2 uc2VarB = sqh.B(qtiVar);
                if (uc2VarB != null) {
                    gt5Var.j(uc2VarB);
                }
                break;
            case 1:
                uc2 uc2VarI = sqh.I(qtiVar);
                if (uc2VarI != null) {
                    gt5Var.j(uc2VarI);
                }
                break;
            case 2:
                uc2 uc2VarB2 = sqh.B(qtiVar);
                if (uc2VarB2 != null) {
                    gt5Var.j(uc2VarB2);
                }
                break;
            case 3:
                uc2 uc2VarI2 = sqh.I(qtiVar);
                if (uc2VarI2 != null) {
                    gt5Var.j(uc2VarI2);
                }
                break;
            case 4:
                uc2 uc2VarB3 = sqh.B(qtiVar);
                if (uc2VarB3 != null) {
                    gt5Var.j(uc2VarB3);
                }
                break;
            case 5:
                uc2 uc2VarI3 = sqh.I(qtiVar);
                if (uc2VarI3 != null) {
                    gt5Var.j(uc2VarI3);
                }
                break;
            case 6:
                gt5Var.j(qtiVar);
                break;
            case 7:
                gt5Var.j(Long.valueOf(qtiVar.a));
                break;
            case 8:
                uc2 uc2VarB4 = sqh.B(qtiVar);
                if (uc2VarB4 != null) {
                    gt5Var.j(uc2VarB4);
                }
                break;
            default:
                uc2 uc2VarI4 = sqh.I(qtiVar);
                if (uc2VarI4 != null) {
                    gt5Var.j(uc2VarI4);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ z4a(qti qtiVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = qtiVar;
        this.u = gt5Var;
    }
}
