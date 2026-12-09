package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class up2 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ bq2 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up2(bq2 bq2Var, la3 la3Var) {
        super(la3Var);
        this.w = bq2Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(null, null, this);
    }
}
