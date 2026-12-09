package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zi2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ cz2 t;
    public final /* synthetic */ ued u;

    public /* synthetic */ zi2(cz2 cz2Var, ued uedVar, byte b) {
        this.q = b;
        this.t = cz2Var;
        this.u = uedVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        ued uedVar = this.u;
        cz2 cz2Var = this.t;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    cz2Var.g(uedVar, uu5Var, 0);
                }
                break;
            default:
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    cz2Var.g(uedVar, uu5Var, 0);
                }
                break;
        }
        return woiVar;
    }
}
