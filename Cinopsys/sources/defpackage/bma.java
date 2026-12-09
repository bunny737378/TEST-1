package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bma extends la3 {
    public String A;
    public String B;
    public String C;
    public za8 D;
    public boolean E;
    public boolean F;
    public /* synthetic */ Object G;
    public final /* synthetic */ nma H;
    public int I;
    public String v;
    public String w;
    public String x;
    public String y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bma(nma nmaVar, la3 la3Var) {
        super(la3Var);
        this.H = nmaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.G = obj;
        this.I |= Integer.MIN_VALUE;
        return this.H.d(this, null, null, null, null, null, null, false, false);
    }
}
