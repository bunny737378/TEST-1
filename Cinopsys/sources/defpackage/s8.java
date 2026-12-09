package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s8 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ t8 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(t8 t8Var, la3 la3Var) {
        super(la3Var);
        this.w = t8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.d(0, this, null);
    }
}
