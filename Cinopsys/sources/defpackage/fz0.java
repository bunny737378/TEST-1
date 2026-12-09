package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fz0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;
    public final /* synthetic */ int u;

    public /* synthetic */ fz0(int i, et5 et5Var) {
        this.q = (byte) 2;
        this.u = i;
        this.t = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.t;
        int i = this.u;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                dbg.p(i, et5Var, uu5Var, nal.K(1));
                break;
            case 1:
                num.intValue();
                yy1.f(et5Var, uu5Var, nal.K(i | 1));
                break;
            case 2:
                int iIntValue = num.intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    aab.o(i, et5Var, null, uu5Var, 0);
                }
                break;
            case 3:
                num.intValue();
                h6e.G(et5Var, uu5Var, nal.K(i | 1));
                break;
            default:
                num.getClass();
                lri.d(i, et5Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ fz0(int i, et5 et5Var, int i2, byte b) {
        this.q = b;
        this.u = i;
        this.t = et5Var;
    }

    public /* synthetic */ fz0(et5 et5Var, int i, byte b) {
        this.q = b;
        this.t = et5Var;
        this.u = i;
    }
}
