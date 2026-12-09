package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ll5 extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ byte w;
    public ml5 x;
    public boolean y;
    public final /* synthetic */ ml5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ll5(ml5 ml5Var, long j, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = ml5Var;
        this.A = j;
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
        return ((ll5) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new ll5(this.z, this.A, ja3Var, (byte) 0);
            default:
                return new ll5(this.z, this.A, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:33:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x0177  */
    /* JADX WARN: Code duplicated, block: B:59:0x0194  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x01a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x018e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        jl5 jl5Var;
        ml5 ml5Var;
        Object objH;
        Object objG;
        n5g n5gVar;
        Object value2;
        jl5 jl5Var2;
        n5g n5gVar2;
        Object value3;
        jl5 jl5Var3;
        ArrayList arrayList;
        Object value4;
        jl5 jl5Var4;
        ml5 ml5Var2;
        Object objI;
        Object objG2;
        n5g n5gVar3;
        Object value5;
        jl5 jl5Var5;
        n5g n5gVar4;
        Object value6;
        jl5 jl5Var6;
        ArrayList arrayList2;
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        ml5 ml5Var3 = this.z;
        long j = this.A;
        dcd dcdVar = null;
        switch (b) {
            case 0:
                boolean z = this.y;
                if (!z) {
                    d26.N(obj);
                    n5g n5gVar5 = ml5Var3.d;
                    do {
                        value = n5gVar5.getValue();
                        jl5Var = (jl5) value;
                    } while (!n5gVar5.i(value, jl5.a(jl5Var, false, null, null, ayc.m0(cce.o0(jl5Var.d, new Long(j))), null, null, 55)));
                    y0g y0gVar = (y0g) ml5Var3.c.get(ml5Var3.b);
                    if (y0gVar != null) {
                        this.x = ml5Var3;
                        this.y = true;
                        objH = y0gVar.h(j, this);
                        if (objH == jc3Var) {
                            return jc3Var;
                        }
                        ml5Var = ml5Var3;
                    } else {
                        ml5Var = ml5Var3;
                    }
                    ml5Var.getClass();
                    objG = ml5.g(dcdVar);
                    if (!(objG instanceof acd)) {
                        n5gVar2 = ml5Var3.d;
                        do {
                            value3 = n5gVar2.getValue();
                            jl5Var3 = (jl5) value3;
                            mx6 mx6Var = jl5Var3.b;
                            arrayList = new ArrayList();
                            for (Object obj2 : mx6Var) {
                                if (((sk5) obj2).a != j) {
                                    arrayList.add(obj2);
                                }
                            }
                        } while (!n5gVar2.i(value3, jl5.a(jl5Var3, false, ayc.h0(arrayList), null, ayc.m0(cce.k0(jl5Var3.d, new Long(j))), null, null, 53)));
                    }
                    if (dcd.a(objG) != null) {
                        return woiVar;
                    }
                    n5gVar = ml5Var3.d;
                    do {
                        value2 = n5gVar.getValue();
                        jl5Var2 = (jl5) value2;
                    } while (!n5gVar.i(value2, jl5.a(jl5Var2, false, null, null, ayc.m0(cce.k0(jl5Var2.d, new Long(j))), null, "Failed to approve request", 23)));
                    return woiVar;
                }
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ml5Var = this.x;
                d26.N(obj);
                objH = ((dcd) obj).q;
                dcdVar = new dcd(objH);
                ml5Var.getClass();
                objG = ml5.g(dcdVar);
                if (!(objG instanceof acd)) {
                    n5gVar2 = ml5Var3.d;
                    do {
                        value3 = n5gVar2.getValue();
                        jl5Var3 = (jl5) value3;
                        mx6 mx6Var2 = jl5Var3.b;
                        arrayList = new ArrayList();
                        while (r4.hasNext()) {
                            if (((sk5) obj2).a != j) {
                                arrayList.add(obj2);
                            }
                        }
                    } while (!n5gVar2.i(value3, jl5.a(jl5Var3, false, ayc.h0(arrayList), null, ayc.m0(cce.k0(jl5Var3.d, new Long(j))), null, null, 53)));
                }
                if (dcd.a(objG) != null) {
                    return woiVar;
                }
                n5gVar = ml5Var3.d;
                do {
                    value2 = n5gVar.getValue();
                    jl5Var2 = (jl5) value2;
                } while (!n5gVar.i(value2, jl5.a(jl5Var2, false, null, null, ayc.m0(cce.k0(jl5Var2.d, new Long(j))), null, "Failed to approve request", 23)));
                return woiVar;
            default:
                boolean z2 = this.y;
                if (!z2) {
                    d26.N(obj);
                    n5g n5gVar6 = ml5Var3.d;
                    do {
                        value4 = n5gVar6.getValue();
                        jl5Var4 = (jl5) value4;
                    } while (!n5gVar6.i(value4, jl5.a(jl5Var4, false, null, null, ayc.m0(cce.o0(jl5Var4.d, new Long(j))), null, null, 55)));
                    y0g y0gVar2 = (y0g) ml5Var3.c.get(ml5Var3.b);
                    if (y0gVar2 != null) {
                        this.x = ml5Var3;
                        this.y = true;
                        objI = y0gVar2.i(j, this);
                        if (objI == jc3Var) {
                            return jc3Var;
                        }
                        ml5Var2 = ml5Var3;
                    } else {
                        ml5Var2 = ml5Var3;
                    }
                    ml5Var2.getClass();
                    objG2 = ml5.g(dcdVar);
                    if (!(objG2 instanceof acd)) {
                        n5gVar4 = ml5Var3.d;
                        do {
                            value6 = n5gVar4.getValue();
                            jl5Var6 = (jl5) value6;
                            mx6 mx6Var3 = jl5Var6.b;
                            arrayList2 = new ArrayList();
                            for (Object obj3 : mx6Var3) {
                                if (((sk5) obj3).a != j) {
                                    arrayList2.add(obj3);
                                }
                            }
                        } while (!n5gVar4.i(value6, jl5.a(jl5Var6, false, ayc.h0(arrayList2), null, ayc.m0(cce.k0(jl5Var6.d, new Long(j))), null, null, 53)));
                    }
                    if (dcd.a(objG2) != null) {
                        return woiVar;
                    }
                    n5gVar3 = ml5Var3.d;
                    do {
                        value5 = n5gVar3.getValue();
                        jl5Var5 = (jl5) value5;
                    } while (!n5gVar3.i(value5, jl5.a(jl5Var5, false, null, null, ayc.m0(cce.k0(jl5Var5.d, new Long(j))), null, "Failed to deny request", 23)));
                    return woiVar;
                }
                if (!z2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ml5Var2 = this.x;
                d26.N(obj);
                objI = ((dcd) obj).q;
                dcdVar = new dcd(objI);
                ml5Var2.getClass();
                objG2 = ml5.g(dcdVar);
                if (!(objG2 instanceof acd)) {
                    n5gVar4 = ml5Var3.d;
                    do {
                        value6 = n5gVar4.getValue();
                        jl5Var6 = (jl5) value6;
                        mx6 mx6Var4 = jl5Var6.b;
                        arrayList2 = new ArrayList();
                        while (r4.hasNext()) {
                            if (((sk5) obj3).a != j) {
                                arrayList2.add(obj3);
                            }
                        }
                    } while (!n5gVar4.i(value6, jl5.a(jl5Var6, false, ayc.h0(arrayList2), null, ayc.m0(cce.k0(jl5Var6.d, new Long(j))), null, null, 53)));
                }
                if (dcd.a(objG2) != null) {
                    return woiVar;
                }
                n5gVar3 = ml5Var3.d;
                do {
                    value5 = n5gVar3.getValue();
                    jl5Var5 = (jl5) value5;
                } while (!n5gVar3.i(value5, jl5.a(jl5Var5, false, null, null, ayc.m0(cce.k0(jl5Var5.d, new Long(j))), null, "Failed to deny request", 23)));
                return woiVar;
        }
    }
}
