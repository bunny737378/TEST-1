package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lx5 extends ojg implements wt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ rc0 y;
    public /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lx5(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        woi woiVar = woi.a;
        int i = 4;
        rc0 rc0Var = (rc0) obj2;
        Boolean bool = (Boolean) obj3;
        switch (b) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                lx5 lx5Var = new lx5(i, (ja3) obj4, (byte) 0);
                lx5Var.y = rc0Var;
                lx5Var.z = zBooleanValue;
                return lx5Var.x(woiVar);
            default:
                boolean zBooleanValue2 = bool.booleanValue();
                lx5 lx5Var2 = new lx5(i, (ja3) obj4, (byte) 1);
                lx5Var2.y = rc0Var;
                lx5Var2.z = zBooleanValue2;
                return lx5Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                woi woiVar = woi.a;
                if (!z) {
                    d26.N(obj);
                    rc0 rc0Var = this.y;
                    if (this.z) {
                        this.x = true;
                        Object objF = rc0Var.f(lc0.a, this);
                        if (objF != jc3Var) {
                            objF = woiVar;
                        }
                        if (objF == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    rc0 rc0Var2 = this.y;
                    if (!this.z) {
                        this.x = true;
                        Object objG = rc0Var2.g(this);
                        return objG == jc3Var ? jc3Var : objG;
                    }
                } else {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
        }
    }
}
