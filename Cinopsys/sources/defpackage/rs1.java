package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class rs1 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ us1 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs1(us1 us1Var, la3 la3Var) {
        super(la3Var);
        this.w = us1Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(this);
    }
}
