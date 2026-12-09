package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iu6 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ yz y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iu6(yz yzVar, long j, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = yzVar;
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
            case 2:
                break;
        }
        return ((iu6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new iu6(this.y, this.z, ja3Var, (byte) 0);
            case 1:
                return new iu6(this.y, this.z, ja3Var, (byte) 1);
            case 2:
                return new iu6(this.y, this.z, ja3Var, (byte) 2);
            default:
                return new iu6(this.y, this.z, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        yz yzVar = this.y;
        woi woiVar = woi.a;
        long j = this.z;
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
                rma rmaVar = new rma(j);
                x3g x3gVarE0 = ayc.e0(1.0f, 400.0f, null, 4);
                this.x = true;
                return yz.a(this.y, rmaVar, x3gVarE0, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    rma rmaVar2 = new rma(j);
                    this.x = true;
                    return yzVar.f(this, rmaVar2) == jc3Var ? jc3Var : woiVar;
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
                    rma rmaVar3 = new rma(j);
                    this.x = true;
                    return yzVar.f(this, rmaVar3) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rma rmaVar4 = new rma(j);
                x3g x3gVar = m7e.c;
                this.x = true;
                return yz.a(this.y, rmaVar4, x3gVar, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
        }
    }
}
