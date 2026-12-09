package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mgd extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ ngd w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mgd(ngd ngdVar, la3 la3Var) {
        super(la3Var);
        this.w = ngdVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.o(false, null, this);
    }
}
