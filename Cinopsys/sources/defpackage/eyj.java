package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eyj extends la3 {
    public int A;
    public long v;
    public long w;
    public lyj x;
    public /* synthetic */ Object y;
    public final /* synthetic */ lyj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eyj(lyj lyjVar, la3 la3Var) {
        super(la3Var);
        this.z = lyjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        Object objF = this.z.f(0L, this);
        return objF == jc3.q ? objF : new dcd(objF);
    }
}
