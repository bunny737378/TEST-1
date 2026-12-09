package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pc8 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ vc8 u;

    public /* synthetic */ pc8(rg5 rg5Var, vc8 vc8Var, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = vc8Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        nc8 nc8Var;
        qc8 qc8Var;
        tc8 tc8Var;
        byte b = this.q;
        woi woiVar = woi.a;
        vc8 vc8Var = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof nc8) {
                    nc8Var = (nc8) ja3Var;
                    int i = nc8Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        nc8Var.w = i - Integer.MIN_VALUE;
                    } else {
                        nc8Var = new nc8(this, ja3Var);
                    }
                } else {
                    nc8Var = new nc8(this, ja3Var);
                }
                Object obj = nc8Var.v;
                int i2 = nc8Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    b83 b83Var = new b83((Object) sg5Var, (Object) vc8Var, (byte) 8);
                    nc8Var.w = 1;
                    return rg5Var.a(b83Var, nc8Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof qc8) {
                    qc8Var = (qc8) ja3Var;
                    int i3 = qc8Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        qc8Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        qc8Var = new qc8(this, ja3Var);
                    }
                } else {
                    qc8Var = new qc8(this, ja3Var);
                }
                Object obj2 = qc8Var.v;
                int i4 = qc8Var.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    sc8 sc8Var = new sc8(sg5Var, vc8Var, (byte) 0);
                    qc8Var.w = 1;
                    return rg5Var.a(sc8Var, qc8Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof tc8) {
                    tc8Var = (tc8) ja3Var;
                    int i5 = tc8Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        tc8Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        tc8Var = new tc8(this, ja3Var);
                    }
                } else {
                    tc8Var = new tc8(this, ja3Var);
                }
                Object obj3 = tc8Var.v;
                int i6 = tc8Var.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    sc8 sc8Var2 = new sc8(sg5Var, vc8Var, (byte) 1);
                    tc8Var.w = 1;
                    return rg5Var.a(sc8Var2, tc8Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
