package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a41 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ b41 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a41(b41 b41Var, la3 la3Var) {
        super(la3Var);
        this.w = b41Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.f(this);
    }
}
