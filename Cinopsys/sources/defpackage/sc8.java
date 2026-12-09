package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sc8 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ vc8 u;

    public /* synthetic */ sc8(sg5 sg5Var, vc8 vc8Var, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = vc8Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        rc8 rc8Var;
        uc8 uc8Var;
        byte b = this.q;
        woi woiVar = woi.a;
        vc8 vc8Var = this.u;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        String str = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof rc8) {
                    rc8Var = (rc8) ja3Var;
                    int i = rc8Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        rc8Var.w = i - Integer.MIN_VALUE;
                    } else {
                        rc8Var = new rc8(this, ja3Var);
                    }
                } else {
                    rc8Var = new rc8(this, ja3Var);
                }
                Object obj2 = rc8Var.v;
                int i2 = rc8Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                String str2 = (String) ((t3a) obj).c(vc8Var.c);
                if (str2 != null && !xcg.X0(str2)) {
                    str = str2;
                }
                rc8Var.w = 1;
                return sg5Var.m(str, rc8Var) == jc3Var ? jc3Var : woiVar;
            default:
                if (ja3Var instanceof uc8) {
                    uc8Var = (uc8) ja3Var;
                    int i3 = uc8Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        uc8Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        uc8Var = new uc8(this, ja3Var);
                    }
                } else {
                    uc8Var = new uc8(this, ja3Var);
                }
                Object obj3 = uc8Var.v;
                int i4 = uc8Var.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                String str3 = (String) ((t3a) obj).c(vc8Var.d);
                if (str3 != null && !xcg.X0(str3)) {
                    str = str3;
                }
                uc8Var.w = 1;
                return sg5Var.m(str, uc8Var) == jc3Var ? jc3Var : woiVar;
        }
    }
}
