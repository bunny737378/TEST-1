package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class db0 extends ojg implements xt5 {
    public /* synthetic */ boolean w;
    public final /* synthetic */ eb0 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db0(eb0 eb0Var, ja3 ja3Var) {
        super(5, ja3Var);
        this.x = eb0Var;
    }

    @Override // defpackage.xt5
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).getClass();
        ((Boolean) obj3).getClass();
        ((Number) obj4).intValue();
        db0 db0Var = new db0(this.x, (ja3) obj5);
        db0Var.w = zBooleanValue;
        return db0Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        d26.N(obj);
        return new bb0(this.x.b.b(), z);
    }
}
