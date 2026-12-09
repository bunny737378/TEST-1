package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yz9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ l0a y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yz9(l0a l0aVar, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = l0aVar;
        this.z = i;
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
        }
        return ((yz9) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        int i = this.z;
        l0a l0aVar = this.y;
        switch (b) {
            case 0:
                return new yz9(l0aVar, i, ja3Var, (byte) 0);
            case 1:
                return new yz9(l0aVar, i, ja3Var, (byte) 1);
            case 2:
                return new yz9(l0aVar, i, ja3Var, (byte) 2);
            case 3:
                return new yz9(l0aVar, i, ja3Var, (byte) 3);
            default:
                return new yz9(l0aVar, i, ja3Var, (byte) 4);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        Object objT;
        Object value3;
        nz9 nz9Var;
        v2 v2VarK0;
        v2 v2Var;
        v2 v2VarK1;
        Object value4;
        Object value5;
        Object objT2;
        Object value6;
        nz9 nz9Var2;
        Object value7;
        Object value8;
        Object objT3;
        Object value9;
        byte b = this.w;
        byte b2 = 0;
        woi woiVar = woi.a;
        int i = this.z;
        l0a l0aVar = this.y;
        jc3 jc3Var = jc3.q;
        byte b3 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                n5g n5gVar = l0aVar.K;
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        do {
                            value2 = n5gVar.getValue();
                        } while (!n5gVar.i(value2, nz9.a((nz9) value2, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, true, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -16777217, -1, 4194303)));
                        b2i b2iVar = l0aVar.e;
                        this.x = true;
                        objT = i53.T(b2iVar.f, new a2i(b2iVar, i, ja3Var, b2), this);
                        if (objT == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objT = obj;
                    }
                    ijh ijhVar = (ijh) objT;
                    do {
                        value3 = n5gVar.getValue();
                        nz9Var = (nz9) value3;
                        if (ijhVar == null || (v2VarK0 = ayc.k0(l0aVar.F(ijhVar.a()))) == null) {
                            v2VarK0 = nz9Var.w;
                        }
                        v2Var = v2VarK0;
                        if (ijhVar == null || (v2VarK1 = ayc.k0(l0aVar.F(ijhVar.b()))) == null) {
                            v2VarK1 = nz9Var.x;
                        }
                    } while (!n5gVar.i(value3, nz9.a(nz9Var, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, v2Var, v2VarK1, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -29360129, -1, 4194303)));
                    return woiVar;
                } catch (Exception unused) {
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -16777217, -1, 4194303)));
                    return woiVar;
                }
            case 1:
                n5g n5gVar2 = l0aVar.K;
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        do {
                            value5 = n5gVar2.getValue();
                        } while (!n5gVar2.i(value5, nz9.a((nz9) value5, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, true, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -268435457, -1, 4194303)));
                        b2i b2iVar2 = l0aVar.e;
                        this.x = true;
                        objT2 = i53.T(b2iVar2.f, new a2i(b2iVar2, i, ja3Var, b3), this);
                        if (objT2 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objT2 = obj;
                    }
                    vjh vjhVar = (vjh) objT2;
                    do {
                        value6 = n5gVar2.getValue();
                        nz9Var2 = (nz9) value6;
                    } while (!n5gVar2.i(value6, nz9.a(nz9Var2, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, vjhVar == null ? nz9Var2.B : vjhVar, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -402653185, -1, 4194303)));
                    return woiVar;
                } catch (Exception unused2) {
                    do {
                        value4 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value4, nz9.a((nz9) value4, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -268435457, -1, 4194303)));
                    return woiVar;
                }
            case 2:
                n5g n5gVar3 = l0aVar.K;
                boolean z3 = this.x;
                try {
                    if (!z3) {
                        d26.N(obj);
                        do {
                            value8 = n5gVar3.getValue();
                        } while (!n5gVar3.i(value8, nz9.a((nz9) value8, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, true, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -67108865, -1, 4194303)));
                        b2i b2iVar3 = l0aVar.e;
                        this.x = true;
                        objT3 = i53.T(b2iVar3.f, new a2i(b2iVar3, i, ja3Var, (byte) 2), this);
                        if (objT3 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objT3 = obj;
                    }
                    List listC = sqh.C(xcg.t1(((kb0) l0aVar.r.e.q.getValue()).t, '-'), (List) objT3);
                    do {
                        value9 = n5gVar3.getValue();
                        break;
                    } while (!n5gVar3.i(value9, nz9.a((nz9) value9, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, ayc.k0(listC), false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -100663297, -1, 4194303)));
                    return woiVar;
                } catch (Exception unused3) {
                    do {
                        value7 = n5gVar3.getValue();
                    } while (!n5gVar3.i(value7, nz9.a((nz9) value7, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, false, false, false, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -67108865, -1, 4194303)));
                    return woiVar;
                }
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    Integer num = new Integer(i);
                    this.x = true;
                    return l0aVar.t(num, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    Integer num2 = new Integer(i);
                    this.x = true;
                    return l0aVar.A(num2, false, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z5) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
