package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class di6 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ ki6 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di6(ki6 ki6Var, la3 la3Var) {
        super(la3Var);
        this.w = ki6Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.e(null, 0, null, null, false, this);
    }
}
