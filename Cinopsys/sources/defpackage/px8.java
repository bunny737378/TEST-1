package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class px8 extends ojg implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px8(poj pojVar, long j, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.w = (byte) 2;
        this.y = pojVar;
        this.z = j;
        this.A = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((px8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.A;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                return new px8((byte) 0, this.z, ja3Var, (xx8) obj2, (n0a) obj);
            case 1:
                return new px8((byte) 1, this.z, ja3Var, (xx8) obj2, (cze) obj);
            case 2:
                return new px8((poj) obj2, this.z, (String) obj, ja3Var);
            case 3:
                return new px8((byte) 3, this.z, ja3Var, (etj) obj2, (n0a) obj);
            default:
                return new px8((byte) 4, this.z, ja3Var, (etj) obj2, (cze) obj);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        long j = this.z;
        Object obj2 = this.A;
        Object obj3 = this.y;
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
                mv9 mv9Var = ((xx8) obj3).i;
                String str = ((n0a) obj2).b;
                this.x = true;
                return mv9Var.F(str, j, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ate ateVar = ((xx8) obj3).h;
                String str2 = ((cze) obj2).b;
                this.x = true;
                return ateVar.Q(j, this, str2) == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                erj erjVar = ((poj) obj3).a;
                this.x = true;
                bm2 bm2Var = erjVar.a;
                Object objE = bm2Var.e(qo6.f, tb2.m("sync/lists/", j), new arj((String) obj2, (byte) 3), new qcj(bm2Var, (byte) 22), this);
                return objE == jc3Var ? jc3Var : objE;
            case 3:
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
                mv9 mv9Var2 = ((etj) obj3).i;
                String str3 = ((n0a) obj2).b;
                this.x = true;
                return mv9Var2.F(str3, j, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ate ateVar2 = ((etj) obj3).h;
                String str4 = ((cze) obj2).b;
                this.x = true;
                return ateVar2.Q(j, this, str4) == jc3Var ? jc3Var : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ px8(byte b, long j, ja3 ja3Var, Object obj, Object obj2) {
        super(1, ja3Var);
        this.w = b;
        this.y = obj;
        this.A = obj2;
        this.z = j;
    }
}
