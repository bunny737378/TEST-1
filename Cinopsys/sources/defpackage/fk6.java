package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class fk6 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ rk6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk6(rk6 rk6Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = rk6Var;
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
        return ((fk6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rk6 rk6Var = this.z;
        switch (b) {
            case 0:
                fk6 fk6Var = new fk6(rk6Var, ja3Var, (byte) 0);
                fk6Var.y = obj;
                return fk6Var;
            case 1:
                fk6 fk6Var2 = new fk6(rk6Var, ja3Var, (byte) 1);
                fk6Var2.y = obj;
                return fk6Var2;
            case 2:
                fk6 fk6Var3 = new fk6(rk6Var, ja3Var, (byte) 2);
                fk6Var3.y = obj;
                return fk6Var3;
            case 3:
                fk6 fk6Var4 = new fk6(rk6Var, ja3Var, (byte) 3);
                fk6Var4.y = obj;
                return fk6Var4;
            default:
                fk6 fk6Var5 = new fk6(rk6Var, ja3Var, (byte) 4);
                fk6Var5.y = obj;
                return fk6Var5;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object acdVar;
        Object value;
        Object value2;
        Object value3;
        Object objF;
        Object acdVar2;
        Object value4;
        Object value5;
        Object value6;
        Object objN;
        Object acdVar3;
        Object value7;
        Object value8;
        Object value9;
        Object objF2;
        Object acdVar4;
        Object value10;
        Object value11;
        Object value12;
        Object objN2;
        Object acdVar5;
        Object value13;
        Object value14;
        Object value15;
        Object objF3;
        byte b = this.w;
        x73 x73Var = x73.u;
        x73 x73Var2 = x73.t;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        rk6 rk6Var = this.z;
        switch (b) {
            case 0:
                n5g n5gVar = rk6Var.u;
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        do {
                            value3 = n5gVar.getValue();
                        } while (!n5gVar.i(value3, uj6.a((uj6) value3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, true, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -4097, 63)));
                        w73 w73VarE = rk6Var.e();
                        this.y = null;
                        this.x = true;
                        objF = w73VarE.f(x73Var, this);
                        if (objF == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objF = obj;
                    }
                    acdVar = (List) objF;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (!(acdVar instanceof acd)) {
                    List list = (List) acdVar;
                    do {
                        value2 = n5gVar.getValue();
                    } while (!n5gVar.i(value2, uj6.a((uj6) value2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, ayc.k0(list), null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -4113, 63)));
                }
                if (dcd.a(acdVar) == null) {
                    return woiVar;
                }
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, uj6.a((uj6) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -4097, 63)));
                return woiVar;
            case 1:
                n5g n5gVar2 = rk6Var.u;
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        do {
                            value6 = n5gVar2.getValue();
                        } while (!n5gVar2.i(value6, uj6.a((uj6) value6, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, true, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -513, 63)));
                        w73 w73VarE2 = rk6Var.e();
                        this.y = null;
                        this.x = true;
                        objN = w73VarE2.n(x73Var, this);
                        if (objN == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objN = obj;
                    }
                    acdVar2 = (List) objN;
                    break;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                if (!(acdVar2 instanceof acd)) {
                    List list2 = (List) acdVar2;
                    do {
                        value5 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value5, uj6.a((uj6) value5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, ayc.k0(list2), null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -577, 63)));
                }
                if (dcd.a(acdVar2) == null) {
                    return woiVar;
                }
                do {
                    value4 = n5gVar2.getValue();
                } while (!n5gVar2.i(value4, uj6.a((uj6) value4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -513, 63)));
                return woiVar;
            case 2:
                n5g n5gVar3 = rk6Var.u;
                boolean z3 = this.x;
                try {
                    if (!z3) {
                        d26.N(obj);
                        do {
                            value9 = n5gVar3.getValue();
                        } while (!n5gVar3.i(value9, uj6.a((uj6) value9, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, true, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -1025, 63)));
                        w73 w73VarE3 = rk6Var.e();
                        x73 x73Var3 = x73.q;
                        this.y = null;
                        this.x = true;
                        objF2 = w73VarE3.f(x73Var3, this);
                        if (objF2 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objF2 = obj;
                    }
                    acdVar3 = (List) objF2;
                    break;
                } catch (Throwable th3) {
                    acdVar3 = new acd(th3);
                }
                if (!(acdVar3 instanceof acd)) {
                    List list3 = (List) acdVar3;
                    do {
                        value8 = n5gVar3.getValue();
                    } while (!n5gVar3.i(value8, uj6.a((uj6) value8, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, ayc.k0(list3), null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -1026, 63)));
                }
                if (dcd.a(acdVar3) == null) {
                    return woiVar;
                }
                do {
                    value7 = n5gVar3.getValue();
                } while (!n5gVar3.i(value7, uj6.a((uj6) value7, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -1025, 63)));
                return woiVar;
            case 3:
                n5g n5gVar4 = rk6Var.u;
                boolean z4 = this.x;
                try {
                    if (!z4) {
                        d26.N(obj);
                        do {
                            value12 = n5gVar4.getValue();
                        } while (!n5gVar4.i(value12, uj6.a((uj6) value12, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, true, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -257, 63)));
                        w73 w73VarE4 = rk6Var.e();
                        this.y = null;
                        this.x = true;
                        objN2 = w73VarE4.n(x73Var2, this);
                        if (objN2 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z4) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objN2 = obj;
                    }
                    acdVar4 = (List) objN2;
                    break;
                } catch (Throwable th4) {
                    acdVar4 = new acd(th4);
                }
                if (!(acdVar4 instanceof acd)) {
                    List list4 = (List) acdVar4;
                    do {
                        value11 = n5gVar4.getValue();
                    } while (!n5gVar4.i(value11, uj6.a((uj6) value11, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, ayc.k0(list4), null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -289, 63)));
                    mx6 mx6Var = ((uj6) n5gVar4.getValue()).p;
                    List listB = pa4.b(mx6Var, list4);
                    if (!listB.equals(mx6Var)) {
                        rk6Var.j(listB);
                    }
                }
                if (dcd.a(acdVar4) == null) {
                    return woiVar;
                }
                do {
                    value10 = n5gVar4.getValue();
                } while (!n5gVar4.i(value10, uj6.a((uj6) value10, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -257, 63)));
                return woiVar;
            default:
                n5g n5gVar5 = rk6Var.u;
                boolean z5 = this.x;
                try {
                    if (!z5) {
                        d26.N(obj);
                        do {
                            value15 = n5gVar5.getValue();
                        } while (!n5gVar5.i(value15, uj6.a((uj6) value15, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, true, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -2049, 63)));
                        w73 w73VarE5 = rk6Var.e();
                        this.y = null;
                        this.x = true;
                        objF3 = w73VarE5.f(x73Var2, this);
                        if (objF3 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z5) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objF3 = obj;
                    }
                    acdVar5 = (List) objF3;
                    break;
                } catch (Throwable th5) {
                    acdVar5 = new acd(th5);
                }
                if (!(acdVar5 instanceof acd)) {
                    List list5 = (List) acdVar5;
                    do {
                        value14 = n5gVar5.getValue();
                    } while (!n5gVar5.i(value14, uj6.a((uj6) value14, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, ayc.k0(list5), null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -2051, 63)));
                }
                if (dcd.a(acdVar5) == null) {
                    return woiVar;
                }
                do {
                    value13 = n5gVar5.getValue();
                } while (!n5gVar5.i(value13, uj6.a((uj6) value13, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -1, -2049, 63)));
                return woiVar;
        }
    }
}
