package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fci extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ sci w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fci(sci sciVar, la3 la3Var) {
        super(la3Var);
        this.w = sciVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objI = this.w.i(0L, this);
        return objI == jc3.q ? objI : new dcd(objI);
    }
}
