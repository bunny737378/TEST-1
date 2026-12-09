package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rj2 {
    public static final qpb c = new qpb("collapsed_sections");
    public final eo3 a;
    public final oyc b;

    public rj2(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        yj yjVar = new yj(eo3Var.b(), (byte) 3);
        ay3 ay3Var = xc4.a;
        this.b = rn3.W(qgl.K(yjVar, gx3.u), hc3Var, nqe.a, tp4.q);
    }

    public final oyc a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var, String str, boolean z) {
        oj2 oj2Var;
        if (la3Var instanceof oj2) {
            oj2Var = (oj2) la3Var;
            int i = oj2Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                oj2Var.x = i - Integer.MIN_VALUE;
            } else {
                oj2Var = new oj2(this, la3Var);
            }
        } else {
            oj2Var = new oj2(this, la3Var);
        }
        Object obj = oj2Var.v;
        int i2 = oj2Var.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            f7 f7Var = new f7(z, str, ja3Var, b);
            oj2Var.x = 1;
            Object objE = jn4.E(this.a, f7Var, oj2Var);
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
