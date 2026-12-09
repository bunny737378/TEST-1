package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i99 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ l99 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i99(l99 l99Var, la3 la3Var) {
        super(la3Var);
        this.w = l99Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.f(this);
    }
}
