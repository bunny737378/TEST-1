package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l69 extends la3 {
    public int A;
    public cag v;
    public n49 w;
    public int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ m69 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l69(m69 m69Var, la3 la3Var) {
        super(la3Var);
        this.z = m69Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        Object objI = this.z.i(null, this);
        return objI == jc3.q ? objI : new dcd(objI);
    }
}
