package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ns3 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ do7 y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns3(int i, do7 do7Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.z = i;
        this.y = do7Var;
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
            case 1:
                break;
            case 2:
                break;
        }
        return ((ns3) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        do7 do7Var = this.y;
        int i = this.z;
        switch (b) {
            case 0:
                return new ns3(do7Var, i, ja3Var, (byte) 0);
            case 1:
                return new ns3(do7Var, i, ja3Var, (byte) 1);
            case 2:
                return new ns3(do7Var, i, ja3Var, (byte) 2);
            default:
                return new ns3(i, do7Var, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        do7 do7Var = this.y;
        int i = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (do7Var.i.a() || ((c4b) do7Var.d.b).h() == i) {
                    return woiVar;
                }
                this.x = true;
                return do7.k(do7Var, i, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    pq6 pq6Var = do7.w;
                    return do7Var.f(i, 0, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    pq6 pq6Var2 = do7.w;
                    return do7Var.f(i + 1, 0, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (i <= 0) {
                    return woiVar;
                }
                this.x = true;
                pq6 pq6Var3 = do7.w;
                return do7Var.f(0, 0, this) == jc3Var ? jc3Var : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ns3(do7 do7Var, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = do7Var;
        this.z = i;
    }
}
