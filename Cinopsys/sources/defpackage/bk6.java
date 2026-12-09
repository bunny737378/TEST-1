package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bk6 extends ojg implements ut5 {
    public final /* synthetic */ rk6 A;
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ uj6 y;
    public final /* synthetic */ uj6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bk6(uj6 uj6Var, uj6 uj6Var2, rk6 rk6Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = uj6Var;
        this.z = uj6Var2;
        this.A = rk6Var;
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
        return ((bk6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new bk6(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new bk6(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String strD;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        uj6 uj6Var = this.y;
        uj6 uj6Var2 = this.z;
        rk6 rk6Var = this.A;
        mp4 mp4Var = mp4.q;
        switch (b) {
            case 0:
                yh6 yh6Var = rk6Var.g;
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    if (!e77.i(uj6Var.m, uj6Var2.m)) {
                        this.x = (byte) 1;
                        if (yh6Var.h(mp4Var, this) != jc3Var) {
                        }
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
                if (uj6Var.m0.equals(uj6Var2.m0)) {
                    return woiVar;
                }
                String strD2 = new rc5(null, null, null, null, null, null, null, null, null, null, null, 2047).d();
                this.x = (byte) 2;
                if (yh6Var.g(strD2, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            default:
                yh6 yh6Var2 = rk6Var.g;
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    if (!e77.i(uj6Var.n, uj6Var2.n)) {
                        this.x = (byte) 1;
                        if (yh6Var2.k(mp4Var, this) != jc3Var) {
                        }
                    }
                    return jc3Var;
                }
                if (b3 == 1) {
                    d26.N(obj);
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            d26.N(obj);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                if (uj6Var.n0.equals(uj6Var2.n0)) {
                    return woiVar;
                }
                strD = new rc5(null, null, null, null, null, null, null, null, null, null, null, 2047).d();
                this.x = (byte) 3;
                if (yh6Var2.j(strD, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
                if (!e77.i(uj6Var.p, uj6Var2.p)) {
                    this.x = (byte) 2;
                    if (yh6Var2.l(mp4Var, this) != jc3Var) {
                        if (uj6Var.n0.equals(uj6Var2.n0)) {
                            return woiVar;
                        }
                        strD = new rc5(null, null, null, null, null, null, null, null, null, null, null, 2047).d();
                        this.x = (byte) 3;
                        if (yh6Var2.j(strD, this) != jc3Var) {
                            return woiVar;
                        }
                    }
                } else {
                    if (uj6Var.n0.equals(uj6Var2.n0)) {
                        return woiVar;
                    }
                    strD = new rc5(null, null, null, null, null, null, null, null, null, null, null, 2047).d();
                    this.x = (byte) 3;
                    if (yh6Var2.j(strD, this) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
        }
    }
}
