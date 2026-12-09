package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t83 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ z83 u;
    public final /* synthetic */ wv0 v;

    public /* synthetic */ t83(rg5 rg5Var, z83 z83Var, wv0 wv0Var, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = z83Var;
        this.v = wv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        q83 q83Var;
        u83 u83Var;
        byte b = this.q;
        woi woiVar = woi.a;
        wv0 wv0Var = this.v;
        z83 z83Var = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof q83) {
                    q83Var = (q83) ja3Var;
                    int i = q83Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        q83Var.w = i - Integer.MIN_VALUE;
                    } else {
                        q83Var = new q83(this, ja3Var);
                    }
                } else {
                    q83Var = new q83(this, ja3Var);
                }
                Object obj = q83Var.v;
                int i2 = q83Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    s83 s83Var = new s83(sg5Var, z83Var, wv0Var, (byte) 0);
                    q83Var.w = 1;
                    return rg5Var.a(s83Var, q83Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof u83) {
                    u83Var = (u83) ja3Var;
                    int i3 = u83Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        u83Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        u83Var = new u83(this, ja3Var);
                    }
                } else {
                    u83Var = new u83(this, ja3Var);
                }
                Object obj2 = u83Var.v;
                int i4 = u83Var.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    s83 s83Var2 = new s83(sg5Var, z83Var, wv0Var, (byte) 1);
                    u83Var.w = 1;
                    return rg5Var.a(s83Var2, u83Var) == jc3Var ? jc3Var : woiVar;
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
