package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i0k extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ k0k B;
    public int C;
    public String v;
    public rl5 w;
    public x0g x;
    public Object y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0k(k0k k0kVar, la3 la3Var) {
        super(la3Var);
        this.B = k0kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        Object objM = this.B.m(null, this);
        return objM == jc3.q ? objM : new dcd(objM);
    }
}
