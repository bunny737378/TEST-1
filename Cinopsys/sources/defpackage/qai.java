package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qai extends la3 {
    public int A;
    public Integer v;
    public int w;
    public int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ obi z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qai(obi obiVar, la3 la3Var) {
        super(la3Var);
        this.z = obiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.g(0, 0, this, null, null);
    }
}
