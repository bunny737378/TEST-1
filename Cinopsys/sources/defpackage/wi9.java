package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wi9 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ yd9 t;
    public final /* synthetic */ et5 u;

    public /* synthetic */ wi9(yd9 yd9Var, et5 et5Var) {
        this.t = yd9Var;
        this.u = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.u;
        yd9 yd9Var = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    xg7.f(yd9Var, et5Var, uu5Var, 0);
                }
                break;
            default:
                num.getClass();
                xg7.f(yd9Var, et5Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ wi9(yd9 yd9Var, et5 et5Var, int i) {
        this.t = yd9Var;
        this.u = et5Var;
    }
}
