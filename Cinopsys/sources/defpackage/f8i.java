package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f8i extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ j8i w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8i(j8i j8iVar, la3 la3Var) {
        super(la3Var);
        this.w = j8iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(null, null, null, this);
    }
}
