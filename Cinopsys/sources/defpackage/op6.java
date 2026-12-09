package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class op6 extends ojg implements ut5 {
    public boolean w;
    public /* synthetic */ long x;

    public op6() {
        super(2, null);
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((op6) v((ja3) obj2, Long.valueOf(((Number) obj).longValue()))).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        op6 op6Var = new op6(2, ja3Var);
        op6Var.x = ((Number) obj).longValue();
        return op6Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        long j = this.x;
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            this.x = j;
            this.w = true;
            Object objP = bf3.p(j, this);
            jc3 jc3Var = jc3.q;
            if (objP == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
