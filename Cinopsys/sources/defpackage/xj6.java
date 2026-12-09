package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xj6 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ rk6 y;
    public final /* synthetic */ rc5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xj6(rk6 rk6Var, rc5 rc5Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = rk6Var;
        this.z = rc5Var;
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
        return ((xj6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rc5 rc5Var = this.z;
        rk6 rk6Var = this.y;
        switch (b) {
            case 0:
                return new xj6(rk6Var, rc5Var, ja3Var, (byte) 0);
            default:
                return new xj6(rk6Var, rc5Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        rc5 rc5Var = this.z;
        rk6 rk6Var = this.y;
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
                yh6 yh6Var = rk6Var.g;
                String strD = rc5Var.d();
                this.x = true;
                return yh6Var.g(strD, this) == jc3Var ? jc3Var : woiVar;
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
                yh6 yh6Var2 = rk6Var.g;
                String strD2 = rc5Var.d();
                this.x = true;
                return yh6Var2.j(strD2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
