package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yzj extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ k0k w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yzj(k0k k0kVar, la3 la3Var) {
        super(la3Var);
        this.w = k0kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        Object objL = this.w.l(this);
        return objL == jc3.q ? objL : new dcd(objL);
    }
}
