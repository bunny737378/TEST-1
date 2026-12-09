package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cc8 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ vc8 u;
    public final /* synthetic */ wv0 v;

    public /* synthetic */ cc8(rg5 rg5Var, vc8 vc8Var, wv0 wv0Var, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = vc8Var;
        this.v = wv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0099  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        ac8 ac8Var;
        dc8 dc8Var;
        fc8 fc8Var;
        byte b = this.q;
        woi woiVar = woi.a;
        wv0 wv0Var = this.v;
        vc8 vc8Var = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof ac8) {
                    ac8Var = (ac8) ja3Var;
                    int i = ac8Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ac8Var.w = i - Integer.MIN_VALUE;
                    } else {
                        ac8Var = new ac8(this, ja3Var);
                    }
                } else {
                    ac8Var = new ac8(this, ja3Var);
                }
                Object obj = ac8Var.v;
                int i2 = ac8Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    yf7 yf7Var = new yf7(sg5Var, vc8Var, wv0Var, b2);
                    ac8Var.w = 1;
                    return rg5Var.a(yf7Var, ac8Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof dc8) {
                    dc8Var = (dc8) ja3Var;
                    int i3 = dc8Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        dc8Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        dc8Var = new dc8(this, ja3Var);
                    }
                } else {
                    dc8Var = new dc8(this, ja3Var);
                }
                Object obj2 = dc8Var.v;
                int i4 = dc8Var.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    d87 d87Var = new d87(sg5Var, vc8Var, wv0Var, b2);
                    dc8Var.w = 1;
                    return rg5Var.a(d87Var, dc8Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof fc8) {
                    fc8Var = (fc8) ja3Var;
                    int i5 = fc8Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        fc8Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        fc8Var = new fc8(this, ja3Var);
                    }
                } else {
                    fc8Var = new fc8(this, ja3Var);
                }
                Object obj3 = fc8Var.v;
                int i6 = fc8Var.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    d87 d87Var2 = new d87(sg5Var, vc8Var, wv0Var, (byte) 2);
                    fc8Var.w = 1;
                    return rg5Var.a(d87Var2, fc8Var) == jc3Var ? jc3Var : woiVar;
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
