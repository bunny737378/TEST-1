package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pp1 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ rp1 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pp1(rp1 rp1Var, la3 la3Var) {
        super(la3Var);
        this.w = rp1Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objG = rp1.G(this.w, this);
        return objG == jc3.q ? objG : new j42(objG);
    }
}
