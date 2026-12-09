package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ki2 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ ni2 y;
    public final /* synthetic */ rma z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ki2(ni2 ni2Var, rma rmaVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = ni2Var;
        this.z = rmaVar;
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
        return ((ki2) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rma rmaVar = this.z;
        ni2 ni2Var = this.y;
        switch (b) {
            case 0:
                return new ki2(ni2Var, rmaVar, ja3Var, (byte) 0);
            default:
                return new ki2(ni2Var, rmaVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        ni2 ni2Var = this.y;
        rma rmaVar = this.z;
        switch (b) {
            case 0:
                f4b f4bVar = ni2Var.O;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    ni2Var.M = Float.intBitsToFloat((int) (rmaVar.a >> 32)) + ni2Var.M;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (rmaVar.a & 4294967295L)) + ni2Var.N;
                    ni2Var.N = fIntBitsToFloat;
                    go goVar = ni2Var.I;
                    float f = fIntBitsToFloat - ((int) (((r47) f4bVar.getValue()).a & 4294967295L));
                    float f2 = ni2Var.M - ((int) (((r47) f4bVar.getValue()).a >> 32));
                    z2a z2aVar = oah.a;
                    float fAtan2 = ((float) Math.atan2(f, f2)) - 1.5707964f;
                    if (fAtan2 < 0.0f) {
                        fAtan2 += 6.2831855f;
                    }
                    id5 id5Var = ni2Var.L;
                    this.x = true;
                    if (goVar.n(fAtan2, id5Var, false, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                oah.u(ni2Var.I, ni2Var.M, ni2Var.N, ni2Var.w1(), ((r47) f4bVar.getValue()).a);
                return woiVar;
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
                go goVar2 = ni2Var.I;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (rmaVar.a >> 32));
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (rmaVar.a & 4294967295L));
                float fW1 = ni2Var.w1();
                boolean z3 = ni2Var.J;
                long j = ((r47) ni2Var.O.getValue()).a;
                id5 id5Var2 = ni2Var.L;
                this.x = true;
                return oah.w(goVar2, fIntBitsToFloat2, fIntBitsToFloat3, fW1, z3, j, id5Var2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
