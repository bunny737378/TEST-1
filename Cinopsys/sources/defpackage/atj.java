package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class atj extends la3 {
    public int A;
    public String v;
    public String w;
    public long x;
    public /* synthetic */ Object y;
    public final /* synthetic */ etj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atj(etj etjVar, la3 la3Var) {
        super(la3Var);
        this.z = etjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.s(null, null, null, this);
    }
}
