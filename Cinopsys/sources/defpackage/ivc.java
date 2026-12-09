package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ivc implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ evc t;
    public final /* synthetic */ mx6 u;
    public final /* synthetic */ Integer v;
    public final /* synthetic */ gt5 w;

    public /* synthetic */ ivc(evc evcVar, mx6 mx6Var, Integer num, gt5 gt5Var) {
        this.t = evcVar;
        this.u = mx6Var;
        this.v = num;
        this.w = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    aab.D(this.t, this.u, this.v, this.w, uu5Var, 0);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                aab.D(this.t, this.u, this.v, this.w, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ivc(evc evcVar, mx6 mx6Var, Integer num, gt5 gt5Var, int i) {
        this.t = evcVar;
        this.u = mx6Var;
        this.v = num;
        this.w = gt5Var;
    }
}
