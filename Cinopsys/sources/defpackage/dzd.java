package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dzd extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dzd(Object obj, int i, int i2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = i;
        this.A = i2;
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
        }
        return ((dzd) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                return new dzd((wzd) obj2, this.z, this.A, ja3Var, (byte) 0);
            case 1:
                return new dzd((wzd) obj2, this.z, this.A, ja3Var, (byte) 1);
            case 2:
                return new dzd((wzd) obj2, this.z, this.A, ja3Var, (byte) 2);
            default:
                return new dzd((obi) obj2, this.z, this.A, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objX;
        Object value;
        tyd tydVar;
        Object value2;
        Object value3;
        Object objT;
        Object value4;
        tyd tydVar2;
        List list;
        List list2;
        v2 v2VarK0;
        List list3;
        Object objV;
        Object value5;
        Object objE;
        byte b = this.w;
        woi woiVar = woi.a;
        int i = this.A;
        int i2 = this.z;
        Object obj2 = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                wzd wzdVar = (wzd) obj2;
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        w73 w73VarE = wzdVar.e();
                        String str = wzdVar.v;
                        this.x = true;
                        objX = w73VarE.x(str, i2, i, this);
                        if (objX == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objX = obj;
                    }
                    Integer num = (Integer) objX;
                    if (num == null) {
                        return woiVar;
                    }
                    int iIntValue = num.intValue();
                    if (((Number) wzdVar.x.getValue()).intValue() != i2) {
                        return woiVar;
                    }
                    n5g n5gVar = wzdVar.z;
                    do {
                        value = n5gVar.getValue();
                        tydVar = (tyd) value;
                        break;
                    } while (!n5gVar.i(value, tyd.a(tydVar, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, tydVar.N0.i(new Integer(i), new Integer(iIntValue)), false, -1, -1, 402653183)));
                    return woiVar;
                } catch (Exception unused) {
                    return woiVar;
                }
            case 1:
                wzd wzdVar2 = (wzd) obj2;
                n5g n5gVar2 = wzdVar2.z;
                boolean z2 = this.x;
                int i3 = this.A;
                try {
                    if (!z2) {
                        d26.N(obj);
                        do {
                            value3 = n5gVar2.getValue();
                        } while (!n5gVar2.i(value3, tyd.a((tyd) value3, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, true, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -1, 536870895)));
                        obi obiVar = wzdVar2.b;
                        int i4 = this.z;
                        this.x = true;
                        objT = i53.T(obiVar.f, new dzd(obiVar, i4, i3, null, (byte) 3), this);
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
                    if (((Number) wzdVar2.x.getValue()).intValue() != i3) {
                        return woiVar;
                    }
                    do {
                        value4 = n5gVar2.getValue();
                        tydVar2 = (tyd) value4;
                        list = mp4.q;
                        if (zfhVar == null || (list2 = zfhVar.a) == null) {
                            list2 = list;
                        }
                        v2VarK0 = ayc.k0(list2);
                        if (zfhVar != null && (list3 = zfhVar.c) != null) {
                            list = list3;
                        }
                    } while (!n5gVar2.i(value4, tyd.a(tydVar2, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, v2VarK0, ayc.k0(list), false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -1, 536870883)));
                    return woiVar;
                } catch (Exception unused2) {
                    do {
                        value2 = n5gVar2.getValue();
                    } while (!n5gVar2.i(value2, tyd.a((tyd) value2, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -1, 536870895)));
                    return woiVar;
                }
            case 2:
                wzd wzdVar3 = (wzd) obj2;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        objV = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                xrb xrbVar = wzdVar3.q.c;
                this.x = true;
                objV = bf3.v(xrbVar, this);
                if (objV == jc3Var) {
                    return jc3Var;
                }
                int iOrdinal = ((ws3) objV).ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    gu3 gu3Var = gu3.a;
                    String strB = gu3.B();
                    wzdVar3.B(i2, i, strB);
                    return woiVar;
                }
                if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                n5g n5gVar3 = wzdVar3.z;
                do {
                    value5 = n5gVar3.getValue();
                } while (!n5gVar3.i(value5, tyd.a((tyd) value5, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, false, false, null, true, new Integer(i), null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -196609, 536870911)));
                return woiVar;
            default:
                boolean z4 = this.x;
                try {
                    if (z4) {
                        if (z4) {
                            d26.N(obj);
                            objE = obj;
                        } else {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                    d26.N(obj);
                    obi obiVar2 = (obi) obj2;
                    zmh zmhVar = obiVar2.b;
                    String strK = obiVar2.c.k();
                    this.x = true;
                    bm2 bm2Var = zmhVar.a;
                    objE = bm2Var.e(qo6.b, "tv/{tv_id}/season/{season_number}/credits", new vmh(i2, i, strK, (byte) 0), new ymh(bm2Var, (byte) 9), this);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    pbd pbdVar = (pbd) objE;
                    if (pbdVar.a()) {
                        return (zfh) pbdVar.d;
                    }
                } catch (Exception unused3) {
                }
                return null;
        }
    }
}
