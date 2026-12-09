package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qh1 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ki1 t;

    public /* synthetic */ qh1(ki1 ki1Var, byte b) {
        this.q = b;
        this.t = ki1Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        ki1 ki1Var = this.t;
        switch (b) {
            case 0:
                gt5 gt5Var = (gt5) obj;
                gt5Var.getClass();
                ki1Var.D(new ta1((byte) 5), gt5Var);
                break;
            case 1:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                p26 p26VarK = ki1Var.k();
                if (p26VarK != null) {
                    p26VarK.t(ujcVar);
                }
                break;
            default:
                gt5 gt5Var2 = (gt5) obj;
                gt5Var2.getClass();
                ki1Var.D(new ta1((byte) 5), gt5Var2);
                break;
        }
        return woiVar;
    }
}
