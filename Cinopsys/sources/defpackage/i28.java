package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i28 extends la3 {
    public String v;
    public /* synthetic */ Object w;
    public final /* synthetic */ g38 x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i28(g38 g38Var, la3 la3Var) {
        super(la3Var);
        this.x = g38Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        Object objD = this.x.d(null, this);
        return objD == jc3.q ? objD : new dcd(objD);
    }
}
