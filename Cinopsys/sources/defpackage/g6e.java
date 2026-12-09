package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g6e implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ut5 t;
    public final /* synthetic */ int u;

    public /* synthetic */ g6e(ut5 ut5Var, int i, byte b) {
        this.q = b;
        this.t = ut5Var;
        this.u = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        ut5 ut5Var = this.t;
        switch (b) {
            case 0:
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                ut5Var.p(Integer.valueOf(i), new xuf(ul8.R(Float.intBitsToFloat((int) (i53.H(dh7Var) >> 32))), (int) (dh7Var.a() >> 32)));
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ut5Var.p(Integer.valueOf(i), bool);
                break;
        }
        return woiVar;
    }
}
