package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k28 extends la3 {
    public int A;
    public /* synthetic */ Object B;
    public final /* synthetic */ g38 C;
    public int D;
    public String v;
    public String w;
    public String x;
    public String y;
    public m48 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k28(g38 g38Var, la3 la3Var) {
        super(la3Var);
        this.C = g38Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        Object objF = this.C.f(null, 0, null, null, null, this);
        return objF == jc3.q ? objF : new dcd(objF);
    }
}
