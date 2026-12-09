package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o03 extends ojg implements ut5 {
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public /* synthetic */ float y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o03(ad5 ad5Var, float f, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = ad5Var;
        this.y = f;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((o03) v((ja3) obj2, Float.valueOf(((Number) obj).floatValue()))).x(woiVar);
            default:
                return ((o03) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                o03 o03Var = new o03((p03) obj2, ja3Var);
                o03Var.y = ((Number) obj).floatValue();
                return o03Var;
            default:
                return new o03((ad5) obj2, this.y, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                p03 p03Var = (p03) obj2;
                float f = this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    Object objG = p03Var.a.d.q.g(u7e.e);
                    ut5 ut5Var = (ut5) (objG != null ? objG : null);
                    if (ut5Var == null) {
                        throw lra.g("Required value was null.");
                    }
                    rma rmaVar = new rma(((long) Float.floatToRawIntBits(f)) & 4294967295L);
                    this.y = f;
                    this.x = true;
                    obj = ut5Var.p(rmaVar, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return new Float(Float.intBitsToFloat((int) (((rma) obj).a & 4294967295L)));
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    yz yzVar = ((ad5) obj2).b;
                    Float f2 = new Float(((Number) yzVar.d()).floatValue() + this.y);
                    this.x = true;
                    if (yzVar.f(this, f2) == jc3Var) {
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
    public o03(p03 p03Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = p03Var;
    }
}
