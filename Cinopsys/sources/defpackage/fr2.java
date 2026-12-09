package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fr2 {
    public static final qpb c = new qpb("comments_source");
    public final eo3 a;
    public final yj b;

    public fr2(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new yj(eo3Var.b(), (byte) 5);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(br2 br2Var, la3 la3Var) {
        cr2 cr2Var;
        if (la3Var instanceof cr2) {
            cr2Var = (cr2) la3Var;
            int i = cr2Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                cr2Var.x = i - Integer.MIN_VALUE;
            } else {
                cr2Var = new cr2(this, la3Var);
            }
        } else {
            cr2Var = new cr2(this, la3Var);
        }
        Object obj = cr2Var.v;
        int i2 = cr2Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            p6 p6Var = new p6(br2Var, ja3Var, (byte) 12);
            cr2Var.x = 1;
            Object objE = jn4.E(this.a, p6Var, cr2Var);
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
