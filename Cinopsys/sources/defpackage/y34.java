package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y34 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y34(ns7 ns7Var, boolean z, float f, do7 do7Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = ns7Var;
        this.y = z;
        this.z = f;
        this.B = do7Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((y34) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new y34(this.y, (yj2) this.A, this.z, (e4a) this.B, ja3Var);
            default:
                return new y34((ns7) this.A, this.y, this.z, (do7) this.B, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        boolean z = this.y;
        Object obj3 = this.A;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                yj2 yj2Var = (yj2) obj3;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    if (z) {
                        float fH = yj2Var.b.h();
                        x3g x3gVarE0 = ayc.e0(1.0f, 400.0f, null, 4);
                        f6 f6Var = new f6(yj2Var, (byte) 22);
                        this.x = true;
                        if (v76.r(fH, this.z, x3gVarE0, f6Var, this, 4) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar;
                }
                if (!z2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ((e4a) obj2).setValue(Boolean.FALSE);
                return woiVar;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    cg cgVar = new cg(z, this.z, (do7) obj2, null);
                    this.x = true;
                    Object objN = rn3.N(((ns7) obj3).h(), ds7.w, cgVar, this);
                    if (objN != jc3Var) {
                        objN = woiVar;
                    }
                    if (objN == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y34(boolean z, yj2 yj2Var, float f, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = z;
        this.A = yj2Var;
        this.z = f;
        this.B = e4aVar;
    }
}
