package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class la implements sg5 {
    public final /* synthetic */ float A;
    public final /* synthetic */ int B;
    public final /* synthetic */ float C;
    public final /* synthetic */ o1d q;
    public final /* synthetic */ az3 t;
    public final /* synthetic */ az3 u;
    public final /* synthetic */ hc3 v;
    public final /* synthetic */ x9 w;
    public final /* synthetic */ w81 x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ int z;

    public la(o1d o1dVar, az3 az3Var, az3 az3Var2, hc3 hc3Var, x9 x9Var, w81 w81Var, boolean z, int i, float f, int i2, float f2) {
        this.q = o1dVar;
        this.t = az3Var;
        this.u = az3Var2;
        this.v = hc3Var;
        this.w = x9Var;
        this.x = w81Var;
        this.y = z;
        this.z = i;
        this.A = f;
        this.B = i2;
        this.C = f2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [lc3, yb3] */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // defpackage.sg5
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object m(b35 b35Var, ja3 ja3Var) {
        ka kaVar;
        o1d o1dVar;
        az3 az3Var;
        b35 b35Var2;
        x9 x9Var;
        ?? r5;
        b35 b35Var3;
        o1d o1dVar2;
        p4g p4gVarA;
        if (ja3Var instanceof ka) {
            kaVar = (ka) ja3Var;
            int i = kaVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                kaVar.B = i - Integer.MIN_VALUE;
            } else {
                kaVar = new ka(this, ja3Var);
            }
        } else {
            kaVar = new ka(this, ja3Var);
        }
        ka kaVar2 = kaVar;
        Object objT = kaVar2.z;
        int i2 = kaVar2.B;
        hc3 hc3Var = this.v;
        x9 x9Var2 = this.w;
        if (i2 == 0) {
            d26.N(objT);
            o1dVar = this.q;
            u97 u97Var = (u97) o1dVar.q;
            if (u97Var != null) {
                u97Var.l(null);
            }
            if (e77.i(b35Var, b35.c)) {
                az3Var = this.t;
            } else {
                az3Var = e77.i(b35Var, b35.d) ? this.u : null;
            }
            if (az3Var != null) {
                p4gVarA = i53.A(hc3Var, null, lc3.v, new ha(x9Var2, b35Var, az3Var, (ja3) null), 1);
            } else {
                ay3 ay3Var = xc4.a;
                ia iaVar = new ia(this.x, this.y, b35Var, this.z, this.A, null, (byte) 0);
                kaVar2.v = b35Var;
                kaVar2.w = o1dVar;
                kaVar2.x = x9Var2;
                kaVar2.y = b35Var;
                kaVar2.B = 1;
                objT = i53.T(ay3Var, iaVar, kaVar2);
                jc3 jc3Var = jc3.q;
                if (objT == jc3Var) {
                    return jc3Var;
                }
                b35Var2 = b35Var;
                x9Var = x9Var2;
                r5 = 0;
                b35Var3 = b35Var2;
                o1dVar2 = o1dVar;
            }
            o1dVar.q = p4gVarA;
            return woi.a;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b35Var2 = kaVar2.y;
        x9Var = kaVar2.x;
        o1dVar2 = kaVar2.w;
        b35 b35Var4 = kaVar2.v;
        d26.N(objT);
        b35Var3 = b35Var4;
        r5 = 0;
        x9Var.p(b35Var2, objT);
        p4gVarA = i53.A(hc3Var, r5, r5, new ja(x9Var2, b35Var3, this.x, this.y, this.B, this.C, null), 3);
        o1dVar = o1dVar2;
        o1dVar.q = p4gVarA;
        return woi.a;
    }
}
