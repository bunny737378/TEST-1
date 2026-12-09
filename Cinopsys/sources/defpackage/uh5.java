package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class uh5 implements rg5 {
    public final /* synthetic */ rg5 q;
    public final /* synthetic */ byte t;

    /* JADX WARN: Multi-variable type inference failed */
    public uh5(rg5 rg5Var, int i) {
        this.q = rg5Var;
        this.t = i;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        th5 th5Var;
        Object obj;
        if (ja3Var instanceof th5) {
            th5Var = (th5) ja3Var;
            int i = th5Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                th5Var.w = i - Integer.MIN_VALUE;
            } else {
                th5Var = new th5(this, ja3Var);
            }
        } else {
            th5Var = new th5(this, ja3Var);
        }
        Object obj2 = th5Var.v;
        int i2 = th5Var.w;
        if (i2 == 0) {
            d26.N(obj2);
            Object obj3 = new Object();
            m1d m1dVar = new m1d();
            try {
                rg5 rg5Var = this.q;
                wh5 wh5Var = new wh5(m1dVar, this.t, sg5Var, obj3);
                th5Var.y = obj3;
                th5Var.w = 1;
                Object objA = rg5Var.a(wh5Var, th5Var);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            } catch (k e) {
                e = e;
                obj = obj3;
                if (e.q != obj) {
                    throw e;
                }
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = th5Var.y;
            try {
                d26.N(obj2);
            } catch (k e2) {
                e = e2;
                if (e.q != obj) {
                    throw e;
                }
            }
        }
        return woi.a;
    }
}
