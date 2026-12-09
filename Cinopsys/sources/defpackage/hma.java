package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hma extends la3 {
    public int A;
    public /* synthetic */ Object B;
    public final /* synthetic */ nma C;
    public int D;
    public String v;
    public wh9 w;
    public String x;
    public za8 y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hma(nma nmaVar, la3 la3Var) {
        super(la3Var);
        this.C = nmaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.m(this, null, null, null);
    }
}
