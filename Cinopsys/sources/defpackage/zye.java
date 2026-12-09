package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zye extends ojg implements ut5 {
    public final /* synthetic */ cte A;
    public boolean w;
    public final /* synthetic */ bze x;
    public final /* synthetic */ nx4 y;
    public final /* synthetic */ double z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zye(bze bzeVar, nx4 nx4Var, double d, cte cteVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = bzeVar;
        this.y = nx4Var;
        this.z = d;
        this.A = cteVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((zye) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new zye(this.x, this.y, this.z, this.A, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Integer numX;
        Integer numW;
        String strP;
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            bze bzeVar = this.x;
            lxc lxcVar = bzeVar.k;
            String str = bzeVar.F;
            nx4 nx4Var = this.y;
            int i = nx4Var.e;
            int i2 = nx4Var.a;
            double d = this.z;
            int iQ = ul8.Q(d);
            String str2 = nx4Var.f;
            cte cteVar = this.A;
            if (cteVar != null) {
                numW = h7e.W(cteVar);
                strP = h7e.P(cteVar);
                numX = h7e.X(cteVar);
            } else {
                numX = null;
                numW = null;
                strP = null;
            }
            Double d2 = new Double(d);
            if (d2.doubleValue() % 1.0d == 0.0d) {
                d2 = null;
            }
            this.w = true;
            Object objB = lxc.b(lxcVar, str, i, i2, iQ, str2, null, numW, strP, numX, d2, this, 2144);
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
        return woi.a;
    }
}
