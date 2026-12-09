package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dx4 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ double B;
    public boolean w;
    public final /* synthetic */ fx4 x;
    public final /* synthetic */ hx4 y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx4(fx4 fx4Var, hx4 hx4Var, int i, int i2, double d, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = fx4Var;
        this.y = hx4Var;
        this.z = i;
        this.A = i2;
        this.B = d;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((dx4) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new dx4(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        final double d = this.B;
        fx4 fx4Var = this.x;
        if (!z) {
            d26.N(obj);
            lxc lxcVar = fx4Var.d;
            hx4 hx4Var = this.y;
            String str = hx4Var.a;
            int i = hx4Var.c;
            Double d2 = new Double(d);
            Double d3 = d2.doubleValue() % 1.0d == 0.0d ? null : d2;
            this.w = true;
            Object objB = lxc.b(lxcVar, str, i, this.z, this.A, null, null, null, null, null, d3, this, 3056);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        fx4Var.h.b(new dp(cp.w, this.A));
        final int i2 = this.z;
        fx4Var.w(new gt5() { // from class: cx4
            @Override // defpackage.gt5
            public final Object j(Object obj2) {
                hx4 hx4Var2 = (hx4) obj2;
                return hx4.a(hx4Var2, null, 0, hx4Var2.g.i(Integer.valueOf(i2), Double.valueOf(d)), null, null, null, null, 32703);
            }
        });
        return woi.a;
    }
}
