package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u7d extends ojg implements wt5 {
    public final /* synthetic */ kcc A;
    public /* synthetic */ xn7 w;
    public /* synthetic */ xn7 x;
    public final /* synthetic */ et5 y;
    public final /* synthetic */ b8d z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7d(et5 et5Var, b8d b8dVar, kcc kccVar, ja3 ja3Var) {
        super(4, ja3Var);
        this.y = et5Var;
        this.z = b8dVar;
        this.A = kccVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        b8d b8dVar = this.z;
        kcc kccVar = this.A;
        u7d u7dVar = new u7d(this.y, b8dVar, kccVar, (ja3) obj4);
        u7dVar.w = (xn7) obj2;
        u7dVar.x = (xn7) obj3;
        woi woiVar = woi.a;
        u7dVar.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        xn7 xn7Var = this.w;
        xn7 xn7Var2 = this.x;
        d26.N(obj);
        this.y.b();
        this.z.e(new j7d(this.A, xn7Var.a, xn7Var2.a));
        return woi.a;
    }
}
