package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class gk6 extends ojg implements ut5 {
    public final /* synthetic */ rk6 A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gk6(boolean z, rk6 rk6Var, boolean z2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = z;
        this.A = rk6Var;
        this.B = z2;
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
        }
        return ((gk6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                gk6 gk6Var = new gk6(this.z, this.A, this.B, ja3Var, (byte) 0);
                gk6Var.y = obj;
                return gk6Var;
            case 1:
                gk6 gk6Var2 = new gk6(this.z, this.A, this.B, ja3Var, (byte) 1);
                gk6Var2.y = obj;
                return gk6Var2;
            default:
                gk6 gk6Var3 = new gk6(this.z, this.A, this.B, ja3Var, (byte) 2);
                gk6Var3.y = obj;
                return gk6Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Object acdVar;
        Object value;
        uj6 uj6Var;
        Object value2;
        uj6 uj6Var2;
        a3b a3bVar;
        v2 v2VarB;
        b3b b3bVar;
        Object objD;
        Object value3;
        uj6 uj6Var3;
        a3b a3bVar2;
        boolean z;
        Object acdVar2;
        Object value4;
        uj6 uj6Var4;
        Object value5;
        uj6 uj6Var5;
        a3b a3bVar3;
        v2 v2VarB2;
        b3b b3bVar2;
        Object objD2;
        Object value6;
        uj6 uj6Var6;
        a3b a3bVar4;
        boolean z2;
        Object acdVar3;
        Object value7;
        uj6 uj6Var7;
        Object value8;
        uj6 uj6Var8;
        a3b a3bVar5;
        v2 v2VarB3;
        b3b b3bVar3;
        Object objM;
        Object value9;
        uj6 uj6Var9;
        a3b a3bVar6;
        boolean z3;
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 3;
        boolean z4 = this.B;
        jc3 jc3Var = jc3.q;
        rk6 rk6Var = this.A;
        boolean z5 = this.z;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z6 = false;
                n5g n5gVar = rk6Var.u;
                boolean z7 = this.x;
                try {
                    if (!z7) {
                        d26.N(obj);
                        if (!z5) {
                            do {
                                value3 = n5gVar.getValue();
                                uj6Var3 = (uj6) value3;
                                a3bVar2 = uj6Var3.d;
                                z = this.B;
                            } while (!n5gVar.i(value3, uj6.a(uj6Var3, null, null, null, a3b.a(a3bVar2, null, !z, false, z, null, null, 37), null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -9, -1, 63)));
                        }
                        uj6 uj6Var10 = (uj6) n5gVar.getValue();
                        w73 w73VarE = rk6Var.e();
                        ma4 ma4Var = uj6Var10.k;
                        la4 la4Var = uj6Var10.l;
                        if (z4 || z5) {
                            z6 = true;
                        }
                        this.y = null;
                        this.x = true;
                        objD = w73VarE.d(ma4Var, la4Var, 1, z6, this);
                        if (objD == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z7) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objD = obj;
                    }
                    acdVar = (o73) objD;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (!(acdVar instanceof acd)) {
                    o73 o73Var = (o73) acdVar;
                    do {
                        value2 = n5gVar.getValue();
                        uj6Var2 = (uj6) value2;
                        a3bVar = uj6Var2.d;
                        v2VarB = z5 ? rk6.B(a3bVar.a, o73Var.a, new qz4((byte) 24)) : ayc.k0(o73Var.a);
                        if (!z5 || (b3bVar = uj6Var2.d.f) == null) {
                            b3bVar = o73Var.b;
                        }
                    } while (!n5gVar.i(value2, uj6.a(uj6Var2, null, null, null, a3b.a(a3bVar, v2VarB, false, false, false, null, b3bVar, 20), null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -9, -1, 63)));
                    if (!z5) {
                        rk6Var.D();
                    }
                }
                Throwable thA = dcd.a(acdVar);
                if (thA == null) {
                    return woiVar;
                }
                if (thA instanceof CancellationException) {
                    throw thA;
                }
                if (z5) {
                    return woiVar;
                }
                do {
                    value = n5gVar.getValue();
                    uj6Var = (uj6) value;
                } while (!n5gVar.i(value, uj6.a(uj6Var, null, null, null, a3b.a(uj6Var.d, null, false, false, false, gk7.L(thA), null, 37), null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -9, -1, 63)));
                return woiVar;
            case 1:
                boolean z8 = false;
                n5g n5gVar2 = rk6Var.u;
                boolean z9 = this.x;
                try {
                    if (!z9) {
                        d26.N(obj);
                        if (!z5) {
                            do {
                                value6 = n5gVar2.getValue();
                                uj6Var6 = (uj6) value6;
                                a3bVar4 = uj6Var6.a;
                                z2 = this.B;
                            } while (!n5gVar2.i(value6, uj6.a(uj6Var6, a3b.a(a3bVar4, null, !z2, false, z2, null, null, 37), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -2, -1, 63)));
                        }
                        uj6 uj6Var11 = (uj6) n5gVar2.getValue();
                        w73 w73VarE2 = rk6Var.e();
                        na4 na4Var = uj6Var11.e;
                        ga4 ga4VarO = rk6Var.o(uj6Var11, false);
                        if (z4 || z5) {
                            z8 = true;
                        }
                        this.y = null;
                        this.x = true;
                        objD2 = w73VarE2.D(na4Var, 1, ga4VarO, z8, this);
                        if (objD2 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z9) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objD2 = obj;
                    }
                    acdVar2 = (o73) objD2;
                    break;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                if (!(acdVar2 instanceof acd)) {
                    o73 o73Var2 = (o73) acdVar2;
                    do {
                        value5 = n5gVar2.getValue();
                        uj6Var5 = (uj6) value5;
                        a3bVar3 = uj6Var5.a;
                        v2VarB2 = z5 ? rk6.B(a3bVar3.a, o73Var2.a, new qz4((byte) 25)) : ayc.k0(o73Var2.a);
                        if (!z5 || (b3bVar2 = uj6Var5.a.f) == null) {
                            b3bVar2 = o73Var2.b;
                        }
                    } while (!n5gVar2.i(value5, uj6.a(uj6Var5, a3b.a(a3bVar3, v2VarB2, false, false, false, null, b3bVar2, 20), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -2, -1, 63)));
                    rk6Var.J();
                    if (!z5) {
                        rk6Var.D();
                    }
                    if (rk6Var.q.i()) {
                        i53.A(e9e.r(rk6Var), null, null, new ck6(rk6Var, ja3Var, (byte) 2), 3);
                    }
                }
                Throwable thA2 = dcd.a(acdVar2);
                if (thA2 == null) {
                    return woiVar;
                }
                if (thA2 instanceof CancellationException) {
                    throw thA2;
                }
                if (z5) {
                    return woiVar;
                }
                do {
                    value4 = n5gVar2.getValue();
                    uj6Var4 = (uj6) value4;
                } while (!n5gVar2.i(value4, uj6.a(uj6Var4, a3b.a(uj6Var4.a, null, false, false, false, gk7.L(thA2), null, 37), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -2, -1, 63)));
                return woiVar;
            default:
                n5g n5gVar3 = rk6Var.u;
                boolean z10 = this.x;
                try {
                    if (!z10) {
                        d26.N(obj);
                        if (!z5) {
                            do {
                                value9 = n5gVar3.getValue();
                                uj6Var9 = (uj6) value9;
                                a3bVar6 = uj6Var9.b;
                                z3 = this.B;
                            } while (!n5gVar3.i(value9, uj6.a(uj6Var9, null, a3b.a(a3bVar6, null, !z3, false, z3, null, null, 37), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -3, -1, 63)));
                        }
                        uj6 uj6Var12 = (uj6) n5gVar3.getValue();
                        w73 w73VarE3 = rk6Var.e();
                        boolean z11 = false;
                        zb4 zb4Var = uj6Var12.f;
                        ga4 ga4VarO2 = rk6Var.o(uj6Var12, true);
                        if (z4 || z5) {
                            z11 = true;
                        }
                        this.y = null;
                        this.x = true;
                        objM = w73VarE3.m(zb4Var, 1, ga4VarO2, z11, this);
                        if (objM == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z10) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objM = obj;
                    }
                    acdVar3 = (o73) objM;
                    break;
                } catch (Throwable th3) {
                    acdVar3 = new acd(th3);
                }
                if (!(acdVar3 instanceof acd)) {
                    o73 o73Var3 = (o73) acdVar3;
                    do {
                        value8 = n5gVar3.getValue();
                        uj6Var8 = (uj6) value8;
                        a3bVar5 = uj6Var8.b;
                        v2VarB3 = z5 ? rk6.B(a3bVar5.a, o73Var3.a, new qz4((byte) 26)) : ayc.k0(o73Var3.a);
                        if (!z5 || (b3bVar3 = uj6Var8.b.f) == null) {
                            b3bVar3 = o73Var3.b;
                        }
                    } while (!n5gVar3.i(value8, uj6.a(uj6Var8, null, a3b.a(a3bVar5, v2VarB3, false, false, false, null, b3bVar3, 20), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -3, -1, 63)));
                    rk6Var.K();
                    if (!z5) {
                        rk6Var.D();
                    }
                    if (rk6Var.q.i()) {
                        i53.A(e9e.r(rk6Var), null, null, new ck6(rk6Var, ja3Var, b2), 3);
                    }
                }
                Throwable thA3 = dcd.a(acdVar3);
                if (thA3 == null) {
                    return woiVar;
                }
                if (thA3 instanceof CancellationException) {
                    throw thA3;
                }
                if (z5) {
                    return woiVar;
                }
                do {
                    value7 = n5gVar3.getValue();
                    uj6Var7 = (uj6) value7;
                } while (!n5gVar3.i(value7, uj6.a(uj6Var7, null, a3b.a(uj6Var7.b, null, false, false, false, gk7.L(thA3), null, 37), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -3, -1, 63)));
                return woiVar;
        }
    }
}
