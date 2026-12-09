package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e8g implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ xs9 t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ t8g v;

    public /* synthetic */ e8g(xs9 xs9Var, gt5 gt5Var, t8g t8gVar) {
        this.t = xs9Var;
        this.u = gt5Var;
        this.v = t8gVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        t8g t8gVar = this.v;
        gt5 gt5Var = this.u;
        xs9 xs9Var = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                s6e.k(xs9Var, gt5Var, t8gVar, uu5Var, nal.K(1));
                break;
            default:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    s6e.k(xs9Var, gt5Var, t8gVar, uu5Var, 0);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ e8g(xs9 xs9Var, gt5 gt5Var, t8g t8gVar, int i) {
        this.t = xs9Var;
        this.u = gt5Var;
        this.v = t8gVar;
    }
}
