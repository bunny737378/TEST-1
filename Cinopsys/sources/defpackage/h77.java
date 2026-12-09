package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h77 extends la3 {
    public byte v;
    public final /* synthetic */ ut5 w;
    public final /* synthetic */ ja3 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h77(ja3 ja3Var, yb3 yb3Var, ut5 ut5Var, ja3 ja3Var2) {
        super(ja3Var, yb3Var);
        this.w = ut5Var;
        this.x = ja3Var2;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.v;
        if (b != 0) {
            if (b != 1) {
                ds.r("This coroutine had already completed");
                return null;
            }
            this.v = (byte) 2;
            d26.N(obj);
            return obj;
        }
        this.v = (byte) 1;
        d26.N(obj);
        ut5 ut5Var = this.w;
        ut5Var.getClass();
        bki.h(2, ut5Var);
        return ut5Var.p(this.x, this);
    }
}
