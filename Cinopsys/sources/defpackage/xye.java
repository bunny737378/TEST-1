package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xye extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ bze y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xye(bze bzeVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = bzeVar;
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
            case 3:
                break;
            case 4:
                break;
        }
        return ((xye) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        bze bzeVar = this.y;
        switch (b) {
            case 0:
                return new xye(bzeVar, ja3Var, (byte) 0);
            case 1:
                return new xye(bzeVar, ja3Var, (byte) 1);
            case 2:
                return new xye(bzeVar, ja3Var, (byte) 2);
            case 3:
                return new xye(bzeVar, ja3Var, (byte) 3);
            case 4:
                return new xye(bzeVar, ja3Var, (byte) 4);
            default:
                return new xye(bzeVar, ja3Var, (byte) 5);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objV;
        Object value;
        Object objV2;
        Object value2;
        Object objV3;
        Object value3;
        Object objV4;
        Object value4;
        Object objV5;
        Object value5;
        byte b = this.w;
        bze bzeVar = this.y;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    xrb xrbVar = bzeVar.w.b;
                    this.x = true;
                    objV = bf3.v(xrbVar, this);
                    if (objV == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objV = obj;
                }
                if (((Boolean) objV).booleanValue()) {
                    n5g n5gVar = bzeVar.W;
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, true, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1, 67108735)));
                } else {
                    i53.A(e9e.r(bzeVar), null, null, new wxe(bzeVar, ja3Var, (byte) 3), 3);
                }
                return woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    xrb xrbVar2 = bzeVar.w.b;
                    this.x = true;
                    objV2 = bf3.v(xrbVar2, this);
                    if (objV2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objV2 = obj;
                }
                if (((Boolean) objV2).booleanValue()) {
                    n5g n5gVar2 = bzeVar.W;
                    do {
                        value2 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, true, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -1025, 67108863)));
                } else {
                    bzeVar.d0(false);
                }
                return woiVar;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    xrb xrbVar3 = bzeVar.w.b;
                    this.x = true;
                    objV3 = bf3.v(xrbVar3, this);
                    if (objV3 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objV3 = obj;
                }
                if (((Boolean) objV3).booleanValue()) {
                    n5g n5gVar3 = bzeVar.W;
                    do {
                        value3 = n5gVar3.getValue();
                    } while (!n5gVar3.i(value3, nxe.a((nxe) value3, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, true, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, Integer.MAX_VALUE, -1, 67108863)));
                } else {
                    bzeVar.e0();
                }
                return woiVar;
            case 3:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        objV4 = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                xrb xrbVar4 = bzeVar.w.c;
                this.x = true;
                objV4 = bf3.v(xrbVar4, this);
                if (objV4 == jc3Var) {
                    return jc3Var;
                }
                int iOrdinal = ((ws3) objV4).ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    gu3 gu3Var = gu3.a;
                    String strB = gu3.B();
                    bzeVar.j0(strB);
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    n5g n5gVar4 = bzeVar.W;
                    do {
                        value4 = n5gVar4.getValue();
                    } while (!n5gVar4.i(value4, nxe.a((nxe) value4, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, true, false, null, false, false, true, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -29185, 67108863)));
                }
                return woiVar;
            case 4:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    xrb xrbVar5 = bzeVar.w.b;
                    this.x = true;
                    objV5 = bf3.v(xrbVar5, this);
                    if (objV5 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objV5 = obj;
                }
                if (((Boolean) objV5).booleanValue()) {
                    n5g n5gVar5 = bzeVar.W;
                    do {
                        value5 = n5gVar5.getValue();
                    } while (!n5gVar5.i(value5, nxe.a((nxe) value5, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, true, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -67108865, 67108863)));
                } else {
                    bzeVar.D0();
                }
                return woiVar;
            default:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    vd6 vd6Var = bzeVar.m;
                    String str = bzeVar.F;
                    this.x = true;
                    Object objT = i53.T(vd6Var.k, new kg0(vd6Var, str, true, (ja3) null), this);
                    if (objT != jc3Var) {
                        objT = woiVar;
                    }
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
