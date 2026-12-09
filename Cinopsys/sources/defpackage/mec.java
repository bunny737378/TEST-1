package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mec extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ yec y;
    public final /* synthetic */ rg5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mec(byte b, ja3 ja3Var, rg5 rg5Var, yec yecVar) {
        super(2, ja3Var);
        this.w = b;
        this.y = yecVar;
        this.z = rg5Var;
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
        return ((mec) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rg5 rg5Var = this.z;
        yec yecVar = this.y;
        switch (b) {
            case 0:
                return new mec((byte) 0, ja3Var, rg5Var, yecVar);
            default:
                return new mec((byte) 1, ja3Var, rg5Var, yecVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        rg5 rg5Var = this.z;
        jc3 jc3Var = jc3.q;
        yec yecVar = this.y;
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
                rg5 rg5VarA0 = leg.a0(qgl.K(di5.b(yecVar.j.b, new wq6((ja3) null, rg5Var, yecVar, "show")), xc4.a));
                cdc cdcVar = new cdc(yecVar, (byte) 19);
                this.x = true;
                return rg5VarA0.a(cdcVar, this) == jc3Var ? jc3Var : woiVar;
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
                rg5 rg5VarA1 = leg.a0(qgl.K(di5.b(yecVar.j.b, new wq6((ja3) null, rg5Var, yecVar, "movie")), xc4.a));
                cdc cdcVar2 = new cdc(yecVar, (byte) 20);
                this.x = true;
                return rg5VarA1.a(cdcVar2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
