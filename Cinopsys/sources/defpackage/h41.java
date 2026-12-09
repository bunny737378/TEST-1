package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h41 extends ojg implements ut5 {
    public /* synthetic */ boolean w;

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        h41 h41Var = new h41(2, (ja3) obj2);
        h41Var.w = zBooleanValue;
        return h41Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        h41 h41Var = new h41(2, ja3Var);
        h41Var.w = ((Boolean) obj).booleanValue();
        return h41Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        d26.N(obj);
        return Boolean.valueOf(z);
    }
}
