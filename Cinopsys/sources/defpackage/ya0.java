package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ya0 {
    public static final qpb c = new qpb("app_icon_revert_notice_pending");
    public final eo3 a;
    public final nj b;

    public ya0(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new nj(eo3Var.b(), (byte) 7);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ja3 ja3Var) {
        ua0 ua0Var;
        if (ja3Var instanceof ua0) {
            ua0Var = (ua0) ja3Var;
            int i = ua0Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ua0Var.x = i - Integer.MIN_VALUE;
            } else {
                ua0Var = new ua0(this, ja3Var);
            }
        } else {
            ua0Var = new ua0(this, ja3Var);
        }
        Object obj = ua0Var.v;
        int i2 = ua0Var.x;
        if (i2 == 0) {
            d26.N(obj);
            xc xcVar = new xc((byte) 2);
            ua0Var.x = 1;
            Object objE = jn4.E(this.a, xcVar, ua0Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ja3 ja3Var) {
        va0 va0Var;
        if (ja3Var instanceof va0) {
            va0Var = (va0) ja3Var;
            int i = va0Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                va0Var.x = i - Integer.MIN_VALUE;
            } else {
                va0Var = new va0(this, ja3Var);
            }
        } else {
            va0Var = new va0(this, ja3Var);
        }
        Object obj = va0Var.v;
        int i2 = va0Var.x;
        if (i2 == 0) {
            d26.N(obj);
            xc xcVar = new xc((byte) 3);
            va0Var.x = 1;
            Object objE = jn4.E(this.a, xcVar, va0Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
