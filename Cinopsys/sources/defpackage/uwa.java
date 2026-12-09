package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uwa implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ gt5 t;
    public final /* synthetic */ et5 u;

    public /* synthetic */ uwa(et5 et5Var, gt5 gt5Var) {
        this.u = et5Var;
        this.t = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.u;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                num.intValue();
                lrc lrcVar = (lrc) obj2;
                lrcVar.getClass();
                et5Var.b();
                gt5Var.j(new vrc(null, num, lrcVar));
                break;
            default:
                ((Integer) obj2).getClass();
                a7e.r(gt5Var, et5Var, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ uwa(gt5 gt5Var, et5 et5Var, int i) {
        this.t = gt5Var;
        this.u = et5Var;
    }
}
