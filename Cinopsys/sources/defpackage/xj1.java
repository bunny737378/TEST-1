package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xj1 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ yj1 y;
    public final /* synthetic */ pj1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xj1(yj1 yj1Var, pj1 pj1Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = yj1Var;
        this.z = pj1Var;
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
        return ((xj1) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        pj1 pj1Var = this.z;
        yj1 yj1Var = this.y;
        switch (b) {
            case 0:
                return new xj1(yj1Var, pj1Var, ja3Var, (byte) 0);
            default:
                return new xj1(yj1Var, pj1Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        pj1 pj1Var = this.z;
        yj1 yj1Var = this.y;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                bq2 bq2Var = yj1Var.b;
                String str = ((nj1) pj1Var).a;
                this.x = true;
                Object objM0 = leg.M0(this, new kb8(str, ja3Var, (byte) 3), bq2Var.b.a, false, true);
                if (objM0 != jc3Var) {
                    objM0 = woiVar;
                }
                if (objM0 != jc3Var) {
                    objM0 = woiVar;
                }
                return objM0 == jc3Var ? jc3Var : woiVar;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                bq2 bq2Var2 = yj1Var.b;
                String str2 = ((oj1) pj1Var).a;
                this.x = true;
                return bq2Var2.g(str2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
