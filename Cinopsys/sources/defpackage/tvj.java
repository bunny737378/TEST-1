package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tvj extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ wvj w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tvj(wvj wvjVar, la3 la3Var) {
        super(la3Var);
        this.w = wvjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objP = this.w.p(null, this);
        return objP == jc3.q ? objP : new dcd(objP);
    }
}
