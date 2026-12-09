package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rme extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ tme w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rme(tme tmeVar, la3 la3Var) {
        super(la3Var);
        this.w = tmeVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.f(null, this);
    }
}
