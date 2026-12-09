package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jc1 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ yc1 u;

    public /* synthetic */ jc1(sg5 sg5Var, yc1 yc1Var, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = yc1Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:74:0x011f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        ic1 ic1Var;
        mc1 mc1Var;
        oc1 oc1Var;
        qc1 qc1Var;
        xc1 xc1Var;
        byte b = this.q;
        woi woiVar = woi.a;
        yc1 yc1Var = this.u;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        String str = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof ic1) {
                    ic1Var = (ic1) ja3Var;
                    int i = ic1Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ic1Var.w = i - Integer.MIN_VALUE;
                    } else {
                        ic1Var = new ic1(this, ja3Var);
                    }
                } else {
                    ic1Var = new ic1(this, ja3Var);
                }
                Object obj2 = ic1Var.v;
                int i2 = ic1Var.w;
                if (i2 == 0) {
                    d26.N(obj2);
                    Boolean boolValueOf = Boolean.valueOf(((t3a) obj).c(yc1Var.b) != null);
                    ic1Var.w = 1;
                    return sg5Var.m(boolValueOf, ic1Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof mc1) {
                    mc1Var = (mc1) ja3Var;
                    int i3 = mc1Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        mc1Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        mc1Var = new mc1(this, ja3Var);
                    }
                } else {
                    mc1Var = new mc1(this, ja3Var);
                }
                Object obj3 = mc1Var.v;
                int i4 = mc1Var.w;
                if (i4 == 0) {
                    d26.N(obj3);
                    Object objC = ((t3a) obj).c(yc1Var.e);
                    mc1Var.w = 1;
                    return sg5Var.m(objC, mc1Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof oc1) {
                    oc1Var = (oc1) ja3Var;
                    int i5 = oc1Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        oc1Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        oc1Var = new oc1(this, ja3Var);
                    }
                } else {
                    oc1Var = new oc1(this, ja3Var);
                }
                Object obj4 = oc1Var.v;
                int i6 = oc1Var.w;
                if (i6 == 0) {
                    d26.N(obj4);
                    Object objC2 = ((t3a) obj).c(yc1Var.d);
                    oc1Var.w = 1;
                    return sg5Var.m(objC2, oc1Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof qc1) {
                    qc1Var = (qc1) ja3Var;
                    int i7 = qc1Var.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        qc1Var.w = i7 - Integer.MIN_VALUE;
                    } else {
                        qc1Var = new qc1(this, ja3Var);
                    }
                } else {
                    qc1Var = new qc1(this, ja3Var);
                }
                Object obj5 = qc1Var.v;
                int i8 = qc1Var.w;
                if (i8 == 0) {
                    d26.N(obj5);
                    Object objC3 = ((t3a) obj).c(yc1Var.c);
                    qc1Var.w = 1;
                    return sg5Var.m(objC3, qc1Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof xc1) {
                    xc1Var = (xc1) ja3Var;
                    int i9 = xc1Var.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        xc1Var.w = i9 - Integer.MIN_VALUE;
                    } else {
                        xc1Var = new xc1(this, ja3Var);
                    }
                } else {
                    xc1Var = new xc1(this, ja3Var);
                }
                Object obj6 = xc1Var.v;
                int i10 = xc1Var.w;
                if (i10 != 0) {
                    if (i10 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                String str2 = (String) ((t3a) obj).c(yc1Var.f);
                if (str2 != null && !xcg.X0(str2)) {
                    str = str2;
                }
                xc1Var.w = 1;
                return sg5Var.m(str, xc1Var) == jc3Var ? jc3Var : woiVar;
        }
    }
}
