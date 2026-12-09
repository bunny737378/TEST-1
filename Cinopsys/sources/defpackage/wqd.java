package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wqd extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ xqd y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wqd(xqd xqdVar, long j, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = xqdVar;
        this.z = j;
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
        }
        return ((wqd) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new wqd(this.y, this.z, ja3Var, (byte) 0);
            case 1:
                return new wqd(this.y, this.z, ja3Var, (byte) 1);
            default:
                return new wqd(this.y, this.z, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        long j = this.z;
        xqd xqdVar = this.y;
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
                nrd nrdVar = xqdVar.j0;
                w41 w41Var = new w41(j, null, (byte) 14);
                this.x = true;
                return nrdVar.g(k4a.t, w41Var, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    nrd nrdVar2 = xqdVar.j0;
                    this.x = true;
                    return nrdVar2.c(j, true, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    nrd nrdVar3 = xqdVar.j0;
                    this.x = true;
                    return nrdVar3.c(j, false, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
