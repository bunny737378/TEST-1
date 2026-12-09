package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ao9 extends ojg implements ut5 {
    public Object A;
    public /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w = 5;
    public byte x;
    public int y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao9(ut5 ut5Var, ym9 ym9Var, int i, o1d o1dVar, it7 it7Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = ut5Var;
        this.A = ym9Var;
        this.y = i;
        this.B = o1dVar;
        this.C = it7Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ao9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((ao9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((ao9) v((ja3) obj2, (vnj) obj)).x(woiVar);
            case 3:
                return ((ao9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((ao9) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((ao9) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        switch (b) {
            case 0:
                return new ao9((ut5) this.z, (ym9) this.A, this.y, (o1d) this.B, (it7) obj2, ja3Var);
            case 1:
                return new ao9((l8a) this.z, (gx4) this.A, (String) this.B, this.y, (Integer) obj2, ja3Var);
            case 2:
                ao9 ao9Var = new ao9((nma) this.B, (String) obj2, ja3Var);
                ao9Var.A = obj;
                return ao9Var;
            case 3:
                ao9 ao9Var2 = new ao9((wzd) obj2, this.y, ja3Var);
                ao9Var2.B = obj;
                return ao9Var2;
            case 4:
                return new ao9((List) this.z, (qx3) this.A, (e4a) this.B, (z3e) obj2, ja3Var);
            default:
                ao9 ao9Var3 = new ao9(this.y, (f7i) obj2, ja3Var);
                ao9Var3.B = obj;
                return ao9Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ce  */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Object objP;
        tn9 tn9VarA;
        Object objI;
        Object objA;
        Integer num;
        int i;
        Integer num2;
        int iIntValue;
        Object objM0;
        Integer num3;
        az3 az3VarC;
        Object objC;
        Object objT;
        int iIndexOf;
        az3 az3VarC2;
        Object objC2;
        Object objT2;
        byte b = this.w;
        byte b2 = 5;
        woi woiVar = woi.a;
        byte b3 = 0;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.C;
        byte b4 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                int i2 = this.y;
                ym9 ym9Var = (ym9) this.A;
                o1d o1dVar = (o1d) this.B;
                byte b5 = this.x;
                if (b5 == 0) {
                    d26.N(obj);
                    ut5 ut5Var = (ut5) this.z;
                    Object obj3 = ym9Var.s.get(i2);
                    this.x = (byte) 1;
                    objP = ut5Var.p(obj3, this);
                    if (objP != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b5 == 1) {
                    d26.N(obj);
                    objP = obj;
                } else {
                    if (b5 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
                int iOrdinal = ((vn9) objP).ordinal();
                if (iOrdinal == 0) {
                    tn9 tn9Var = (tn9) o1dVar.q;
                    tn9VarA = tn9.a(tn9Var, 0, tn9Var.b + 1, 0, 5);
                } else if (iOrdinal == 1) {
                    tn9 tn9Var2 = (tn9) o1dVar.q;
                    tn9VarA = tn9.a(tn9Var2, 0, 0, tn9Var2.c + 1, 3);
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    tn9VarA = (tn9) o1dVar.q;
                }
                tn9 tn9VarA2 = tn9.a(tn9VarA, i2 + 1, 0, 0, 6);
                o1dVar.q = tn9VarA2;
                if (!ym9Var.r) {
                    return woiVar;
                }
                this.x = (byte) 2;
                if (((it7) obj2).p(tn9VarA2, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            case 1:
                gx4 gx4Var = (gx4) this.A;
                l8a l8aVar = (l8a) this.z;
                byte b6 = this.x;
                if (b6 == 0) {
                    d26.N(obj);
                    uqi uqiVar = l8aVar.b;
                    wv0 wv0Var = l8aVar.g;
                    yk0 yk0Var = gx4Var.a;
                    int i3 = yk0Var.b;
                    boolean z = yk0Var.c;
                    cn9 cn9Var = new cn9((String) this.B, yk0Var.r, new Integer(this.y), (Integer) obj2);
                    mx6 mx6Var = gx4Var.a.o;
                    this.x = (byte) 1;
                    objI = uqiVar.i(wv0Var, i3, z, cn9Var, mx6Var, this);
                    if (objI != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b6 != 1) {
                    if (b6 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                objI = obj;
                List list = (List) objI;
                if (list.isEmpty()) {
                    return woiVar;
                }
                this.x = (byte) 2;
                if (l8aVar.p(list, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            case 2:
                nma nmaVar = (nma) this.B;
                vnj vnjVar = (vnj) this.A;
                byte b7 = this.x;
                if (b7 != 0) {
                    if (b7 == 1) {
                        i = this.y;
                        Integer num4 = (Integer) this.z;
                        d26.N(obj);
                        num = num4;
                        objA = obj;
                    } else if (b7 == 2) {
                        int i4 = this.y;
                        num3 = (Integer) this.z;
                        d26.N(obj);
                        iIntValue = i4;
                        objM0 = obj;
                        if (((Number) objM0).intValue() < iIntValue) {
                            num3 = null;
                        }
                        if (num3 != null) {
                            return bjb.C(num3.intValue(), "error_list_items_total_with_count:");
                        }
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                Integer num5 = vnjVar.b;
                if (num5 != null) {
                    int iIntValue2 = num5.intValue();
                    ob8 ob8Var = nmaVar.d;
                    this.A = vnjVar;
                    this.z = num5;
                    this.y = iIntValue2;
                    this.x = (byte) 1;
                    objA = ob8Var.a((String) obj2, this);
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                    num = num5;
                    i = iIntValue2;
                } else {
                    num2 = vnjVar.c;
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                        ob8 ob8Var2 = nmaVar.d;
                        this.A = null;
                        this.z = num2;
                        this.y = iIntValue;
                        this.x = (byte) 2;
                        objM0 = leg.M0(this, new va8(ja3Var, b2), ob8Var2.a, true, false);
                        if (objM0 != jc3Var) {
                            return jc3Var;
                        }
                        num3 = num2;
                        if (((Number) objM0).intValue() < iIntValue) {
                            num3 = null;
                        }
                        if (num3 != null) {
                            return bjb.C(num3.intValue(), "error_list_items_total_with_count:");
                        }
                    }
                }
                return null;
                if (((Number) objA).intValue() < i) {
                    num = null;
                }
                if (num != null) {
                    return bjb.C(num.intValue(), "error_list_full_with_count:");
                }
                num2 = vnjVar.c;
                if (num2 != null) {
                    iIntValue = num2.intValue();
                    ob8 ob8Var3 = nmaVar.d;
                    this.A = null;
                    this.z = num2;
                    this.y = iIntValue;
                    this.x = (byte) 2;
                    objM0 = leg.M0(this, new va8(ja3Var, b2), ob8Var3.a, true, false);
                    if (objM0 != jc3Var) {
                        return jc3Var;
                    }
                    num3 = num2;
                    if (((Number) objM0).intValue() < iIntValue) {
                        num3 = null;
                    }
                    if (num3 != null) {
                        return bjb.C(num3.intValue(), "error_list_items_total_with_count:");
                    }
                }
                return null;
            case 3:
                wzd wzdVar = (wzd) obj2;
                hc3 hc3Var = (hc3) this.B;
                byte b8 = this.x;
                if (b8 != 0) {
                    if (b8 == 1) {
                        az3VarC = (az3) this.z;
                        d26.N(obj);
                        objC = obj;
                    } else {
                        if (b8 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Object obj4 = this.A;
                        d26.N(obj);
                        objC = obj4;
                        objT = obj;
                    }
                    return new k3b(objC, objT);
                }
                d26.N(obj);
                az3 az3VarC3 = i53.c(hc3Var, null, new fzd(wzdVar, this.y, ja3Var, b3), 3);
                az3VarC = i53.c(hc3Var, null, new uyd((byte) 4, ja3Var, wzdVar), 3);
                this.B = null;
                this.z = az3VarC;
                this.x = (byte) 1;
                objC = az3VarC3.C(this);
                if (objC == jc3Var) {
                    return jc3Var;
                }
                this.B = null;
                this.z = null;
                this.A = objC;
                this.x = (byte) 2;
                objT = az3VarC.T(this);
                if (objT == jc3Var) {
                    return jc3Var;
                }
                return new k3b(objC, objT);
            case 4:
                qx3 qx3Var = (qx3) this.A;
                List list2 = (List) this.z;
                byte b9 = this.x;
                if (b9 == 0) {
                    d26.N(obj);
                    e4a e4aVar = (e4a) this.B;
                    jhd jhdVar = o2e.a;
                    iIndexOf = list2.indexOf(((p2e) e4aVar.getValue()).C);
                    if (iIndexOf >= 0 && iIndexOf != ((c4b) qx3Var.e.u).h()) {
                        this.y = iIndexOf;
                        this.x = (byte) 1;
                        if (u2b.u(qx3Var, iIndexOf, this) != jc3Var) {
                        }
                    }
                    return jc3Var;
                }
                if (b9 != 1) {
                    if (b9 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                iIndexOf = this.y;
                d26.N(obj);
                ba0 ba0VarW = e77.W(new z34(qx3Var, (byte) 13));
                eld eldVar = new eld(list2, (z3e) obj2, (byte) 2);
                this.y = iIndexOf;
                this.x = (byte) 2;
                if (ba0VarW.a(eldVar, this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            default:
                f7i f7iVar = (f7i) obj2;
                int i5 = this.y;
                hc3 hc3Var2 = (hc3) this.B;
                byte b10 = this.x;
                if (b10 != 0) {
                    if (b10 == 1) {
                        az3VarC2 = (az3) this.z;
                        d26.N(obj);
                        objC2 = obj;
                    } else {
                        if (b10 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Object obj5 = this.A;
                        d26.N(obj);
                        objC2 = obj5;
                        objT2 = obj;
                    }
                    return new k3b(objC2, objT2);
                }
                d26.N(obj);
                az3 az3VarC4 = i53.c(hc3Var2, null, new g6i(b3, i5, ja3Var, f7iVar), 3);
                az3VarC2 = i53.c(hc3Var2, null, new g6i(b4, i5, ja3Var, f7iVar), 3);
                this.B = null;
                this.z = az3VarC2;
                this.x = (byte) 1;
                objC2 = az3VarC4.C(this);
                if (objC2 == jc3Var) {
                    return jc3Var;
                }
                this.B = null;
                this.z = null;
                this.A = objC2;
                this.x = (byte) 2;
                objT2 = az3VarC2.T(this);
                if (objT2 == jc3Var) {
                    return jc3Var;
                }
                return new k3b(objC2, objT2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao9(int i, f7i f7iVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = i;
        this.C = f7iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao9(l8a l8aVar, gx4 gx4Var, String str, int i, Integer num, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = l8aVar;
        this.A = gx4Var;
        this.B = str;
        this.y = i;
        this.C = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao9(nma nmaVar, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = nmaVar;
        this.C = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao9(wzd wzdVar, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = wzdVar;
        this.y = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao9(List list, qx3 qx3Var, e4a e4aVar, z3e z3eVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = list;
        this.A = qx3Var;
        this.B = e4aVar;
        this.C = z3eVar;
    }
}
