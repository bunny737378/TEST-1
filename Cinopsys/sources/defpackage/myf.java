package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class myf extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ nyf w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public myf(nyf nyfVar, la3 la3Var) {
        super(la3Var);
        this.w = nyfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.d(null, 0.0f, 0.0f, null, this);
    }
}
