package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yxe extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ bze y;
    public final /* synthetic */ cte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yxe(bze bzeVar, cte cteVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = bzeVar;
        this.z = cteVar;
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
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return ((yxe) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        cte cteVar = this.z;
        bze bzeVar = this.y;
        switch (b) {
            case 0:
                return new yxe(bzeVar, cteVar, ja3Var, (byte) 0);
            case 1:
                return new yxe(bzeVar, cteVar, ja3Var, (byte) 1);
            case 2:
                return new yxe(bzeVar, cteVar, ja3Var, (byte) 2);
            case 3:
                return new yxe(bzeVar, cteVar, ja3Var, (byte) 3);
            case 4:
                return new yxe(bzeVar, cteVar, ja3Var, (byte) 4);
            case 5:
                return new yxe(bzeVar, cteVar, ja3Var, (byte) 5);
            default:
                return new yxe(bzeVar, cteVar, ja3Var, (byte) 6);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        cte cteVar = this.z;
        bze bzeVar = this.y;
        jc3 jc3Var = jc3.q;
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
                vd6 vd6Var = bzeVar.m;
                String str = bzeVar.F;
                String strW0 = bzeVar.w0(cteVar);
                Integer num = cteVar.c;
                Integer numW = h7e.W(cteVar);
                String strP = h7e.P(cteVar);
                Double d = cteVar.h;
                this.x = true;
                return vd6.e(vd6Var, str, strW0, num, numW, strP, d, this, 64) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    Integer numW2 = h7e.W(cteVar);
                    this.x = true;
                    return bzeVar.D(numW2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    String strP2 = h7e.P(cteVar);
                    this.x = true;
                    return bzeVar.I(strP2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    Integer numW3 = h7e.W(cteVar);
                    this.x = true;
                    return bzeVar.N(numW3, true, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    Integer numW4 = h7e.W(cteVar);
                    this.x = true;
                    return bzeVar.D(numW4, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z5) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    String strP3 = h7e.P(cteVar);
                    this.x = true;
                    return bzeVar.I(strP3, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z6) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    Integer numW5 = h7e.W(cteVar);
                    this.x = true;
                    return bzeVar.N(numW5, true, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z7) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
