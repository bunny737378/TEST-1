package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lp2 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ String v;

    public /* synthetic */ lp2(et5 et5Var, gt5 gt5Var, String str) {
        this.t = et5Var;
        this.u = gt5Var;
        this.v = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.v;
        gt5 gt5Var = this.u;
        et5 et5Var = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                cz1.m(str, gt5Var, et5Var, (uu5) obj, nal.K(385));
                break;
            default:
                Integer num = (Integer) obj;
                num.intValue();
                lrc lrcVar = (lrc) obj2;
                lrcVar.getClass();
                et5Var.b();
                gt5Var.j(new vrc(str, num, lrcVar));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ lp2(String str, gt5 gt5Var, et5 et5Var, int i) {
        this.v = str;
        this.u = gt5Var;
        this.t = et5Var;
    }
}
