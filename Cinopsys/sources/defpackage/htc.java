package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class htc extends ybd implements ut5 {
    public final /* synthetic */ gt5 A;
    public final /* synthetic */ yz B;
    public final /* synthetic */ yz C;
    public final /* synthetic */ ok5 D;
    public k1d u;
    public byte v;
    public /* synthetic */ Object w;
    public final /* synthetic */ h97 x;
    public final /* synthetic */ h97 y;
    public final /* synthetic */ hc3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public htc(h97 h97Var, h97 h97Var2, hc3 hc3Var, gt5 gt5Var, yz yzVar, yz yzVar2, ok5 ok5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = h97Var;
        this.y = h97Var2;
        this.z = hc3Var;
        this.A = gt5Var;
        this.B = yzVar;
        this.C = yzVar2;
        this.D = ok5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((htc) v((ja3) obj2, (ujg) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        htc htcVar = new htc(this.x, this.y, this.z, this.A, this.B, this.C, this.D, ja3Var);
        htcVar.w = obj;
        return htcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [ja3, lc3, yb3] */
    /* JADX WARN: Type inference failed for: r9v2, types: [ja3] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objA;
        k1d k1dVar;
        yz yzVar;
        ?? r1;
        ujg ujgVar = (ujg) this.w;
        byte b = this.v;
        hc3 hc3Var = this.z;
        yz yzVar2 = this.C;
        yz yzVar3 = this.B;
        jc3 jc3Var = jc3.q;
        if (b != 0) {
            if (b == 1) {
                d26.N(obj);
                objA = obj;
            } else {
                if (b != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                k1d k1dVar2 = this.u;
                d26.N(obj);
                k1dVar = k1dVar2;
                r1 = 0;
                yzVar = yzVar2;
            }
            i53.A(hc3Var, r1, r1, new oza(yzVar3, k1dVar, this.D, r1, (byte) 16), 3);
            i53.A(hc3Var, r1, r1, new om1(yzVar, r1, (byte) 12), 3);
            return woi.a;
        }
        d26.N(obj);
        this.w = ujgVar;
        this.v = (byte) 1;
        objA = ayg.a(ujgVar, this, 3);
        if (objA == jc3Var) {
            return jc3Var;
        }
        jmb jmbVar = (jmb) objA;
        Float f = new Float(Float.intBitsToFloat((int) (jmbVar.c >> 32)));
        h97 h97Var = this.x;
        float fFloatValue = ((Number) h97Var.j(f)).floatValue();
        k1dVar = new k1d();
        Float f2 = new Float(fFloatValue);
        h97 h97Var2 = this.y;
        k1dVar.q = ((Number) h97Var2.j(f2)).doubleValue();
        i53.A(hc3Var, null, null, new wy0(yzVar3, fFloatValue, null, (byte) 2), 3);
        yzVar = yzVar2;
        i53.A(hc3Var, null, null, new om1(yzVar, null, (byte) 11), 3);
        this.A.j(new Double(k1dVar.q));
        jmbVar.a();
        long j = jmbVar.a;
        r1 = 0;
        ru0 ru0Var = new ru0(h97Var, ujgVar, this.z, h97Var2, k1dVar, this.A, this.B, (byte) 5);
        this.w = null;
        this.u = k1dVar;
        this.v = (byte) 2;
        if (yy1.V(ujgVar, j, ru0Var, this) == jc3Var) {
            return jc3Var;
        }
        i53.A(hc3Var, r1, r1, new oza(yzVar3, k1dVar, this.D, r1, (byte) 16), 3);
        i53.A(hc3Var, r1, r1, new om1(yzVar, r1, (byte) 12), 3);
        return woi.a;
    }
}
