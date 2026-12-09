package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dwh extends la3 {
    public final /* synthetic */ gwh A;
    public int B;
    public String v;
    public Integer w;
    public String x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dwh(gwh gwhVar, la3 la3Var) {
        super(la3Var);
        this.A = gwhVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.w(0, this, null, null);
    }
}
