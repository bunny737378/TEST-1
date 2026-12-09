package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class slf extends la3 {
    public int A;
    public String v;
    public int w;
    public long x;
    public /* synthetic */ Object y;
    public final /* synthetic */ d49 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public slf(d49 d49Var, la3 la3Var) {
        super(la3Var);
        this.z = d49Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        Object objB = this.z.b(null, 0, null, null, null, this);
        return objB == jc3.q ? objB : new dcd(objB);
    }
}
