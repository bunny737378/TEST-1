package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g77 extends xbd {
    public byte t;
    public final /* synthetic */ ut5 u;
    public final /* synthetic */ ja3 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g77(ja3 ja3Var, ja3 ja3Var2, ut5 ut5Var) {
        super(ja3Var);
        this.u = ut5Var;
        this.v = ja3Var2;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.t;
        if (b != 0) {
            if (b != 1) {
                ds.r("This coroutine had already completed");
                return null;
            }
            this.t = (byte) 2;
            d26.N(obj);
            return obj;
        }
        this.t = (byte) 1;
        d26.N(obj);
        ut5 ut5Var = this.u;
        ut5Var.getClass();
        bki.h(2, ut5Var);
        return ut5Var.p(this.v, this);
    }
}
