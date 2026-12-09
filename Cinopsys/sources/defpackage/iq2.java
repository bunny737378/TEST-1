package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iq2 {
    public static final qpb c = new qpb("comment_language");
    public final eo3 a;
    public final yj b;

    public iq2(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new yj(eo3Var.b(), (byte) 4);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, la3 la3Var) {
        fq2 fq2Var;
        if (la3Var instanceof fq2) {
            fq2Var = (fq2) la3Var;
            int i = fq2Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                fq2Var.x = i - Integer.MIN_VALUE;
            } else {
                fq2Var = new fq2(this, la3Var);
            }
        } else {
            fq2Var = new fq2(this, la3Var);
        }
        Object obj = fq2Var.v;
        int i2 = fq2Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            n90 n90Var = new n90(str, ja3Var, (byte) 10);
            fq2Var.x = 1;
            Object objE = jn4.E(this.a, n90Var, fq2Var);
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
