package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qe1 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ re1 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qe1(re1 re1Var, la3 la3Var) {
        super(la3Var);
        this.w = re1Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(null, this);
    }
}
