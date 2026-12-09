package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cxb implements rg5 {
    public final /* synthetic */ f42 q;
    public final /* synthetic */ boolean t;

    public cxb(f42 f42Var, boolean z) {
        this.q = f42Var;
        this.t = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) throws Throwable {
        zwb zwbVar;
        if (ja3Var instanceof zwb) {
            zwbVar = (zwb) ja3Var;
            int i = zwbVar.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                zwbVar.w = i - Integer.MIN_VALUE;
            } else {
                zwbVar = new zwb(this, ja3Var);
            }
        } else {
            zwbVar = new zwb(this, ja3Var);
        }
        Object obj = zwbVar.v;
        int i2 = zwbVar.w;
        if (i2 == 0) {
            d26.N(obj);
            bxb bxbVar = new bxb(sg5Var, this.t);
            zwbVar.w = 1;
            Object objA = this.q.a(bxbVar, zwbVar);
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
