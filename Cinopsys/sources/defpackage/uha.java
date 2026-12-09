package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uha implements rg5 {
    public final /* synthetic */ bg9 q;
    public final /* synthetic */ int t;

    public uha(bg9 bg9Var, int i) {
        this.q = bg9Var;
        this.t = i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        rha rhaVar;
        if (ja3Var instanceof rha) {
            rhaVar = (rha) ja3Var;
            int i = rhaVar.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                rhaVar.w = i - Integer.MIN_VALUE;
            } else {
                rhaVar = new rha(this, ja3Var);
            }
        } else {
            rhaVar = new rha(this, ja3Var);
        }
        Object obj = rhaVar.v;
        int i2 = rhaVar.w;
        if (i2 == 0) {
            d26.N(obj);
            tha thaVar = new tha(sg5Var, this.t);
            rhaVar.w = 1;
            Object objA = this.q.a(thaVar, rhaVar);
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
