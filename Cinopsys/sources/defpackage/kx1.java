package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kx1 extends v32 {
    public final ut5 w;

    public kx1(ut5 ut5Var, yb3 yb3Var, int i, hp1 hp1Var) {
        super(ut5Var, yb3Var, i, hp1Var);
        this.w = ut5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.v32, defpackage.u32
    public final Object e(vsb vsbVar, ja3 ja3Var) {
        jx1 jx1Var;
        if (ja3Var instanceof jx1) {
            jx1Var = (jx1) ja3Var;
            int i = jx1Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                jx1Var.y = i - Integer.MIN_VALUE;
            } else {
                jx1Var = new jx1(this, (la3) ja3Var);
            }
        } else {
            jx1Var = new jx1(this, (la3) ja3Var);
        }
        Object obj = jx1Var.w;
        int i2 = jx1Var.y;
        if (i2 == 0) {
            d26.N(obj);
            jx1Var.v = vsbVar;
            jx1Var.y = 1;
            Object objE = super.e(vsbVar, jx1Var);
            Object obj2 = jc3.q;
            if (objE == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vsbVar = jx1Var.v;
            d26.N(obj);
        }
        if (vsbVar.w.A()) {
            return woi.a;
        }
        ds.r("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        return null;
    }

    @Override // defpackage.v32, defpackage.u32
    public final u32 f(yb3 yb3Var, int i, hp1 hp1Var) {
        return new kx1(this.w, yb3Var, i, hp1Var);
    }
}
