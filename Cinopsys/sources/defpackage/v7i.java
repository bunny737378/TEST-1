package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v7i extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ x7i w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7i(x7i x7iVar, la3 la3Var) {
        super(la3Var);
        this.w = x7iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objB = this.w.b(null, 0, null, null, null, this);
        return objB == jc3.q ? objB : new dcd(objB);
    }
}
