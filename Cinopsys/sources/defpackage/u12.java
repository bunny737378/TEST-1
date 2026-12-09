package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u12 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ v12 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u12(v12 v12Var, la3 la3Var) {
        super(la3Var);
        this.w = v12Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.e(0, this, null);
    }
}
