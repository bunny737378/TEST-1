package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class qcc extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ yec y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qcc(byte b, ja3 ja3Var, yec yecVar) {
        super(2, ja3Var);
        this.w = b;
        this.y = yecVar;
    }

    private final Object A(Object obj) {
        boolean z = this.x;
        ja3 ja3Var = null;
        if (!z) {
            d26.N(obj);
            yec yecVar = this.y;
            rg5 rg5VarP = qt.p(bv3.p(jn4.D(yecVar.u.a.a, new String[]{"smart_lists"}, new pse(ja3Var, (byte) 18)), yecVar.z.e, leg.a0(new yj(yecVar.R, (byte) 22)), new k93(yecVar, ja3Var, (byte) 3)), 300L);
            cdc cdcVar = new cdc(yecVar, (byte) 16);
            this.x = true;
            Object objA = rg5VarP.a(cdcVar, this);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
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

    private final Object B(Object obj) {
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            yec yecVar = this.y;
            ba0 ba0VarA = yecVar.N.a();
            cdc cdcVar = new cdc(yecVar, (byte) 17);
            this.x = true;
            Object objA = ba0VarA.a(cdcVar, this);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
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

    private final Object C(Object obj) {
        Object value;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            this.x = true;
            Object objP = bf3.p(800L, this);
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
        n5g n5gVar = this.y.R;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -67108865, -1, -1, 7)));
        return woi.a;
    }

    private final Object E(Object obj) {
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            g38 g38Var = this.y.t;
            this.x = true;
            Object objN = g38Var.n(0L, this);
            jc3 jc3Var = jc3.q;
            if (objN == jc3Var) {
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

    private final Object z(Object obj) {
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            cpe cpeVar = this.y.Q;
            this.x = true;
            Object objI = cpeVar.i(1800000L, this);
            jc3 jc3Var = jc3.q;
            if (objI == jc3Var) {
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

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        yec yecVar = this.y;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                qcc qccVar = new qcc((byte) 0, (ja3) obj2, yecVar);
                qccVar.x = zBooleanValue;
                qccVar.x(woiVar);
                return woiVar;
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                qcc qccVar2 = new qcc((byte) 1, (ja3) obj2, yecVar);
                qccVar2.x = zBooleanValue2;
                qccVar2.x(woiVar);
                return woiVar;
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                qcc qccVar3 = new qcc((byte) 2, (ja3) obj2, yecVar);
                qccVar3.x = zBooleanValue3;
                qccVar3.x(woiVar);
                return woiVar;
            case 3:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                qcc qccVar4 = new qcc((byte) 3, (ja3) obj2, yecVar);
                qccVar4.x = zBooleanValue4;
                qccVar4.x(woiVar);
                return woiVar;
            case 4:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((qcc) v((ja3) obj2, (kb0) obj)).x(woiVar);
            case 9:
                ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case 10:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((qcc) v((ja3) obj2, (kb0) obj)).x(woiVar);
            case 12:
                ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 15:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 20:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 23:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((qcc) v((ja3) obj2, bool)).x(woiVar);
            case 24:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 25:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 27:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((qcc) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        yec yecVar = this.y;
        switch (b) {
            case 0:
                qcc qccVar = new qcc((byte) 0, ja3Var, yecVar);
                qccVar.x = ((Boolean) obj).booleanValue();
                return qccVar;
            case 1:
                qcc qccVar2 = new qcc((byte) 1, ja3Var, yecVar);
                qccVar2.x = ((Boolean) obj).booleanValue();
                return qccVar2;
            case 2:
                qcc qccVar3 = new qcc((byte) 2, ja3Var, yecVar);
                qccVar3.x = ((Boolean) obj).booleanValue();
                return qccVar3;
            case 3:
                qcc qccVar4 = new qcc((byte) 3, ja3Var, yecVar);
                qccVar4.x = ((Boolean) obj).booleanValue();
                return qccVar4;
            case 4:
                return new qcc((byte) 4, ja3Var, yecVar);
            case 5:
                return new qcc((byte) 5, ja3Var, yecVar);
            case 6:
                return new qcc((byte) 6, ja3Var, yecVar);
            case 7:
                return new qcc((byte) 7, ja3Var, yecVar);
            case 8:
                return new qcc((byte) 8, ja3Var, yecVar);
            case 9:
                return new qcc((byte) 9, ja3Var, yecVar);
            case 10:
                return new qcc((byte) 10, ja3Var, yecVar);
            case 11:
                return new qcc((byte) 11, ja3Var, yecVar);
            case 12:
                return new qcc((byte) 12, ja3Var, yecVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new qcc((byte) 13, ja3Var, yecVar);
            case 14:
                return new qcc((byte) 14, ja3Var, yecVar);
            case 15:
                return new qcc((byte) 15, ja3Var, yecVar);
            case 16:
                return new qcc((byte) 16, ja3Var, yecVar);
            case 17:
                return new qcc((byte) 17, ja3Var, yecVar);
            case 18:
                return new qcc((byte) 18, ja3Var, yecVar);
            case 19:
                return new qcc((byte) 19, ja3Var, yecVar);
            case 20:
                return new qcc((byte) 20, ja3Var, yecVar);
            case 21:
                return new qcc((byte) 21, ja3Var, yecVar);
            case 22:
                return new qcc((byte) 22, ja3Var, yecVar);
            case 23:
                return new qcc((byte) 23, ja3Var, yecVar);
            case 24:
                return new qcc((byte) 24, ja3Var, yecVar);
            case 25:
                return new qcc((byte) 25, ja3Var, yecVar);
            case 26:
                return new qcc((byte) 26, ja3Var, yecVar);
            case 27:
                return new qcc((byte) 27, ja3Var, yecVar);
            default:
                return new qcc((byte) 28, ja3Var, yecVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objH;
        Object value;
        Object objJ;
        Object value2;
        byte b = this.w;
        byte b2 = 6;
        int i = 3;
        byte b3 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        yec yecVar = this.y;
        byte b4 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                d26.N(obj);
                n5g n5gVar = yecVar.R;
                while (true) {
                    Object value3 = n5gVar.getValue();
                    boolean z2 = z;
                    if (n5gVar.i(value3, lcc.b((lcc) value3, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, z2, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -8193, -1, 7))) {
                        return woiVar;
                    }
                    z = z2;
                }
                break;
            case 1:
                boolean z3 = this.x;
                d26.N(obj);
                n5g n5gVar2 = yecVar.R;
                while (true) {
                    Object value4 = n5gVar2.getValue();
                    boolean z4 = z3;
                    if (n5gVar2.i(value4, lcc.b((lcc) value4, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, z4, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -16385, -1, 7))) {
                        return woiVar;
                    }
                    z3 = z4;
                }
                break;
            case 2:
                boolean z5 = this.x;
                d26.N(obj);
                n5g n5gVar3 = yecVar.R;
                while (true) {
                    Object value5 = n5gVar3.getValue();
                    boolean z6 = z5;
                    if (n5gVar3.i(value5, lcc.b((lcc) value5, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, z6, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, -1, -32769, -1, 7))) {
                        return woiVar;
                    }
                    z5 = z6;
                }
                break;
            case 3:
                boolean z7 = this.x;
                d26.N(obj);
                n5g n5gVar4 = yecVar.R;
                while (true) {
                    Object value6 = n5gVar4.getValue();
                    boolean z8 = z7;
                    if (n5gVar4.i(value6, lcc.b((lcc) value6, z8, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, -2, -1, -1, -1, 7))) {
                        return woiVar;
                    }
                    z7 = z8;
                }
                break;
            case 4:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    ph5 ph5Var = yecVar.h.b;
                    cdc cdcVar = new cdc(yecVar, (byte) 0);
                    this.x = true;
                    if (ph5Var.a(cdcVar, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 5:
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    ph5 ph5VarP = bv3.p(new ba0(yecVar.b, (byte) 7), yecVar.K.p, yecVar.J.d, new kx5(4, (ja3) null, (byte) 2));
                    cdc cdcVar2 = new cdc(yecVar, (byte) 1);
                    this.x = true;
                    if (ph5VarP.a(cdcVar2, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 6:
                boolean z11 = this.x;
                if (!z11) {
                    d26.N(obj);
                    l5g l5gVar = yecVar.e.n;
                    cdc cdcVar3 = new cdc(yecVar, (byte) 2);
                    this.x = true;
                    if (l5gVar.a(cdcVar3, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z11) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 7:
                boolean z12 = this.x;
                if (!z12) {
                    d26.N(obj);
                    rg5 rg5VarA0 = leg.a0(di5.b(new ba0(yecVar.b, (byte) 7), new pdc(objArr == true ? 1 : 0, ja3Var, yecVar)));
                    cdc cdcVar4 = new cdc(yecVar, (byte) 3);
                    this.x = true;
                    if (rg5VarA0.a(cdcVar4, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z12) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 8:
                boolean z13 = this.x;
                if (!z13) {
                    d26.N(obj);
                    hhi hhiVar = yecVar.p;
                    this.x = true;
                    objH = hhiVar.h(this);
                    if (objH == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z13) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objH = obj;
                }
                Map map = (Map) objH;
                n5g n5gVar5 = yecVar.R;
                do {
                    value = n5gVar5.getValue();
                } while (!n5gVar5.i(value, lcc.b((lcc) value, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, ayc.l0(map), null, null, null, null, null, -1, -1, -1, -536870913, 7)));
                return woiVar;
            case 9:
                boolean z14 = this.x;
                if (z14) {
                    if (!z14) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        d26.N(obj);
                    }
                    return null;
                }
                d26.N(obj);
                oyc oycVar = yecVar.n.e;
                qcc qccVar = new qcc((byte) 8, ja3Var, yecVar);
                this.x = true;
                if (ual.u(oycVar, qccVar, this) == jc3Var) {
                    return jc3Var;
                }
                ds.r("SharedFlow never completes, this call should never return.");
                return null;
            case 10:
                boolean z15 = this.x;
                byte b5 = 1;
                if (!z15) {
                    d26.N(obj);
                    rg5 rg5VarA1 = leg.a0(di5.b(new ba0(yecVar.b, (byte) 7), new pdc(b5, ja3Var, yecVar)));
                    cdc cdcVar5 = new cdc(yecVar, (byte) 4);
                    this.x = true;
                    if (rg5VarA1.a(cdcVar5, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z15) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 11:
                boolean z16 = this.x;
                if (!z16) {
                    d26.N(obj);
                    hhi hhiVar2 = yecVar.p;
                    this.x = true;
                    objJ = hhiVar2.j(this);
                    if (objJ == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z16) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objJ = obj;
                }
                Map map2 = (Map) objJ;
                n5g n5gVar6 = yecVar.R;
                do {
                    value2 = n5gVar6.getValue();
                } while (!n5gVar6.i(value2, lcc.b((lcc) value2, false, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, false, false, false, false, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, false, false, null, null, null, null, null, null, null, null, ayc.l0(map2), null, null, null, null, -1, -1, -1, -1073741825, 7)));
                return woiVar;
            case 12:
                boolean z17 = this.x;
                if (z17) {
                    if (!z17) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        d26.N(obj);
                    }
                    return null;
                }
                d26.N(obj);
                oyc oycVar2 = yecVar.n.e;
                qcc qccVar2 = new qcc((byte) 11, ja3Var, yecVar);
                this.x = true;
                if (ual.u(oycVar2, qccVar2, this) == jc3Var) {
                    return jc3Var;
                }
                ds.r("SharedFlow never completes, this call should never return.");
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z18 = this.x;
                if (!z18) {
                    d26.N(obj);
                    rg5 rg5VarP = qt.p(yecVar.l.k(), 300L);
                    cdc cdcVar6 = new cdc(yecVar, (byte) 5);
                    this.x = true;
                    if (rg5VarP.a(cdcVar6, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z18) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 14:
                boolean z19 = this.x;
                if (!z19) {
                    d26.N(obj);
                    f42 f42VarB = di5.b(new ba0(yecVar.b, (byte) 7), new pdc((byte) 2, ja3Var, yecVar));
                    oyc oycVar3 = yecVar.g.j;
                    j03 j03Var = new j03(3, null, (byte) 2);
                    cdc cdcVar7 = new cdc(yecVar, (byte) 6);
                    this.x = true;
                    Object objM = d26.m(this, cdcVar7, z63.u, new ci5(j03Var, (ja3) null, (byte) 4), new rg5[]{f42VarB, oycVar3});
                    if (objM != jc3Var) {
                        objM = woiVar;
                    }
                    if (objM == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z19) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 15:
                boolean z20 = this.x;
                if (!z20) {
                    d26.N(obj);
                    rg5 rg5VarP2 = qt.p(jn4.D(yecVar.c.b.a, new String[]{"genres", "hidden_items", "movies", "media_cache"}, new va8(2, ja3Var, (byte) 28)), 300L);
                    cdc cdcVar8 = new cdc(yecVar, (byte) 7);
                    this.x = true;
                    if (rg5VarP2.a(cdcVar8, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z20) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 16:
                boolean z21 = this.x;
                if (!z21) {
                    d26.N(obj);
                    rg5 rg5VarP3 = qt.p(yecVar.c.d(false), 300L);
                    oyc oycVar4 = yecVar.g.j;
                    mdc mdcVar = new mdc(3, null, (byte) 1);
                    cdc cdcVar9 = new cdc(yecVar, (byte) 8);
                    this.x = true;
                    Object objM2 = d26.m(this, cdcVar9, z63.u, new ci5(mdcVar, (ja3) null, (byte) 4), new rg5[]{rg5VarP3, oycVar4});
                    if (objM2 != jc3Var) {
                        objM2 = woiVar;
                    }
                    if (objM2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z21) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 17:
                boolean z22 = this.x;
                if (!z22) {
                    d26.N(obj);
                    rg5 rg5VarP4 = qt.p(jn4.D(yecVar.c.c.a, new String[]{"hidden_items", "shows", "media_cache"}, new ab4(objArr3 == true ? 1 : 0, ja3Var, (byte) 21, objArr2 == true ? 1 : 0)), 300L);
                    oyc oycVar5 = yecVar.g.j;
                    mdc mdcVar2 = new mdc(3, null, (byte) 2);
                    cdc cdcVar10 = new cdc(yecVar, (byte) 9);
                    this.x = true;
                    Object objM3 = d26.m(this, cdcVar10, z63.u, new ci5(mdcVar2, (ja3) null, (byte) 4), new rg5[]{rg5VarP4, oycVar5});
                    if (objM3 != jc3Var) {
                        objM3 = woiVar;
                    }
                    if (objM3 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z22) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 18:
                boolean z23 = this.x;
                if (!z23) {
                    d26.N(obj);
                    rg5 rg5VarP5 = qt.p(yecVar.t.s, 300L);
                    cdc cdcVar11 = new cdc(yecVar, (byte) 10);
                    this.x = true;
                    if (rg5VarP5.a(cdcVar11, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z23) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 19:
                vd6 vd6Var = yecVar.o;
                boolean z24 = this.x;
                if (!z24) {
                    d26.N(obj);
                    rg5 rg5VarP6 = qt.p(bv3.p(vd6Var.l(de6.u), vd6Var.l(de6.v), vd6Var.l(de6.t), new aya(4, null, (byte) 3)), 300L);
                    cdc cdcVar12 = new cdc(yecVar, (byte) 11);
                    this.x = true;
                    if (rg5VarP6.a(cdcVar12, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z24) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 20:
                boolean z25 = this.x;
                if (!z25) {
                    d26.N(obj);
                    rg5 rg5VarP7 = qt.p(new c83(yecVar.t.q, yecVar.y.b, new qdc(i, ja3Var, b3), (byte) 1), 300L);
                    cdc cdcVar13 = new cdc(yecVar, (byte) 12);
                    this.x = true;
                    if (rg5VarP7.a(cdcVar13, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z25) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 21:
                z6c z6cVar = yecVar.c;
                boolean z26 = this.x;
                if (!z26) {
                    d26.N(obj);
                    mv9 mv9Var = z6cVar.b;
                    c83 c83VarD = jn4.D(mv9Var.a, new String[]{"genres", "movies", "media_cache", "hidden_items"}, new wu9(mv9Var, ja3Var, b2));
                    mv9 mv9Var2 = z6cVar.b;
                    rg5 rg5VarA2 = leg.a0(qt.p(new ba1(bv3.p(c83VarD, jn4.D(mv9Var2.a, new String[]{"genres", "movies", "media_cache", "hidden_items"}, new wu9(mv9Var2, ja3Var, (byte) 8)), yecVar.a0.j, new kx5(4, (ja3) null, (byte) 3)), (byte) 16), 300L));
                    cdc cdcVar14 = new cdc(yecVar, (byte) 14);
                    this.x = true;
                    if (rg5VarA2.a(cdcVar14, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z26) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 22:
                boolean z27 = this.x;
                if (!z27) {
                    d26.N(obj);
                    rg5 rg5VarP8 = qt.p(new c83(jn4.D(yecVar.v.a.a, new String[]{"saved_filters"}, new fv9(ja3Var, (byte) 15)), yecVar.A.e, new qdc(i, ja3Var, b4), (byte) 1), 300L);
                    cdc cdcVar15 = new cdc(yecVar, (byte) 15);
                    this.x = true;
                    if (rg5VarP8.a(cdcVar15, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z27) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 23:
                return z(obj);
            case 24:
                return A(obj);
            case 25:
                return B(obj);
            case 26:
                return C(obj);
            case 27:
                return E(obj);
            default:
                boolean z28 = this.x;
                if (!z28) {
                    d26.N(obj);
                    cpe cpeVar = yecVar.Q;
                    this.x = true;
                    if (cpeVar.h(false, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z28) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
