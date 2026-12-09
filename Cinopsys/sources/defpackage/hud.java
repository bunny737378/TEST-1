package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hud extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ rud B;
    public int C;
    public rud v;
    public String w;
    public String x;
    public Integer y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hud(rud rudVar, la3 la3Var) {
        super(la3Var);
        this.B = rudVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return rud.g(this.B, null, 0, null, null, this);
    }
}
