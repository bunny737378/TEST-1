package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pi3 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ c83 t;

    public /* synthetic */ pi3(c83 c83Var, byte b) {
        this.q = b;
        this.t = c83Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        ni3 ni3Var;
        b59 b59Var;
        fe9 fe9Var;
        byte b = this.q;
        woi woiVar = woi.a;
        c83 c83Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof ni3) {
                    ni3Var = (ni3) ja3Var;
                    int i = ni3Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ni3Var.w = i - Integer.MIN_VALUE;
                    } else {
                        ni3Var = new ni3(this, ja3Var);
                    }
                } else {
                    ni3Var = new ni3(this, ja3Var);
                }
                Object obj = ni3Var.v;
                int i2 = ni3Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    u91 u91Var = new u91(sg5Var, (byte) 13);
                    ni3Var.w = 1;
                    return c83Var.a(u91Var, ni3Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof b59) {
                    b59Var = (b59) ja3Var;
                    int i3 = b59Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        b59Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        b59Var = new b59(this, ja3Var);
                    }
                } else {
                    b59Var = new b59(this, ja3Var);
                }
                Object obj2 = b59Var.v;
                int i4 = b59Var.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    i57 i57Var = new i57(sg5Var, (byte) 9);
                    b59Var.w = 1;
                    return c83Var.a(i57Var, b59Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof fe9) {
                    fe9Var = (fe9) ja3Var;
                    int i5 = fe9Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        fe9Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        fe9Var = new fe9(this, ja3Var);
                    }
                } else {
                    fe9Var = new fe9(this, ja3Var);
                }
                Object obj3 = fe9Var.v;
                int i6 = fe9Var.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    i57 i57Var2 = new i57(sg5Var, (byte) 10);
                    fe9Var.w = 1;
                    return c83Var.a(i57Var2, fe9Var) == jc3Var ? jc3Var : woiVar;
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
