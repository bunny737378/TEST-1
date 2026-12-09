package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xmb extends la3 {
    public int A;
    public long v;
    public w10 w;
    public o1d x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ymb z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xmb(ymb ymbVar, la3 la3Var) {
        super(la3Var);
        this.z = ymbVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.b(0L, null, this);
    }
}
