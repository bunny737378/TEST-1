package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pw1 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ tw1 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw1(tw1 tw1Var, la3 la3Var) {
        super(la3Var);
        this.w = tw1Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.g(this, null, null, null);
    }
}
