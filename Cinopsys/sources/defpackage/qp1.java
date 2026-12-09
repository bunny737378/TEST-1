package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qp1 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ rp1 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp1(rp1 rp1Var, la3 la3Var) {
        super(la3Var);
        this.w = rp1Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objH = this.w.H(null, 0, 0L, this);
        return objH == jc3.q ? objH : new j42(objH);
    }
}
