package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yti implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ fui t;
    public final /* synthetic */ qti u;

    public /* synthetic */ yti(fui fuiVar, qti qtiVar, byte b) {
        this.q = b;
        this.t = fuiVar;
        this.u = qtiVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        mr2 lr2Var;
        byte b = this.q;
        fui fuiVar = this.t;
        woi woiVar = woi.a;
        qti qtiVar = this.u;
        switch (b) {
            case 0:
                fuiVar.g(qtiVar.a);
                break;
            case 1:
                fuiVar.g(qtiVar.a);
                break;
            default:
                fui fuiVar2 = this.t;
                fuiVar2.getClass();
                long j = qtiVar.a;
                boolean zContainsKey = ((aui) fuiVar2.i.getValue()).h.containsKey(Long.valueOf(j));
                uc2 uc2VarI = sqh.I(qtiVar);
                if (uc2VarI instanceof bu9) {
                    lr2Var = new ir2(((bu9) uc2VarI).a);
                } else if (uc2VarI instanceof vre) {
                    lr2Var = new kr2(((vre) uc2VarI).a);
                } else if (uc2VarI instanceof gud) {
                    gud gudVar = (gud) uc2VarI;
                    lr2Var = new jr2(gudVar.a, gudVar.b);
                } else if (uc2VarI instanceof ot4) {
                    ot4 ot4Var = (ot4) uc2VarI;
                    lr2Var = new hr2(ot4Var.b, ot4Var.c, ot4Var.a);
                } else if (uc2VarI instanceof vw7) {
                    vw7 vw7Var = (vw7) uc2VarI;
                    lr2Var = new lr2(vw7Var.a, vw7Var.b);
                } else {
                    lr2Var = null;
                }
                if (lr2Var == null) {
                    lr2Var = new ir2(String.valueOf(qtiVar.k));
                }
                i53.A(e9e.r(fuiVar2), null, null, new eui(zContainsKey, fuiVar2, lr2Var, j, null), 3);
                break;
        }
        return woiVar;
    }
}
