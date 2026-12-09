package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class khf extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ lhf w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public khf(lhf lhfVar, la3 la3Var) {
        super(la3Var);
        this.w = lhfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objI = this.w.i(this);
        return objI == jc3.q ? objI : new dcd(objI);
    }
}
