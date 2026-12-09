package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s3e implements rg5 {
    public final /* synthetic */ rg5 q;
    public final /* synthetic */ pe6 t;
    public final /* synthetic */ int u;

    public s3e(rg5 rg5Var, pe6 pe6Var, int i) {
        this.q = rg5Var;
        this.t = pe6Var;
        this.u = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        p3e p3eVar;
        if (ja3Var instanceof p3e) {
            p3eVar = (p3e) ja3Var;
            int i = p3eVar.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                p3eVar.w = i - Integer.MIN_VALUE;
            } else {
                p3eVar = new p3e(this, ja3Var);
            }
        } else {
            p3eVar = new p3e(this, ja3Var);
        }
        Object obj = p3eVar.v;
        int i2 = p3eVar.w;
        if (i2 == 0) {
            d26.N(obj);
            r3e r3eVar = new r3e(sg5Var, this.t, this.u);
            p3eVar.w = 1;
            Object objA = this.q.a(r3eVar, p3eVar);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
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
