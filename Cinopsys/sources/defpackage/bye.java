package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bye extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ bze y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bye(bze bzeVar, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = bzeVar;
        this.z = i;
    }

    private final Object A(Object obj) {
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            Integer num = new Integer(this.z);
            this.x = true;
            Object objD = this.y.D(num, this);
            jc3 jc3Var = jc3.q;
            if (objD == jc3Var) {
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
            Integer num = new Integer(this.z);
            this.x = true;
            Object objN = this.y.N(num, false, this);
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
        Object objV;
        int i;
        Object next;
        ea8 ea8Var;
        bze bzeVar = this.y;
        n5g n5gVar = bzeVar.W;
        boolean z = this.x;
        if (!z) {
            d26.N(obj);
            xrb xrbVar = bzeVar.w.c;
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
        ws3 ws3Var = (ws3) objV;
        Iterator<E> it = ((nxe) n5gVar.getValue()).M.iterator();
        do {
            boolean zHasNext = it.hasNext();
            i = this.z;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
        } while (((d0e) next).a != i);
        d0e d0eVar = (d0e) next;
        ws3Var.getClass();
        boolean z2 = ws3Var == ws3.u;
        String string = (d0eVar == null || (ea8Var = d0eVar.f) == null) ? null : ea8Var.toString();
        int iOrdinal = ws3Var.ordinal();
        if (iOrdinal == 0) {
            gu3 gu3Var = gu3.a;
            bzeVar.T(i, gu3.B(), z2);
        } else if (iOrdinal == 1) {
            if (string == null) {
                gu3 gu3Var2 = gu3.a;
                string = gu3.B();
            }
            bzeVar.T(i, string, z2);
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return null;
            }
            while (true) {
                Object value = n5gVar.getValue();
                d0e d0eVar2 = d0eVar;
                if (n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, d0eVar2, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -4194305, 67108863))) {
                    break;
                }
                d0eVar = d0eVar2;
            }
        }
        return woi.a;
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
            case 5:
                break;
        }
        return ((bye) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        int i = this.z;
        bze bzeVar = this.y;
        switch (b) {
            case 0:
                return new bye(bzeVar, i, ja3Var, (byte) 0);
            case 1:
                return new bye(bzeVar, i, ja3Var, (byte) 1);
            case 2:
                return new bye(bzeVar, i, ja3Var, (byte) 2);
            case 3:
                return new bye(bzeVar, i, ja3Var, (byte) 3);
            case 4:
                return new bye(bzeVar, i, ja3Var, (byte) 4);
            case 5:
                return new bye(bzeVar, i, ja3Var, (byte) 5);
            default:
                return new bye(bzeVar, i, ja3Var, (byte) 6);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        Object objT;
        Object value3;
        nxe nxeVar;
        v2 v2VarK0;
        v2 v2Var;
        v2 v2VarK1;
        Object value4;
        Object value5;
        Object objT2;
        Object value6;
        nxe nxeVar2;
        Object value7;
        Object value8;
        Object objT3;
        Object value9;
        Object value10;
        byte b = this.w;
        Object obj2 = woi.a;
        int i = this.z;
        jc3 jc3Var = jc3.q;
        bze bzeVar = this.y;
        byte b2 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                n5g n5gVar = bzeVar.W;
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        do {
                            value2 = n5gVar.getValue();
                        } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, true, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -67108865, -1, -1, 67108863)));
                        obi obiVar = bzeVar.f;
                        this.x = true;
                        objT = i53.T(obiVar.f, new jbi(obiVar, i, ja3Var, (byte) 0), this);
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
                        nxeVar = (nxe) value3;
                        if (ijhVar == null || (v2VarK0 = ayc.k0(bzeVar.Y(ijhVar.a()))) == null) {
                            v2VarK0 = nxeVar.y;
                        }
                        v2Var = v2VarK0;
                        if (ijhVar == null || (v2VarK1 = ayc.k0(bzeVar.Y(ijhVar.b()))) == null) {
                            v2VarK1 = nxeVar.z;
                        }
                    } while (!n5gVar.i(value3, nxe.a(nxeVar, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, v2Var, v2VarK1, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -117440513, -1, -1, 67108863)));
                    return obj2;
                } catch (Exception unused) {
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -67108865, -1, -1, 67108863)));
                    return obj2;
                }
            case 1:
                n5g n5gVar2 = bzeVar.W;
                boolean z2 = this.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        do {
                            value5 = n5gVar2.getValue();
                        } while (!n5gVar2.i(value5, nxe.a((nxe) value5, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, true, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1073741825, -1, -1, 67108863)));
                        obi obiVar2 = bzeVar.f;
                        this.x = true;
                        objT2 = i53.T(obiVar2.f, new jbi(obiVar2, i, ja3Var, b2), this);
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
                    cnh cnhVar = (cnh) objT2;
                    do {
                        value6 = n5gVar2.getValue();
                        nxeVar2 = (nxe) value6;
                    } while (!n5gVar2.i(value6, nxe.a(nxeVar2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, cnhVar == null ? nxeVar2.D : cnhVar, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1610612737, -1, -1, 67108863)));
                    return obj2;
                } catch (Exception unused2) {
                    do {
                        value4 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value4, nxe.a((nxe) value4, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1073741825, -1, -1, 67108863)));
                    return obj2;
                }
            case 2:
                n5g n5gVar3 = bzeVar.W;
                boolean z3 = this.x;
                try {
                    if (!z3) {
                        d26.N(obj);
                        do {
                            value8 = n5gVar3.getValue();
                        } while (!n5gVar3.i(value8, nxe.a((nxe) value8, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, true, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -268435457, -1, -1, 67108863)));
                        obi obiVar3 = bzeVar.f;
                        this.x = true;
                        objT3 = i53.T(obiVar3.f, new jbi(obiVar3, i, ja3Var, (byte) 2), this);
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
                    List listC = sqh.C(xcg.t1(((kb0) bzeVar.s.e.q.getValue()).t, '-'), (List) objT3);
                    do {
                        value9 = n5gVar3.getValue();
                        break;
                    } while (!n5gVar3.i(value9, nxe.a((nxe) value9, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, ayc.k0(listC), false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -402653185, -1, -1, 67108863)));
                    return obj2;
                } catch (Exception unused3) {
                    do {
                        value7 = n5gVar3.getValue();
                    } while (!n5gVar3.i(value7, nxe.a((nxe) value7, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -268435457, -1, -1, 67108863)));
                    return obj2;
                }
            case 3:
                return z(obj);
            case 4:
                return A(obj);
            case 5:
                return B(obj);
            default:
                boolean z4 = this.x;
                try {
                    if (!z4) {
                        d26.N(obj);
                        w6j w6jVar = bzeVar.l;
                        String str = bzeVar.F;
                        this.x = true;
                        if (w6jVar.U(str, i, true, this) == jc3Var) {
                            obj2 = jc3Var;
                        }
                    } else {
                        if (!z4) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    n5g n5gVar4 = bzeVar.W;
                    do {
                        value10 = n5gVar4.getValue();
                    } while (!n5gVar4.i(value10, nxe.a((nxe) value10, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, e.getMessage(), false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -524289, 67108863)));
                    return obj2;
                }
        }
    }
}
