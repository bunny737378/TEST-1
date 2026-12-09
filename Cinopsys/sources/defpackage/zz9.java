package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zz9 extends ojg implements ut5 {
    public final /* synthetic */ l0a A;
    public final /* synthetic */ byte w;
    public boolean x;
    public byte y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zz9(l0a l0aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = l0aVar;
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
        return ((zz9) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        l0a l0aVar = this.A;
        switch (b) {
            case 0:
                zz9 zz9Var = new zz9(l0aVar, ja3Var, (byte) 0);
                zz9Var.z = obj;
                return zz9Var;
            default:
                zz9 zz9Var2 = new zz9(l0aVar, ja3Var, (byte) 1);
                zz9Var2.z = obj;
                return zz9Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007c A[Catch: Exception -> 0x0153, TryCatch #1 {Exception -> 0x0153, blocks: (B:9:0x0023, B:13:0x0030, B:21:0x0061, B:22:0x0065, B:24:0x007c, B:25:0x0088, B:27:0x0135, B:14:0x0036, B:19:0x0049, B:17:0x003f), top: B:69:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0276 A[Catch: Exception -> 0x0376, TryCatch #0 {Exception -> 0x0376, blocks: (B:37:0x016a, B:52:0x025d, B:53:0x025f, B:55:0x0276, B:56:0x0282, B:58:0x032d, B:40:0x0178, B:47:0x023e, B:49:0x0248, B:50:0x024b, B:45:0x0234), top: B:67:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        Object objK;
        boolean zBooleanValue;
        Object objP;
        nv9 nv9Var;
        Object value3;
        nz9 nz9Var;
        nv9 nv9VarQ;
        k3b k3bVar;
        Object objK2;
        boolean zBooleanValue2;
        Object objP2;
        nv9 nv9Var2;
        n5g n5gVar;
        Object value4;
        nz9 nz9Var2;
        nv9 nv9VarQ2;
        k3b k3bVar2;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        l0a l0aVar = this.A;
        woi woiVar = woi.a;
        byte b2 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                sv2 sv2Var = l0aVar.I;
                n5g n5gVar2 = l0aVar.K;
                hc3 hc3Var = (hc3) this.z;
                byte b3 = this.y;
                try {
                    if (b3 != 0) {
                        if (b3 == 1) {
                            d26.N(obj);
                            objK = obj;
                        } else {
                            if (b3 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            boolean z = this.x;
                            d26.N(obj);
                            zBooleanValue = z;
                            objP = obj;
                        }
                        nv9Var = (nv9) objP;
                        do {
                            value3 = n5gVar2.getValue();
                            nz9Var = (nz9) value3;
                            nv9VarQ = l0aVar.q(l0a.p(nv9Var, nz9Var.d), nz9Var.d);
                            k3bVar = l0aVar.J;
                            if (k3bVar != null) {
                                nv9VarQ = c2i.u(nv9VarQ, (vjh) k3bVar.q, (String) k3bVar.t);
                            }
                        } while (!n5gVar2.i(value3, nz9.a(nz9Var, false, false, null, nv9VarQ, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -11, -1, 4194303)));
                        l0aVar.D = true;
                        sv2Var.g0(woiVar);
                        i53.A(hc3Var, null, null, new uz9(l0aVar, nv9Var, ja3Var, (byte) 6), 3);
                        byte b4 = 7;
                        i53.A(hc3Var, null, null, new uz9(l0aVar, nv9Var, ja3Var, b4), 3);
                        byte b5 = 8;
                        i53.A(hc3Var, null, null, new uz9(l0aVar, nv9Var, ja3Var, b5), 3);
                        i53.A(hc3Var, null, null, new wz9(l0aVar, zBooleanValue, ja3Var, b2), 3);
                        i53.A(hc3Var, null, null, new qz9(l0aVar, ja3Var, b4), 3);
                        i53.A(hc3Var, null, null, new uz9(l0aVar, nv9Var, ja3Var, (byte) 9), 3);
                        i53.A(hc3Var, null, null, new qz9(l0aVar, ja3Var, b5), 3);
                        return woiVar;
                    }
                    d26.N(obj);
                    do {
                        value2 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value2, nz9.a((nz9) value2, false, true, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -7, -1, 4194303)));
                    this.z = hc3Var;
                    this.y = (byte) 1;
                    objK = l0aVar.K(this);
                    if (objK == jc3Var) {
                        return jc3Var;
                    }
                    zBooleanValue = ((Boolean) objK).booleanValue();
                    l0aVar.B = zBooleanValue;
                    if (zBooleanValue) {
                        l0aVar.D();
                    }
                    w73 w73VarE = l0aVar.e();
                    String str = l0aVar.z;
                    this.z = hc3Var;
                    this.x = zBooleanValue;
                    this.y = (byte) 2;
                    objP = w73VarE.p(this, str, zBooleanValue);
                    if (objP == jc3Var) {
                        return jc3Var;
                    }
                    nv9Var = (nv9) objP;
                    do {
                        value3 = n5gVar2.getValue();
                        nz9Var = (nz9) value3;
                        nv9VarQ = l0aVar.q(l0a.p(nv9Var, nz9Var.d), nz9Var.d);
                        k3bVar = l0aVar.J;
                        if (k3bVar != null) {
                            nv9VarQ = c2i.u(nv9VarQ, (vjh) k3bVar.q, (String) k3bVar.t);
                        }
                    } while (!n5gVar2.i(value3, nz9.a(nz9Var, false, false, null, nv9VarQ, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -11, -1, 4194303)));
                    l0aVar.D = true;
                    sv2Var.g0(woiVar);
                    i53.A(hc3Var, null, null, new uz9(l0aVar, nv9Var, ja3Var, (byte) 6), 3);
                    byte b6 = 7;
                    i53.A(hc3Var, null, null, new uz9(l0aVar, nv9Var, ja3Var, b6), 3);
                    byte b7 = 8;
                    i53.A(hc3Var, null, null, new uz9(l0aVar, nv9Var, ja3Var, b7), 3);
                    i53.A(hc3Var, null, null, new wz9(l0aVar, zBooleanValue, ja3Var, b2), 3);
                    i53.A(hc3Var, null, null, new qz9(l0aVar, ja3Var, b6), 3);
                    i53.A(hc3Var, null, null, new uz9(l0aVar, nv9Var, ja3Var, (byte) 9), 3);
                    i53.A(hc3Var, null, null, new qz9(l0aVar, ja3Var, b7), 3);
                    break;
                } catch (Exception e) {
                    do {
                        value = n5gVar2.getValue();
                    } while (!n5gVar2.i(value, nz9.a((nz9) value, false, false, gk7.L(e), null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -7, -1, 4194303)));
                    sv2Var.g0(woiVar);
                }
                return woiVar;
            default:
                sv2 sv2Var2 = l0aVar.I;
                hc3 hc3Var2 = (hc3) this.z;
                byte b8 = this.y;
                try {
                    if (b8 != 0) {
                        if (b8 == 1) {
                            d26.N(obj);
                            objK2 = obj;
                        } else if (b8 == 2) {
                            zBooleanValue2 = this.x;
                            d26.N(obj);
                            objP2 = obj;
                            nv9Var2 = (nv9) objP2;
                            n5gVar = l0aVar.K;
                            do {
                                value4 = n5gVar.getValue();
                                nz9Var2 = (nz9) value4;
                                nv9VarQ2 = l0aVar.q(l0a.p(nv9Var2, nz9Var2.d), nz9Var2.d);
                                k3bVar2 = l0aVar.J;
                                if (k3bVar2 != null) {
                                    nv9VarQ2 = c2i.u(nv9VarQ2, (vjh) k3bVar2.q, (String) k3bVar2.t);
                                }
                            } while (!n5gVar.i(value4, nz9.a(nz9Var2, false, false, null, nv9VarQ2, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -9, -1, 4194303)));
                            l0aVar.D = true;
                            sv2Var2.g0(woiVar);
                            i53.A(hc3Var2, null, null, new qz9(l0aVar, ja3Var, (byte) 16), 3);
                            this.z = null;
                            this.x = zBooleanValue2;
                            this.y = (byte) 3;
                            if (l0aVar.G(nv9Var2, this) == jc3Var) {
                                return jc3Var;
                            }
                        } else {
                            if (b8 != 3) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            d26.N(obj);
                        }
                        return woiVar;
                    }
                    d26.N(obj);
                    this.z = hc3Var2;
                    this.y = (byte) 1;
                    objK2 = l0aVar.K(this);
                    if (objK2 == jc3Var) {
                        return jc3Var;
                    }
                    zBooleanValue2 = ((Boolean) objK2).booleanValue();
                    w73 w73VarE2 = l0aVar.e();
                    String str2 = l0aVar.z;
                    this.z = hc3Var2;
                    this.x = zBooleanValue2;
                    this.y = (byte) 2;
                    objP2 = w73VarE2.p(this, str2, zBooleanValue2);
                    if (objP2 == jc3Var) {
                        return jc3Var;
                    }
                    nv9Var2 = (nv9) objP2;
                    n5gVar = l0aVar.K;
                    do {
                        value4 = n5gVar.getValue();
                        nz9Var2 = (nz9) value4;
                        nv9VarQ2 = l0aVar.q(l0a.p(nv9Var2, nz9Var2.d), nz9Var2.d);
                        k3bVar2 = l0aVar.J;
                        if (k3bVar2 != null) {
                            nv9VarQ2 = c2i.u(nv9VarQ2, (vjh) k3bVar2.q, (String) k3bVar2.t);
                        }
                    } while (!n5gVar.i(value4, nz9.a(nz9Var2, false, false, null, nv9VarQ2, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -9, -1, 4194303)));
                    l0aVar.D = true;
                    sv2Var2.g0(woiVar);
                    i53.A(hc3Var2, null, null, new qz9(l0aVar, ja3Var, (byte) 16), 3);
                    this.z = null;
                    this.x = zBooleanValue2;
                    this.y = (byte) 3;
                    if (l0aVar.G(nv9Var2, this) == jc3Var) {
                        return jc3Var;
                    }
                } catch (Exception unused) {
                    sv2Var2.g0(woiVar);
                }
                return woiVar;
        }
    }
}
