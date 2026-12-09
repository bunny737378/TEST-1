package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l2j extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ v2j w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2j(v2j v2jVar, la3 la3Var) {
        super(la3Var);
        this.w = v2jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.n(null, this);
    }
}
