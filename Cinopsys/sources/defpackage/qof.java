package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qof extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ rof w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qof(rof rofVar, la3 la3Var) {
        super(la3Var);
        this.w = rofVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objI = this.w.i(null, this);
        return objI == jc3.q ? objI : new dcd(objI);
    }
}
