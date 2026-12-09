package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o25 extends ojg implements wt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Throwable y;
    public /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o25(Object obj, ja3 ja3Var, byte b) {
        super(4, ja3Var);
        this.w = b;
        this.A = obj;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj5 = this.A;
        Throwable th = (Throwable) obj2;
        long jLongValue = ((Number) obj3).longValue();
        ja3 ja3Var = (ja3) obj4;
        switch (b) {
            case 0:
                o25 o25Var = new o25((un) obj5, ja3Var, (byte) 0);
                o25Var.y = th;
                o25Var.z = jLongValue;
                return o25Var.x(woiVar);
            default:
                o25 o25Var2 = new o25((sy) obj5, ja3Var, (byte) 1);
                o25Var2.y = th;
                o25Var2.z = jLongValue;
                return o25Var2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        boolean z = false;
        Object obj2 = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                Throwable th = this.y;
                long j = this.z;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    if (j < 3 && ((Boolean) ((un) obj2).j(th)).booleanValue()) {
                        long jPow = (long) (Math.pow(2.0d, j) * 1000.0d);
                        if (jPow > 10000) {
                            jPow = 10000;
                        }
                        this.y = null;
                        this.z = j;
                        this.x = true;
                        if (bf3.p(jPow, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return Boolean.valueOf(z);
                }
                if (!z2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                z = true;
                return Boolean.valueOf(z);
            default:
                Throwable th2 = this.y;
                long j2 = this.z;
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    if (j2 < 1) {
                        this.y = null;
                        this.z = j2;
                        this.x = true;
                        ((sy) obj2).p(th2, this);
                        obj = Boolean.TRUE;
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return Boolean.valueOf(z);
                }
                if (!z3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (((Boolean) obj).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
