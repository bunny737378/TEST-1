package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class txg extends ojg implements ut5 {
    public final /* synthetic */ jmb A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ vt5 y;
    public final /* synthetic */ mqb z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ txg(vt5 vt5Var, mqb mqbVar, jmb jmbVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = vt5Var;
        this.z = mqbVar;
        this.A = jmbVar;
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
        return ((txg) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new txg(this.y, this.z, this.A, ja3Var, (byte) 0);
            case 1:
                return new txg(this.y, this.z, this.A, ja3Var, (byte) 1);
            default:
                return new txg(this.y, this.z, this.A, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jmb jmbVar = this.A;
        mqb mqbVar = this.z;
        vt5 vt5Var = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    rma rmaVar = new rma(jmbVar.c);
                    this.x = true;
                    return vt5Var.g(mqbVar, rmaVar, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    rma rmaVar2 = new rma(jmbVar.c);
                    this.x = true;
                    return vt5Var.g(mqbVar, rmaVar2, this) == jc3Var ? jc3Var : woiVar;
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
                    rma rmaVar3 = new rma(jmbVar.c);
                    this.x = true;
                    return vt5Var.g(mqbVar, rmaVar3, this) == jc3Var ? jc3Var : woiVar;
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
