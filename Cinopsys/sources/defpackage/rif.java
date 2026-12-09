package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rif extends la3 {
    public int A;
    public emf v;
    public gjf w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ gjf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rif(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.z = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.o(null, null, false, null, this);
    }
}
