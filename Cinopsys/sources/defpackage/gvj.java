package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gvj extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ wvj w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gvj(wvj wvjVar, la3 la3Var) {
        super(la3Var);
        this.w = wvjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objR = this.w.r(null, this);
        return objR == jc3.q ? objR : new dcd(objR);
    }
}
