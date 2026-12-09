package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eh6 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ yh6 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh6(yh6 yh6Var, la3 la3Var) {
        super(la3Var);
        this.w = yh6Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.b(false, this);
    }
}
