package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iz8 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ qz8 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz8(qz8 qz8Var, la3 la3Var) {
        super(la3Var);
        this.w = qz8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objR = this.w.r(null, this);
        return objR == jc3.q ? objR : new dcd(objR);
    }
}
