package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dz6 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ fz6 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz6(fz6 fz6Var, la3 la3Var) {
        super(la3Var);
        this.w = fz6Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.f(null, this);
    }
}
