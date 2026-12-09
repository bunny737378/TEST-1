package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d59 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ i59 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d59(i59 i59Var, la3 la3Var) {
        super(la3Var);
        this.w = i59Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objO = this.w.o(null, this);
        return objO == jc3.q ? objO : new dcd(objO);
    }
}
