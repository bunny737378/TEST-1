package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tc1 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ yc1 u;

    public /* synthetic */ tc1(sg5 sg5Var, yc1 yc1Var, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = yc1Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        sc1 sc1Var;
        vc1 vc1Var;
        byte b = this.q;
        woi woiVar = woi.a;
        yc1 yc1Var = this.u;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        String str = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof sc1) {
                    sc1Var = (sc1) ja3Var;
                    int i = sc1Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        sc1Var.w = i - Integer.MIN_VALUE;
                    } else {
                        sc1Var = new sc1(this, ja3Var);
                    }
                } else {
                    sc1Var = new sc1(this, ja3Var);
                }
                Object obj2 = sc1Var.v;
                int i2 = sc1Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                String str2 = (String) ((t3a) obj).c(yc1Var.g);
                if (str2 != null && !xcg.X0(str2)) {
                    str = str2;
                }
                sc1Var.w = 1;
                return sg5Var.m(str, sc1Var) == jc3Var ? jc3Var : woiVar;
            default:
                if (ja3Var instanceof vc1) {
                    vc1Var = (vc1) ja3Var;
                    int i3 = vc1Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        vc1Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        vc1Var = new vc1(this, ja3Var);
                    }
                } else {
                    vc1Var = new vc1(this, ja3Var);
                }
                Object obj3 = vc1Var.v;
                int i4 = vc1Var.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                String str3 = (String) ((t3a) obj).c(yc1Var.h);
                if (str3 != null && !xcg.X0(str3)) {
                    str = str3;
                }
                vc1Var.w = 1;
                return sg5Var.m(str, vc1Var) == jc3Var ? jc3Var : woiVar;
        }
    }
}
