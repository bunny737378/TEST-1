package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class os1 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ ps1 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os1(ps1 ps1Var, ja3 ja3Var) {
        super(ja3Var);
        this.w = ps1Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.g(this);
    }
}
