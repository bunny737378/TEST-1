package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dk6 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ rk6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dk6(rk6 rk6Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = rk6Var;
        this.A = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((dk6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.A;
        rk6 rk6Var = this.z;
        switch (b) {
            case 0:
                dk6 dk6Var = new dk6(rk6Var, str, ja3Var, (byte) 0);
                dk6Var.y = obj;
                return dk6Var;
            default:
                dk6 dk6Var2 = new dk6(rk6Var, str, ja3Var, (byte) 1);
                dk6Var2.y = obj;
                return dk6Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object acdVar;
        Object acdVar2;
        byte b = this.w;
        rk6 rk6Var = this.z;
        jc3 jc3Var = jc3.q;
        String str = this.A;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        ki6 ki6Var = rk6Var.c;
                        this.y = null;
                        this.x = true;
                        if (ki6Var.g(str, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar = woiVar;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                Throwable thA = dcd.a(acdVar);
                if (thA != null) {
                    vc7 vc7Var = ef8.b;
                    leg.g0("HomeViewModel", "Failed to hide movie recommendation: " + str, thA);
                }
                return woiVar;
            default:
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        ki6 ki6Var2 = rk6Var.c;
                        this.y = null;
                        this.x = true;
                        if (ki6Var2.h(str, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    acdVar2 = woiVar;
                    break;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                Throwable thA2 = dcd.a(acdVar2);
                if (thA2 != null) {
                    vc7 vc7Var2 = ef8.b;
                    leg.g0("HomeViewModel", "Failed to hide show recommendation: " + str, thA2);
                }
                return woiVar;
        }
    }
}
