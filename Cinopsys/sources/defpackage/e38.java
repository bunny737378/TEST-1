package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e38 extends la3 {
    public int A;
    public String v;
    public String w;
    public int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ g38 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e38(g38 g38Var, la3 la3Var) {
        super(la3Var);
        this.z = g38Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        Object objS = this.z.s(null, this);
        return objS == jc3.q ? objS : new dcd(objS);
    }
}
