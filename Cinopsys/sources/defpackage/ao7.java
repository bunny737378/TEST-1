package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ao7 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ do7 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao7(do7 do7Var, ja3 ja3Var) {
        super(ja3Var);
        this.w = do7Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.f(0, 0, this);
    }
}
