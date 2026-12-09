package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h59 extends la3 {
    public final /* synthetic */ i59 A;
    public int B;
    public String v;
    public rl5 w;
    public x0g x;
    public Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h59(i59 i59Var, la3 la3Var) {
        super(la3Var);
        this.A = i59Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        Object objM = this.A.m(null, this);
        return objM == jc3.q ? objM : new dcd(objM);
    }
}
