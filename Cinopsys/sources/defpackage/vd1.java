package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class vd1 extends la3 {
    public int A;
    public Object v;
    public Object w;
    public int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ngd z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd1(ngd ngdVar, la3 la3Var) {
        super(la3Var);
        this.z = ngdVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.d(null, this);
    }
}
