package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oec extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ yec y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oec(yec yecVar, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = yecVar;
        this.z = z;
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
        return ((oec) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new oec(this.y, this.z, ja3Var, (byte) 0);
            case 1:
                return new oec(this.y, this.z, ja3Var, (byte) 1);
            case 2:
                return new oec(this.y, this.z, ja3Var, (byte) 2);
            default:
                return new oec(this.y, this.z, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = this.z;
        yec yecVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    q6c q6cVar = yecVar.h;
                    this.x = true;
                    return q6cVar.E(z, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    q6c q6cVar2 = yecVar.h;
                    this.x = true;
                    return q6cVar2.P(z, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    q6c q6cVar3 = yecVar.h;
                    this.x = true;
                    return q6cVar3.p(z, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    q6c q6cVar4 = yecVar.h;
                    this.x = true;
                    return q6cVar4.R(z, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z5) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
