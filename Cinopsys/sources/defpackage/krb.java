package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class krb extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ mrb w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public krb(mrb mrbVar, la3 la3Var) {
        super(la3Var);
        this.w = mrbVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        this.w.b(this);
        return jc3.q;
    }
}
