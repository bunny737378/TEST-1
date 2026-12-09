package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ls6 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ os6 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls6(os6 os6Var, la3 la3Var) {
        super(la3Var);
        this.w = os6Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(this);
    }
}
