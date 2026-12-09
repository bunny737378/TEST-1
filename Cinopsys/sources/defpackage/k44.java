package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class k44 extends ojg implements ut5 {
    public Object A;
    public /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k44(w44 w44Var, y9h y9hVar, int i, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.A = w44Var;
        this.B = y9hVar;
        this.y = i;
        this.z = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((k44) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((k44) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((k44) v((ja3) obj2, (hqd) obj)).x(woiVar);
            case 3:
                return ((k44) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 4:
                return ((k44) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((k44) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((k44) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new k44((w44) this.A, (y9h) this.B, this.y, this.z, ja3Var);
            case 1:
                return new k44((fx4) this.A, this.y, (hx4) this.B, this.z, ja3Var);
            case 2:
                k44 k44Var = new k44(this.B, this.y, this.z, ja3Var, (byte) 2);
                k44Var.A = obj;
                return k44Var;
            case 3:
                k44 k44Var2 = new k44(this.y, this.z, ja3Var);
                k44Var2.B = obj;
                return k44Var2;
            case 4:
                k44 k44Var3 = new k44(this.B, this.y, this.z, ja3Var, (byte) 4);
                k44Var3.A = obj;
                return k44Var3;
            case 5:
                k44 k44Var4 = new k44(this.B, this.y, this.z, ja3Var, (byte) 5);
                k44Var4.A = obj;
                return k44Var4;
            default:
                return new k44((yec) this.A, this.y, this.z, (String) this.B, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Object value;
        ix4 ix4Var;
        Object value2;
        ix4 ix4Var2;
        Object objT;
        Object value3;
        ix4 ix4Var3;
        jjd jjdVar;
        Object objQ;
        Object acdVar;
        Object value4;
        fta ftaVar;
        ltc ltcVar;
        Object value5;
        Object objT2;
        Object acdVar2;
        Object value6;
        pxa pxaVar;
        ltc ltcVar2;
        Object value7;
        Object objQ2;
        byte b = this.w;
        int i = this.z;
        int i2 = this.y;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        switch (b) {
            case 0:
                w44 w44Var = (w44) this.A;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                y9h y9hVar = (y9h) this.B;
                w44Var.getClass();
                k3b k3bVarL = w44.l(y9hVar);
                String str = (String) k3bVarL.q;
                String str2 = (String) k3bVarL.t;
                stb stbVar = w44Var.g;
                this.x = true;
                Object objM0 = leg.M0(this, new i7(this.y, str, str2, this.z, (ja3) null), stbVar.a, true, false);
                return objM0 == jc3Var ? jc3Var : objM0;
            case 1:
                fx4 fx4Var = (fx4) this.A;
                n5g n5gVar = fx4Var.k;
                boolean z2 = this.x;
                int i3 = this.z;
                try {
                    if (!z2) {
                        d26.N(obj);
                        do {
                            value2 = n5gVar.getValue();
                            ix4Var2 = (ix4) value2;
                        } while (!n5gVar.i(value2, ix4.a(ix4Var2, null, null, ix4Var2.c.d(new Integer(i3)), false, null, false, false, false, null, false, null, false, null, 8187)));
                        obi obiVar = fx4Var.f;
                        int i4 = this.y;
                        int i5 = ((hx4) this.B).c;
                        this.x = true;
                        objT = i53.T(obiVar.f, new ezd(obiVar, i4, i5, i3, null, (byte) 1), this);
                        if (objT == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objT = obj;
                    }
                    zfh zfhVar = (zfh) objT;
                    do {
                        value3 = n5gVar.getValue();
                        ix4Var3 = (ix4) value3;
                    } while (!n5gVar.i(value3, ix4.a(ix4Var3, null, zfhVar != null ? ix4Var3.b.i(new Integer(i3), zfhVar) : ix4Var3.b, ix4Var3.c.l(new Integer(i3)), false, null, false, false, false, null, false, null, false, null, 8185)));
                    return woiVar;
                } catch (Exception unused) {
                    do {
                        value = n5gVar.getValue();
                        ix4Var = (ix4) value;
                    } while (!n5gVar.i(value, ix4.a(ix4Var, null, null, ix4Var.c.l(new Integer(i3)), false, null, false, false, false, null, false, null, false, null, 8187)));
                    return woiVar;
                }
            case 2:
                hqd hqdVar = (hqd) this.A;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                do7 do7Var = (do7) this.B;
                dl7 dl7Var = new dl7(hqdVar, do7Var, b2);
                w04 w04Var = ((wn7) do7Var.e.getValue()).i;
                this.A = null;
                this.x = true;
                return wj7.r(dl7Var, this.y, this.z, 100, w04Var, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                bjd bjdVar = (bjd) this.B;
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("UPDATE local_list_items SET runtime = ? WHERE tmdb_id = ? AND media_type = 'MOVIE' AND runtime IS NULL");
                    try {
                        jjdVarF0.e(1, i2);
                        jjdVarF0.e(2, i);
                        jjdVarF0.Z();
                        this.B = null;
                        this.A = jjdVarF0;
                        this.x = true;
                        objQ = e9e.q(bjdVar);
                        if (objQ == jc3Var) {
                            return jc3Var;
                        }
                        jjdVar = jjdVarF0;
                    } catch (Throwable th) {
                        th = th;
                        jjdVar = jjdVarF0;
                        jjdVar.close();
                        throw th;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar = (jjd) this.A;
                    try {
                        d26.N(obj);
                        objQ = obj;
                    } catch (Throwable th2) {
                        th = th2;
                        jjdVar.close();
                        throw th;
                    }
                }
                return lra.l(jjdVar, ((Number) objQ).intValue());
            case 4:
                fua fuaVar = (fua) this.B;
                boolean z5 = this.x;
                try {
                    if (!z5) {
                        d26.N(obj);
                        int i6 = this.y;
                        int i7 = this.z;
                        lxc lxcVar = fuaVar.f;
                        String str3 = fuaVar.n;
                        this.A = null;
                        this.x = true;
                        objT2 = i53.T(lxcVar.t, new bwc(lxcVar, str3, i6, i7, null), this);
                        if (objT2 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z5) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objT2 = obj;
                    }
                    acdVar = (ltc) objT2;
                    break;
                } catch (Throwable th3) {
                    acdVar = new acd(th3);
                }
                if (!(acdVar instanceof acd)) {
                    ltc ltcVar3 = (ltc) acdVar;
                    n5g n5gVar2 = fuaVar.q;
                    do {
                        value5 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value5, fta.a((fta) value5, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, ltcVar3, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -1, 262142)));
                }
                Throwable thA = dcd.a(acdVar);
                if (thA == null) {
                    return woiVar;
                }
                if (thA instanceof CancellationException) {
                    throw thA;
                }
                n5g n5gVar3 = fuaVar.q;
                do {
                    value4 = n5gVar3.getValue();
                    ftaVar = (fta) value4;
                    ltcVar = ftaVar.G;
                } while (!n5gVar3.i(value4, fta.a(ftaVar, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, ltcVar != null ? ltc.a(ltcVar, gk7.L(thA)) : null, null, null, null, false, false, false, null, false, null, null, null, null, false, false, false, null, null, -1, 262142)));
                return woiVar;
            case 5:
                qza qzaVar = (qza) this.B;
                boolean z6 = this.x;
                try {
                    if (!z6) {
                        d26.N(obj);
                        lxc lxcVar2 = qzaVar.m;
                        this.A = null;
                        this.x = true;
                        lxcVar2.getClass();
                        objQ2 = bv3.q(this, new uvc(i2, i, lxcVar2, null));
                        if (objQ2 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z6) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objQ2 = obj;
                    }
                    acdVar2 = (ltc) objQ2;
                    break;
                } catch (Throwable th4) {
                    acdVar2 = new acd(th4);
                }
                if (!(acdVar2 instanceof acd)) {
                    ltc ltcVar4 = (ltc) acdVar2;
                    n5g n5gVar4 = qzaVar.L;
                    do {
                        value7 = n5gVar4.getValue();
                    } while (!n5gVar4.i(value7, pxa.a((pxa) value7, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, ltcVar4, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -4097, 33554431)));
                }
                Throwable thA2 = dcd.a(acdVar2);
                if (thA2 == null) {
                    return woiVar;
                }
                if (thA2 instanceof CancellationException) {
                    throw thA2;
                }
                n5g n5gVar5 = qzaVar.L;
                do {
                    value6 = n5gVar5.getValue();
                    pxaVar = (pxa) value6;
                    ltcVar2 = pxaVar.Q;
                } while (!n5gVar5.i(value6, pxa.a(pxaVar, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, false, ltcVar2 != null ? ltc.a(ltcVar2, gk7.L(thA2)) : null, null, null, false, null, 0, false, null, 0, 0, null, null, null, null, null, null, null, null, false, false, null, false, null, null, null, 0, null, false, null, false, null, false, null, false, null, false, false, null, null, false, false, null, null, false, -1, -4097, 33554431)));
                return woiVar;
            default:
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                n5g n5gVar6 = ((yec) this.A).R;
                du4 du4Var = new du4(i2, i, null, (String) this.B);
                this.x = true;
                Object objW = bf3.w(n5gVar6, du4Var, this);
                return objW == jc3Var ? jc3Var : objW;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k44(int i, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.y = i;
        this.z = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k44(fx4 fx4Var, int i, hx4 hx4Var, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.A = fx4Var;
        this.y = i;
        this.B = hx4Var;
        this.z = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k44(yec yecVar, int i, int i2, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 6;
        this.A = yecVar;
        this.y = i;
        this.z = i2;
        this.B = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k44(Object obj, int i, int i2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = obj;
        this.y = i;
        this.z = i2;
    }
}
