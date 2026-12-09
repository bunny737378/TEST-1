package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b26 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b26(float f, id5 id5Var, l1d l1dVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = f;
        this.A = id5Var;
        this.B = l1dVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((b26) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((b26) v((ja3) obj2, (hqd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        Object obj3 = this.A;
        float f = this.z;
        switch (b) {
            case 0:
                b26 b26Var = new b26((yz) obj3, f, (yz) obj2, ja3Var);
                b26Var.y = obj;
                return b26Var;
            default:
                b26 b26Var2 = new b26(f, (id5) obj3, (l1d) obj2, ja3Var);
                b26Var2.y = obj;
                return b26Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        Object obj3 = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                hc3 hc3Var = (hc3) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                i53.A(hc3Var, null, null, new om1((yz) obj2, null, (byte) 2), 3);
                Float f = new Float(this.z);
                x3g x3gVarE0 = ayc.e0(0.85f, 320.0f, null, 4);
                this.y = null;
                this.x = true;
                Object objA = yz.a((yz) obj3, f, x3gVarE0, null, null, this, 12);
                return objA == jc3Var ? jc3Var : objA;
            default:
                hqd hqdVar = (hqd) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    jja jjaVar = new jja((l1d) obj2, hqdVar, (byte) 27);
                    this.y = null;
                    this.x = true;
                    if (v76.r(0.0f, this.z, (id5) obj3, jjaVar, this, 4) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b26(yz yzVar, float f, yz yzVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = yzVar;
        this.z = f;
        this.B = yzVar2;
    }
}
