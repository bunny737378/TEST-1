package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x49 extends la3 {
    public String v;
    public /* synthetic */ Object w;
    public final /* synthetic */ i59 x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x49(i59 i59Var, la3 la3Var) {
        super(la3Var);
        this.x = i59Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        Object objG = this.x.g(null, this);
        return objG == jc3.q ? objG : new dcd(objG);
    }
}
