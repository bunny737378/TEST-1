package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lec extends ojg implements ut5 {
    public final /* synthetic */ yec A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ rg5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lec(byte b, ja3 ja3Var, rg5 rg5Var, yec yecVar) {
        super(2, ja3Var);
        this.w = b;
        this.z = rg5Var;
        this.A = yecVar;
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
        return ((lec) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        yec yecVar = this.A;
        rg5 rg5Var = this.z;
        switch (b) {
            case 0:
                lec lecVar = new lec((byte) 0, ja3Var, rg5Var, yecVar);
                lecVar.y = obj;
                return lecVar;
            default:
                lec lecVar2 = new lec((byte) 1, ja3Var, rg5Var, yecVar);
                lecVar2.y = obj;
                return lecVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        rg5 rg5Var = this.z;
        jc3 jc3Var = jc3.q;
        yec yecVar = this.A;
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
                f42 f42VarB = di5.b(rg5Var, new pdc((byte) 3, ja3Var, yecVar));
                cdc cdcVar = new cdc(yecVar, (byte) 18);
                this.y = null;
                this.x = true;
                return f42VarB.a(cdcVar, this) == jc3Var ? jc3Var : woiVar;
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
                f42 f42VarB2 = di5.b(rg5Var, new pdc((byte) 4, ja3Var, yecVar));
                cdc cdcVar2 = new cdc(yecVar, (byte) 21);
                this.y = null;
                this.x = true;
                return f42VarB2.a(cdcVar2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
