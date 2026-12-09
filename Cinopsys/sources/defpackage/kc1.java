package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kc1 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ yc1 u;

    public /* synthetic */ kc1(rg5 rg5Var, yc1 yc1Var, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = yc1Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x010b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0145  */
    /* JADX WARN: Code duplicated, block: B:99:0x017e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        hc1 hc1Var;
        lc1 lc1Var;
        nc1 nc1Var;
        pc1 pc1Var;
        rc1 rc1Var;
        uc1 uc1Var;
        wc1 wc1Var;
        byte b = this.q;
        woi woiVar = woi.a;
        yc1 yc1Var = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof hc1) {
                    hc1Var = (hc1) ja3Var;
                    int i = hc1Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        hc1Var.w = i - Integer.MIN_VALUE;
                    } else {
                        hc1Var = new hc1(this, ja3Var);
                    }
                } else {
                    hc1Var = new hc1(this, ja3Var);
                }
                Object obj = hc1Var.v;
                int i2 = hc1Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    jc1 jc1Var = new jc1(sg5Var, yc1Var, (byte) 0);
                    hc1Var.w = 1;
                    return rg5Var.a(jc1Var, hc1Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof lc1) {
                    lc1Var = (lc1) ja3Var;
                    int i3 = lc1Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        lc1Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        lc1Var = new lc1(this, ja3Var);
                    }
                } else {
                    lc1Var = new lc1(this, ja3Var);
                }
                Object obj2 = lc1Var.v;
                int i4 = lc1Var.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    jc1 jc1Var2 = new jc1(sg5Var, yc1Var, (byte) 1);
                    lc1Var.w = 1;
                    return rg5Var.a(jc1Var2, lc1Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof nc1) {
                    nc1Var = (nc1) ja3Var;
                    int i5 = nc1Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        nc1Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        nc1Var = new nc1(this, ja3Var);
                    }
                } else {
                    nc1Var = new nc1(this, ja3Var);
                }
                Object obj3 = nc1Var.v;
                int i6 = nc1Var.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    jc1 jc1Var3 = new jc1(sg5Var, yc1Var, (byte) 2);
                    nc1Var.w = 1;
                    return rg5Var.a(jc1Var3, nc1Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof pc1) {
                    pc1Var = (pc1) ja3Var;
                    int i7 = pc1Var.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        pc1Var.w = i7 - Integer.MIN_VALUE;
                    } else {
                        pc1Var = new pc1(this, ja3Var);
                    }
                } else {
                    pc1Var = new pc1(this, ja3Var);
                }
                Object obj4 = pc1Var.v;
                int i8 = pc1Var.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    jc1 jc1Var4 = new jc1(sg5Var, yc1Var, (byte) 3);
                    pc1Var.w = 1;
                    return rg5Var.a(jc1Var4, pc1Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (ja3Var instanceof rc1) {
                    rc1Var = (rc1) ja3Var;
                    int i9 = rc1Var.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        rc1Var.w = i9 - Integer.MIN_VALUE;
                    } else {
                        rc1Var = new rc1(this, ja3Var);
                    }
                } else {
                    rc1Var = new rc1(this, ja3Var);
                }
                Object obj5 = rc1Var.v;
                int i10 = rc1Var.w;
                if (i10 == 0) {
                    d26.N(obj5);
                    tc1 tc1Var = new tc1(sg5Var, yc1Var, (byte) 0);
                    rc1Var.w = 1;
                    return rg5Var.a(tc1Var, rc1Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (ja3Var instanceof uc1) {
                    uc1Var = (uc1) ja3Var;
                    int i11 = uc1Var.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        uc1Var.w = i11 - Integer.MIN_VALUE;
                    } else {
                        uc1Var = new uc1(this, ja3Var);
                    }
                } else {
                    uc1Var = new uc1(this, ja3Var);
                }
                Object obj6 = uc1Var.v;
                int i12 = uc1Var.w;
                if (i12 == 0) {
                    d26.N(obj6);
                    tc1 tc1Var2 = new tc1(sg5Var, yc1Var, (byte) 1);
                    uc1Var.w = 1;
                    return rg5Var.a(tc1Var2, uc1Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj6);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof wc1) {
                    wc1Var = (wc1) ja3Var;
                    int i13 = wc1Var.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        wc1Var.w = i13 - Integer.MIN_VALUE;
                    } else {
                        wc1Var = new wc1(this, ja3Var);
                    }
                } else {
                    wc1Var = new wc1(this, ja3Var);
                }
                Object obj7 = wc1Var.v;
                int i14 = wc1Var.w;
                if (i14 == 0) {
                    d26.N(obj7);
                    jc1 jc1Var5 = new jc1(sg5Var, yc1Var, (byte) 4);
                    wc1Var.w = 1;
                    return rg5Var.a(jc1Var5, wc1Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i14 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
