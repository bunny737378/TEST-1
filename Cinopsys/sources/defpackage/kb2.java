package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kb2 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ bg9 t;

    public /* synthetic */ kb2(bg9 bg9Var, byte b) {
        this.q = b;
        this.t = bg9Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        ib2 ib2Var;
        mg9 mg9Var;
        byte b = this.q;
        woi woiVar = woi.a;
        bg9 bg9Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof ib2) {
                    ib2Var = (ib2) ja3Var;
                    int i = ib2Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ib2Var.w = i - Integer.MIN_VALUE;
                    } else {
                        ib2Var = new ib2(this, ja3Var);
                    }
                } else {
                    ib2Var = new ib2(this, ja3Var);
                }
                Object obj = ib2Var.v;
                int i2 = ib2Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    u91 u91Var = new u91(sg5Var, (byte) 6);
                    ib2Var.w = 1;
                    return bg9Var.a(u91Var, ib2Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof mg9) {
                    mg9Var = (mg9) ja3Var;
                    int i3 = mg9Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        mg9Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        mg9Var = new mg9(this, ja3Var);
                    }
                } else {
                    mg9Var = new mg9(this, ja3Var);
                }
                Object obj2 = mg9Var.v;
                int i4 = mg9Var.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    i57 i57Var = new i57(sg5Var, (byte) 21);
                    mg9Var.w = 1;
                    return bg9Var.a(i57Var, mg9Var) == jc3Var ? jc3Var : woiVar;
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
