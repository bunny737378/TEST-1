package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j28 extends la3 {
    public String v;
    public /* synthetic */ Object w;
    public final /* synthetic */ g38 x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j28(g38 g38Var, la3 la3Var) {
        super(la3Var);
        this.x = g38Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        Object objE = this.x.e(null, this);
        return objE == jc3.q ? objE : new dcd(objE);
    }
}
