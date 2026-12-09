package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bz0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hw0 t;

    public /* synthetic */ bz0(hw0 hw0Var) {
        this.q = (byte) 0;
        this.t = hw0Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        hw0 hw0Var = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    dbg.l(hw0Var, uu5Var, 0);
                }
                break;
            case 1:
                num.getClass();
                dbg.l(hw0Var, uu5Var, nal.K(1));
                break;
            case 2:
                num.getClass();
                dbg.l(hw0Var, uu5Var, nal.K(1));
                break;
            default:
                num.getClass();
                dbg.q(hw0Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ bz0(hw0 hw0Var, int i, byte b) {
        this.q = b;
        this.t = hw0Var;
    }
}
