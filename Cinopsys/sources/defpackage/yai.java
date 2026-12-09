package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yai extends la3 {
    public int A;
    public String v;
    public Integer w;
    public int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ obi z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yai(obi obiVar, la3 la3Var) {
        super(la3Var);
        this.z = obiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.o(0, this, null, null);
    }
}
