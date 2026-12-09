package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ex5 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ gx5 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex5(gx5 gx5Var, la3 la3Var) {
        super(la3Var);
        this.w = gx5Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.b(0, this, null);
    }
}
