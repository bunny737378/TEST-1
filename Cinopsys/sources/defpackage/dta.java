package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dta extends ojg implements ut5 {
    public final /* synthetic */ e4a A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ do7 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dta(boolean z, do7 do7Var, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = z;
        this.z = do7Var;
        this.A = e4aVar;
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
        return ((dta) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new dta(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new dta(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        do7 do7Var = this.z;
        boolean z = this.y;
        jc3 jc3Var = jc3.q;
        e4a e4aVar = this.A;
        switch (b) {
            case 0:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    if (((Boolean) e4aVar.getValue()).booleanValue() && z) {
                        this.x = true;
                        pq6 pq6Var = do7.w;
                        if (do7Var.f(0, 0, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    if (((Boolean) e4aVar.getValue()).booleanValue() && z) {
                        this.x = true;
                        pq6 pq6Var2 = do7.w;
                        if (do7Var.f(0, 0, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
        }
    }
}
