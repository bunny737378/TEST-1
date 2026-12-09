package defpackage;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class qz9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ l0a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qz9(l0a l0aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = l0aVar;
    }

    private final Object A(Object obj) {
        Object objV;
        Object value;
        boolean z = this.x;
        ja3 ja3Var = null;
        l0a l0aVar = this.y;
        if (!z) {
            d26.N(obj);
            xrb xrbVar = l0aVar.p.b;
            this.x = true;
            objV = bf3.v(xrbVar, this);
            jc3 jc3Var = jc3.q;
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
            n5g n5gVar = l0aVar.K;
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, true, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1, 4194299)));
        } else {
            i53.A(e9e.r(l0aVar), null, null, new qz9(l0aVar, ja3Var, (byte) 23), 3);
        }
        return woi.a;
    }

    private final Object B(Object obj) {
        Object objV;
        Object value;
        boolean z = this.x;
        ja3 ja3Var = null;
        l0a l0aVar = this.y;
        if (!z) {
            d26.N(obj);
            xrb xrbVar = l0aVar.p.b;
            this.x = true;
            objV = bf3.v(xrbVar, this);
            jc3 jc3Var = jc3.q;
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
            n5g n5gVar = l0aVar.K;
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, true, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1, 4194271)));
        } else {
            i53.A(e9e.r(l0aVar), null, null, new qz9(l0aVar, ja3Var, (byte) 24), 3);
        }
        return woi.a;
    }

    private final Object C(Object obj) {
        Object objV;
        Object value;
        boolean z = this.x;
        l0a l0aVar = this.y;
        if (!z) {
            d26.N(obj);
            xrb xrbVar = l0aVar.p.b;
            this.x = true;
            objV = bf3.v(xrbVar, this);
            jc3 jc3Var = jc3.q;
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
            n5g n5gVar = l0aVar.K;
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, true, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -16385, 4194303)));
        } else {
            l0aVar.H(false);
        }
        return woi.a;
    }

    private final Object E(Object obj) {
        Object objV;
        Object value;
        boolean z = this.x;
        l0a l0aVar = this.y;
        if (!z) {
            d26.N(obj);
            xrb xrbVar = l0aVar.p.b;
            this.x = true;
            objV = bf3.v(xrbVar, this);
            jc3 jc3Var = jc3.q;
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
            n5g n5gVar = l0aVar.K;
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, true, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -257, 4194303)));
        } else {
            l0aVar.I();
        }
        return woi.a;
    }

    private final Object F(Object obj) {
        Object objV;
        Object value;
        boolean z = this.x;
        l0a l0aVar = this.y;
        if (!z) {
            d26.N(obj);
            xrb xrbVar = l0aVar.p.b;
            this.x = true;
            objV = bf3.v(xrbVar, this);
            jc3 jc3Var = jc3.q;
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
            n5g n5gVar = l0aVar.K;
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, true, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -524289, 4194303)));
        } else {
            l0aVar.U();
        }
        return woi.a;
    }

    private final Object z(Object obj) {
        Object value;
        boolean z = this.x;
        ja3 ja3Var = null;
        l0a l0aVar = this.y;
        if (!z) {
            d26.N(obj);
            i0a i0aVar = new i0a(l0aVar, ja3Var, (byte) 2);
            this.x = true;
            Object objW = bv3.W(4000L, i0aVar, this);
            jc3 jc3Var = jc3.q;
            if (objW == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        n5g n5gVar = l0aVar.K;
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -2049, -1, 4194303)));
        return woi.a;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        l0a l0aVar = this.y;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                qz9 qz9Var = new qz9(l0aVar, (ja3) obj2, (byte) 0);
                qz9Var.x = zBooleanValue;
                qz9Var.x(woiVar);
                return woiVar;
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                qz9 qz9Var2 = new qz9(l0aVar, (ja3) obj2, (byte) 1);
                qz9Var2.x = zBooleanValue2;
                qz9Var2.x(woiVar);
                return woiVar;
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                qz9 qz9Var3 = new qz9(l0aVar, (ja3) obj2, (byte) 2);
                qz9Var3.x = zBooleanValue3;
                qz9Var3.x(woiVar);
                return woiVar;
            case 3:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                qz9 qz9Var4 = new qz9(l0aVar, (ja3) obj2, (byte) 11);
                qz9Var4.x = zBooleanValue4;
                qz9Var4.x(woiVar);
                return woiVar;
            case 12:
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                qz9 qz9Var5 = new qz9(l0aVar, (ja3) obj2, (byte) 12);
                qz9Var5.x = zBooleanValue5;
                qz9Var5.x(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean zBooleanValue6 = ((Boolean) obj).booleanValue();
                qz9 qz9Var6 = new qz9(l0aVar, (ja3) obj2, (byte) 13);
                qz9Var6.x = zBooleanValue6;
                qz9Var6.x(woiVar);
                return woiVar;
            case 14:
                boolean zBooleanValue7 = ((Boolean) obj).booleanValue();
                qz9 qz9Var7 = new qz9(l0aVar, (ja3) obj2, (byte) 14);
                qz9Var7.x = zBooleanValue7;
                qz9Var7.x(woiVar);
                return woiVar;
            case 15:
                boolean zBooleanValue8 = ((Boolean) obj).booleanValue();
                qz9 qz9Var8 = new qz9(l0aVar, (ja3) obj2, (byte) 15);
                qz9Var8.x = zBooleanValue8;
                qz9Var8.x(woiVar);
                return woiVar;
            case 16:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 20:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 23:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 24:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((qz9) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        l0a l0aVar = this.y;
        switch (b) {
            case 0:
                qz9 qz9Var = new qz9(l0aVar, ja3Var, (byte) 0);
                qz9Var.x = ((Boolean) obj).booleanValue();
                return qz9Var;
            case 1:
                qz9 qz9Var2 = new qz9(l0aVar, ja3Var, (byte) 1);
                qz9Var2.x = ((Boolean) obj).booleanValue();
                return qz9Var2;
            case 2:
                qz9 qz9Var3 = new qz9(l0aVar, ja3Var, (byte) 2);
                qz9Var3.x = ((Boolean) obj).booleanValue();
                return qz9Var3;
            case 3:
                return new qz9(l0aVar, ja3Var, (byte) 3);
            case 4:
                return new qz9(l0aVar, ja3Var, (byte) 4);
            case 5:
                return new qz9(l0aVar, ja3Var, (byte) 5);
            case 6:
                return new qz9(l0aVar, ja3Var, (byte) 6);
            case 7:
                return new qz9(l0aVar, ja3Var, (byte) 7);
            case 8:
                return new qz9(l0aVar, ja3Var, (byte) 8);
            case 9:
                return new qz9(l0aVar, ja3Var, (byte) 9);
            case 10:
                return new qz9(l0aVar, ja3Var, (byte) 10);
            case 11:
                qz9 qz9Var4 = new qz9(l0aVar, ja3Var, (byte) 11);
                qz9Var4.x = ((Boolean) obj).booleanValue();
                return qz9Var4;
            case 12:
                qz9 qz9Var5 = new qz9(l0aVar, ja3Var, (byte) 12);
                qz9Var5.x = ((Boolean) obj).booleanValue();
                return qz9Var5;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                qz9 qz9Var6 = new qz9(l0aVar, ja3Var, (byte) 13);
                qz9Var6.x = ((Boolean) obj).booleanValue();
                return qz9Var6;
            case 14:
                qz9 qz9Var7 = new qz9(l0aVar, ja3Var, (byte) 14);
                qz9Var7.x = ((Boolean) obj).booleanValue();
                return qz9Var7;
            case 15:
                qz9 qz9Var8 = new qz9(l0aVar, ja3Var, (byte) 15);
                qz9Var8.x = ((Boolean) obj).booleanValue();
                return qz9Var8;
            case 16:
                return new qz9(l0aVar, ja3Var, (byte) 16);
            case 17:
                return new qz9(l0aVar, ja3Var, (byte) 17);
            case 18:
                return new qz9(l0aVar, ja3Var, (byte) 18);
            case 19:
                return new qz9(l0aVar, ja3Var, (byte) 19);
            case 20:
                return new qz9(l0aVar, ja3Var, (byte) 20);
            case 21:
                return new qz9(l0aVar, ja3Var, (byte) 21);
            case 22:
                return new qz9(l0aVar, ja3Var, (byte) 22);
            case 23:
                return new qz9(l0aVar, ja3Var, (byte) 23);
            case 24:
                return new qz9(l0aVar, ja3Var, (byte) 24);
            default:
                return new qz9(l0aVar, ja3Var, (byte) 25);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objK;
        Object value;
        nz9 nz9VarA;
        Object objG;
        Object value2;
        Object value3;
        Object objG2;
        Object value4;
        byte b = this.w;
        byte b2 = 22;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        l0a l0aVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                d26.N(obj);
                n5g n5gVar = l0aVar.K;
                while (true) {
                    Object value5 = n5gVar.getValue();
                    boolean z2 = z;
                    if (n5gVar.i(value5, nz9.a((nz9) value5, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, z2, false, false, null, -1, -1, 3932159))) {
                        return woiVar;
                    }
                    z = z2;
                }
                break;
            case 1:
                boolean z3 = this.x;
                d26.N(obj);
                n5g n5gVar2 = l0aVar.K;
                while (true) {
                    Object value6 = n5gVar2.getValue();
                    boolean z4 = z3;
                    if (n5gVar2.i(value6, nz9.a((nz9) value6, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, z4, false, null, -1, -1, 3670015))) {
                        return woiVar;
                    }
                    z3 = z4;
                }
                break;
            case 2:
                boolean z5 = this.x;
                d26.N(obj);
                n5g n5gVar3 = l0aVar.K;
                while (true) {
                    Object value7 = n5gVar3.getValue();
                    boolean z6 = z5;
                    if (n5gVar3.i(value7, nz9.a((nz9) value7, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, z6, null, -1, -1, 3145727))) {
                        return woiVar;
                    }
                    z5 = z6;
                }
                break;
            case 3:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    this.x = true;
                    if (l0aVar.x(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 4:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    this.x = true;
                    Object objQ = bv3.q(this, new l6(l0aVar, ja3Var, b2));
                    if (objQ != jc3Var) {
                        objQ = woiVar;
                    }
                    if (objQ == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 5:
                String str = l0aVar.z;
                boolean z9 = this.x;
                try {
                    if (!z9) {
                        d26.N(obj);
                        cd9 cd9Var = l0aVar.m;
                        List listN = bn1.N(str);
                        this.x = true;
                        objK = cd9Var.k(listN, this);
                        if (objK == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z9) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objK = obj;
                    }
                    rb9 rb9Var = (rb9) ((Map) objK).get(str);
                    if (rb9Var != null) {
                        Boolean bool = l0aVar.A;
                        qh9 qh9VarE0 = uh7.e0(rb9Var, bool != null ? bool.booleanValue() : false, false);
                        if (qh9VarE0 != null) {
                            nv9 nv9VarD0 = yg7.d0(qh9VarE0);
                            n5g n5gVar4 = l0aVar.K;
                            do {
                                value = n5gVar4.getValue();
                                nz9VarA = (nz9) value;
                                if (nz9VarA.d == null) {
                                    nz9VarA = nz9.a(nz9VarA, false, false, null, nv9VarD0, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -11, -1, 4194303);
                                }
                            } while (!n5gVar4.i(value, nz9VarA));
                        }
                    }
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                }
                return woiVar;
            case 6:
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    w73 w73VarE = l0aVar.e();
                    String str2 = l0aVar.z;
                    wh9 wh9Var = wh9.t;
                    this.x = true;
                    objG = w73VarE.g(str2, wh9Var, this);
                    if (objG == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objG = obj;
                }
                id9 id9Var = (id9) objG;
                n5g n5gVar5 = l0aVar.K;
                do {
                    value2 = n5gVar5.getValue();
                } while (!n5gVar5.i(value2, nz9.a((nz9) value2, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, id9Var, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1, 4192767)));
                return woiVar;
            case 7:
                boolean z11 = this.x;
                if (!z11) {
                    d26.N(obj);
                    this.x = true;
                    if (l0aVar.x(this) == jc3Var) {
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
            case 8:
                boolean z12 = this.x;
                if (!z12) {
                    d26.N(obj);
                    this.x = true;
                    Object objQ2 = bv3.q(this, new l6(l0aVar, ja3Var, b2));
                    if (objQ2 != jc3Var) {
                        objQ2 = woiVar;
                    }
                    if (objQ2 == jc3Var) {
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
            case 9:
                boolean z13 = this.x;
                if (!z13) {
                    d26.N(obj);
                    sv2 sv2Var = l0aVar.I;
                    this.x = true;
                    if (sv2Var.C(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z13) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 10:
                n5g n5gVar6 = l0aVar.K;
                boolean z14 = this.x;
                if (!z14) {
                    d26.N(obj);
                    do {
                        value3 = n5gVar6.getValue();
                    } while (!n5gVar6.i(value3, nz9.a((nz9) value3, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, true, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1048577, -1, 4194303)));
                    b2i b2iVar = l0aVar.e;
                    String str3 = l0aVar.z;
                    this.x = true;
                    objG2 = b2iVar.g(str3, this);
                    if (objG2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z14) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objG2 = obj;
                }
                mf9 mf9Var = (mf9) objG2;
                do {
                    value4 = n5gVar6.getValue();
                } while (!n5gVar6.i(value4, nz9.a((nz9) value4, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, mf9Var, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1572865, -1, 4194303)));
                return woiVar;
            case 11:
                boolean z15 = this.x;
                d26.N(obj);
                n5g n5gVar7 = l0aVar.K;
                while (true) {
                    Object value8 = n5gVar7.getValue();
                    boolean z16 = z15;
                    if (n5gVar7.i(value8, nz9.a((nz9) value8, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, z16, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1, 4194301))) {
                        return woiVar;
                    }
                    z15 = z16;
                }
                break;
            case 12:
                boolean z17 = this.x;
                d26.N(obj);
                n5g n5gVar8 = l0aVar.K;
                while (true) {
                    Object value9 = n5gVar8.getValue();
                    boolean z18 = z17;
                    if (n5gVar8.i(value9, nz9.a((nz9) value9, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, z18, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -1, 4194287))) {
                        return woiVar;
                    }
                    z17 = z18;
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z19 = this.x;
                d26.N(obj);
                n5g n5gVar9 = l0aVar.K;
                while (true) {
                    Object value10 = n5gVar9.getValue();
                    boolean z20 = z19;
                    if (n5gVar9.i(value10, nz9.a((nz9) value10, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, z20, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -262145, 4194303))) {
                        return woiVar;
                    }
                    z19 = z20;
                }
                break;
            case 14:
                boolean z21 = this.x;
                d26.N(obj);
                n5g n5gVar10 = l0aVar.K;
                while (true) {
                    Object value11 = n5gVar10.getValue();
                    boolean z22 = z21;
                    if (n5gVar10.i(value11, nz9.a((nz9) value11, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, z22, false, false, false, null, -1, -1, 4063231))) {
                        return woiVar;
                    }
                    z21 = z22;
                }
                break;
            case 15:
                boolean z23 = this.x;
                d26.N(obj);
                n5g n5gVar11 = l0aVar.K;
                while (true) {
                    Object value12 = n5gVar11.getValue();
                    boolean z24 = z23;
                    if (n5gVar11.i(value12, nz9.a((nz9) value12, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, z24, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -129, 4194303))) {
                        return woiVar;
                    }
                    z23 = z24;
                }
                break;
            case 16:
                boolean z25 = this.x;
                if (!z25) {
                    d26.N(obj);
                    this.x = true;
                    if (bv3.q(this, new oz9(l0aVar, ja3Var, (byte) 9)) == jc3Var) {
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
            case 17:
                return z(obj);
            case 18:
                return A(obj);
            case 19:
                return B(obj);
            case 20:
                return C(obj);
            case 21:
                return E(obj);
            case 22:
                return F(obj);
            case 23:
                boolean z26 = this.x;
                if (!z26) {
                    d26.N(obj);
                    ll2 ll2Var = l0aVar.i;
                    String str4 = l0aVar.z;
                    this.x = true;
                    if (ll2Var.f(this, str4, true) == jc3Var) {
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
            case 24:
                boolean z27 = this.x;
                if (!z27) {
                    d26.N(obj);
                    k65 k65Var = l0aVar.h;
                    String str5 = l0aVar.z;
                    this.x = true;
                    if (k65Var.n(this, str5, true) == jc3Var) {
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
            default:
                boolean z28 = this.x;
                if (!z28) {
                    d26.N(obj);
                    vd6 vd6Var = l0aVar.l;
                    String str6 = l0aVar.z;
                    this.x = true;
                    if (vd6Var.s(this, str6, true) == jc3Var) {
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
