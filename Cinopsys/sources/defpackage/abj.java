package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class abj implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ mbj u;

    public /* synthetic */ abj(rg5 rg5Var, mbj mbjVar, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = mbjVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x010a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        xaj xajVar;
        bbj bbjVar;
        gbj gbjVar;
        ibj ibjVar;
        kbj kbjVar;
        byte b = this.q;
        woi woiVar = woi.a;
        mbj mbjVar = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof xaj) {
                    xajVar = (xaj) ja3Var;
                    int i = xajVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        xajVar.w = i - Integer.MIN_VALUE;
                    } else {
                        xajVar = new xaj(this, ja3Var);
                    }
                } else {
                    xajVar = new xaj(this, ja3Var);
                }
                Object obj = xajVar.v;
                int i2 = xajVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    zaj zajVar = new zaj(sg5Var, mbjVar, (byte) 0);
                    xajVar.w = 1;
                    return rg5Var.a(zajVar, xajVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof bbj) {
                    bbjVar = (bbj) ja3Var;
                    int i3 = bbjVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        bbjVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        bbjVar = new bbj(this, ja3Var);
                    }
                } else {
                    bbjVar = new bbj(this, ja3Var);
                }
                Object obj2 = bbjVar.v;
                int i4 = bbjVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    dbj dbjVar = new dbj(sg5Var, mbjVar, (byte) 0);
                    bbjVar.w = 1;
                    return rg5Var.a(dbjVar, bbjVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof gbj) {
                    gbjVar = (gbj) ja3Var;
                    int i5 = gbjVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        gbjVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        gbjVar = new gbj(this, ja3Var);
                    }
                } else {
                    gbjVar = new gbj(this, ja3Var);
                }
                Object obj3 = gbjVar.v;
                int i6 = gbjVar.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    zaj zajVar2 = new zaj(sg5Var, mbjVar, (byte) 1);
                    gbjVar.w = 1;
                    return rg5Var.a(zajVar2, gbjVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof ibj) {
                    ibjVar = (ibj) ja3Var;
                    int i7 = ibjVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        ibjVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        ibjVar = new ibj(this, ja3Var);
                    }
                } else {
                    ibjVar = new ibj(this, ja3Var);
                }
                Object obj4 = ibjVar.v;
                int i8 = ibjVar.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    dbj dbjVar2 = new dbj(sg5Var, mbjVar, (byte) 1);
                    ibjVar.w = 1;
                    return rg5Var.a(dbjVar2, ibjVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof kbj) {
                    kbjVar = (kbj) ja3Var;
                    int i9 = kbjVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        kbjVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        kbjVar = new kbj(this, ja3Var);
                    }
                } else {
                    kbjVar = new kbj(this, ja3Var);
                }
                Object obj5 = kbjVar.v;
                int i10 = kbjVar.w;
                if (i10 == 0) {
                    d26.N(obj5);
                    dbj dbjVar3 = new dbj(sg5Var, mbjVar, (byte) 2);
                    kbjVar.w = 1;
                    return rg5Var.a(dbjVar3, kbjVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
