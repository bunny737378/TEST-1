package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z1i extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ b2i w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1i(b2i b2iVar, la3 la3Var) {
        super(la3Var);
        this.w = b2iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.k(0, this, null);
    }
}
