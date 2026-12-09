package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sa4 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ yb4 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa4(yb4 yb4Var, la3 la3Var) {
        super(la3Var);
        this.w = yb4Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.c(false, this);
    }
}
