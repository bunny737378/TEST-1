package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ll7 extends ojg implements ut5 {
    public final /* synthetic */ ml7 w;
    public final /* synthetic */ int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ll7(ml7 ml7Var, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = ml7Var;
        this.x = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        ll7 ll7Var = (ll7) v((ja3) obj2, (hqd) obj);
        woi woiVar = woi.a;
        ll7Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new ll7(this.w, this.x, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        d26.N(obj);
        this.w.l(this.x, 0, true);
        return woi.a;
    }
}
