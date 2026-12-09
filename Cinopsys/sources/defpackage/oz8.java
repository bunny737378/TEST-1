package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oz8 extends la3 {
    public nui v;
    public /* synthetic */ Object w;
    public final /* synthetic */ qz8 x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz8(qz8 qz8Var, la3 la3Var) {
        super(la3Var);
        this.x = qz8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        Object objI = this.x.i(this);
        return objI == jc3.q ? objI : new dcd(objI);
    }
}
