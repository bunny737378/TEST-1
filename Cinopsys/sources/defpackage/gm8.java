package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gm8 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ jm8 u;

    public /* synthetic */ gm8(rg5 rg5Var, jm8 jm8Var, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = jm8Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        dm8 dm8Var;
        hm8 hm8Var;
        byte b = this.q;
        woi woiVar = woi.a;
        jm8 jm8Var = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof dm8) {
                    dm8Var = (dm8) ja3Var;
                    int i = dm8Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        dm8Var.w = i - Integer.MIN_VALUE;
                    } else {
                        dm8Var = new dm8(this, ja3Var);
                    }
                } else {
                    dm8Var = new dm8(this, ja3Var);
                }
                Object obj = dm8Var.v;
                int i2 = dm8Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    fm8 fm8Var = new fm8(sg5Var, jm8Var, (byte) 0);
                    dm8Var.w = 1;
                    return rg5Var.a(fm8Var, dm8Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof hm8) {
                    hm8Var = (hm8) ja3Var;
                    int i3 = hm8Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        hm8Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        hm8Var = new hm8(this, ja3Var);
                    }
                } else {
                    hm8Var = new hm8(this, ja3Var);
                }
                Object obj2 = hm8Var.v;
                int i4 = hm8Var.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    fm8 fm8Var2 = new fm8(sg5Var, jm8Var, b2);
                    hm8Var.w = 1;
                    return rg5Var.a(fm8Var2, hm8Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
