package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cn3 {
    public final eo3 a;

    public cn3(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, a3d a3dVar, la3 la3Var) {
        bn3 bn3Var;
        if (la3Var instanceof bn3) {
            bn3Var = (bn3) la3Var;
            int i = bn3Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                bn3Var.x = i - Integer.MIN_VALUE;
            } else {
                bn3Var = new bn3(this, la3Var);
            }
        } else {
            bn3Var = new bn3(this, la3Var);
        }
        Object obj = bn3Var.v;
        int i2 = bn3Var.x;
        if (i2 == 0) {
            d26.N(obj);
            xh xhVar = new xh((Object) this, str, (Object) a3dVar, (ja3) null, (byte) 4);
            bn3Var.x = 1;
            Object objE = jn4.E(this.a, xhVar, bn3Var);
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
