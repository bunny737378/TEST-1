package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t7i extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ x7i w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7i(x7i x7iVar, la3 la3Var) {
        super(la3Var);
        this.w = x7iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objC = this.w.c(null, this);
        return objC == jc3.q ? objC : new dcd(objC);
    }
}
