package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hu6 extends ojg implements ut5 {
    public final /* synthetic */ e4a A;
    public final /* synthetic */ byte w = 1;
    public byte x;
    public /* synthetic */ int y;
    public final /* synthetic */ qx3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu6(int i, qx3 qx3Var, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = i;
        this.z = qx3Var;
        this.A = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((hu6) v((ja3) obj2, Integer.valueOf(((Number) obj).intValue()))).x(woiVar);
            default:
                return ((hu6) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        e4a e4aVar = this.A;
        qx3 qx3Var = this.z;
        switch (b) {
            case 0:
                hu6 hu6Var = new hu6(qx3Var, e4aVar, ja3Var);
                hu6Var.y = ((Number) obj).intValue();
                return hu6Var;
            default:
                return new hu6(this.y, qx3Var, e4aVar, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        qx3 qx3Var = this.z;
        e4a e4aVar = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                int i = this.y;
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    this.y = i;
                    this.x = (byte) 1;
                    if (bf3.p(100L, this) != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    return woiVar;
                }
                this.y = i;
                this.x = (byte) 2;
                if (u2b.u(qx3Var, i, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            default:
                int i2 = this.y;
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    if (i2 <= 1 || ((Boolean) e4aVar.getValue()).booleanValue()) {
                        return woiVar;
                    }
                    this.x = (byte) 1;
                    if (bf3.p(6000L, this) != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                int iH = (((c4b) qx3Var.e.u).h() + 1) % i2;
                this.x = (byte) 2;
                if (qx3Var.f(iH, ayc.e0(0.0f, 0.0f, null, 7), this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu6(qx3 qx3Var, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = qx3Var;
        this.A = e4aVar;
    }
}
