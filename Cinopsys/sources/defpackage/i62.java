package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i62 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ f42 t;

    public /* synthetic */ i62(f42 f42Var, byte b) {
        this.q = b;
        this.t = f42Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        g62 g62Var;
        cc2 cc2Var;
        zoc zocVar;
        mci mciVar;
        byte b = this.q;
        woi woiVar = woi.a;
        f42 f42Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof g62) {
                    g62Var = (g62) ja3Var;
                    int i = g62Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        g62Var.w = i - Integer.MIN_VALUE;
                    } else {
                        g62Var = new g62(this, ja3Var);
                    }
                } else {
                    g62Var = new g62(this, ja3Var);
                }
                Object obj = g62Var.v;
                int i2 = g62Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    u91 u91Var = new u91(sg5Var, (byte) 4);
                    g62Var.w = 1;
                    return f42Var.a(u91Var, g62Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof cc2) {
                    cc2Var = (cc2) ja3Var;
                    int i3 = cc2Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        cc2Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        cc2Var = new cc2(this, ja3Var);
                    }
                } else {
                    cc2Var = new cc2(this, ja3Var);
                }
                Object obj2 = cc2Var.v;
                int i4 = cc2Var.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    u91 u91Var2 = new u91(sg5Var, (byte) 10);
                    cc2Var.w = 1;
                    return f42Var.a(u91Var2, cc2Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof zoc) {
                    zocVar = (zoc) ja3Var;
                    int i5 = zocVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        zocVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        zocVar = new zoc(this, ja3Var);
                    }
                } else {
                    zocVar = new zoc(this, ja3Var);
                }
                Object obj3 = zocVar.v;
                int i6 = zocVar.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    kh9 kh9Var = new kh9(sg5Var, (byte) 14);
                    zocVar.w = 1;
                    return f42Var.a(kh9Var, zocVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof mci) {
                    mciVar = (mci) ja3Var;
                    int i7 = mciVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        mciVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        mciVar = new mci(this, ja3Var);
                    }
                } else {
                    mciVar = new mci(this, ja3Var);
                }
                Object obj4 = mciVar.v;
                int i8 = mciVar.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    jig jigVar = new jig(sg5Var, (byte) 21);
                    mciVar.w = 1;
                    return f42Var.a(jigVar, mciVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
