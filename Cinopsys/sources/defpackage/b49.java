package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b49 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ d49 B;
    public int C;
    public String v;
    public String w;
    public String x;
    public Long y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b49(d49 d49Var, la3 la3Var) {
        super(la3Var);
        this.B = d49Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        Object objB = this.B.b(null, 0, null, null, null, this);
        return objB == jc3.q ? objB : new dcd(objB);
    }
}
