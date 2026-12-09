package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dxb extends la3 {
    public nui v;
    public /* synthetic */ Object w;
    public final /* synthetic */ ixb x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dxb(ixb ixbVar, la3 la3Var) {
        super(la3Var);
        this.x = ixbVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        Object objD = this.x.d(this);
        return objD == jc3.q ? objD : new dcd(objD);
    }
}
