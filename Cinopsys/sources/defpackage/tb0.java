package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tb0 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ wb0 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb0(wb0 wb0Var, la3 la3Var) {
        super(la3Var);
        this.w = wb0Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.b(null, this);
    }
}
