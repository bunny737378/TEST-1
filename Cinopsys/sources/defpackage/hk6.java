package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class hk6 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ rk6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hk6(rk6 rk6Var, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = rk6Var;
        this.A = i;
    }

    private final Object z(Object obj) throws Throwable {
        Object acdVar;
        Object value;
        uj6 uj6Var;
        Object value2;
        uj6 uj6Var2;
        a3b a3bVar;
        v2 v2Var;
        Integer numG0;
        Object objD;
        hk6 hk6Var = this;
        boolean z = hk6Var.x;
        byte b = 0;
        ja3 ja3Var = null;
        rk6 rk6Var = hk6Var.z;
        try {
            if (!z) {
                d26.N(obj);
                n5g n5gVar = rk6Var.u;
                while (true) {
                    Object value3 = n5gVar.getValue();
                    uj6 uj6Var3 = (uj6) value3;
                    if (n5gVar.i(value3, uj6.a(uj6Var3, a3b.a(uj6Var3.a, null, false, true, false, null, null, 59), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -2, -1, 63))) {
                        break;
                    }
                    hk6Var = this;
                }
                uj6 uj6Var4 = (uj6) rk6Var.u.getValue();
                int i = hk6Var.A;
                w73 w73VarE = rk6Var.e();
                na4 na4Var = uj6Var4.e;
                ga4 ga4VarO = rk6Var.o(uj6Var4, false);
                hk6Var.y = null;
                hk6Var.x = true;
                objD = w73VarE.D(na4Var, i, ga4VarO, false, hk6Var);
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
                objD = obj;
            }
            acdVar = (o73) objD;
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (!(acdVar instanceof acd)) {
            o73 o73Var = (o73) acdVar;
            v2 v2Var2 = ((uj6) rk6Var.u.getValue()).a.a;
            ArrayList arrayList = new ArrayList(rl2.t0(v2Var2, 10));
            Iterator<E> it = v2Var2.iterator();
            while (it.hasNext()) {
                arrayList.add(((qh9) it.next()).a);
            }
            Set setD1 = ql2.D1(arrayList);
            List list = o73Var.a;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (!setD1.contains(((qh9) obj2).a)) {
                    arrayList2.add(obj2);
                }
            }
            n5g n5gVar2 = rk6Var.u;
            do {
                value2 = n5gVar2.getValue();
                uj6Var2 = (uj6) value2;
                a3bVar = uj6Var2.a;
                v2Var = a3bVar.a;
                v2Var.getClass();
            } while (!n5gVar2.i(value2, uj6.a(uj6Var2, a3b.a(a3bVar, v2Var.d(arrayList2), false, false, false, null, o73Var.b, 26), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -2, -1, 63)));
            rk6Var.J();
            if (rk6Var.q.i()) {
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj3 = arrayList2.get(i2);
                    i2++;
                    qh9 qh9Var = (qh9) obj3;
                    String str = (String) qh9Var.j.get(zs6.v);
                    k3b k3bVar = (str == null || (numG0 = edg.G0(10, str)) == null) ? null : new k3b(qh9Var.a, new Integer(numG0.intValue()));
                    if (k3bVar != null) {
                        arrayList3.add(k3bVar);
                    }
                }
                Map mapB0 = jk8.b0(arrayList3);
                if (!mapB0.isEmpty()) {
                    i53.A(e9e.r(rk6Var), null, null, new jk6(rk6Var, mapB0, ja3Var, b), 3);
                }
            }
        }
        Throwable thA = dcd.a(acdVar);
        if (thA != null) {
            if (thA instanceof CancellationException) {
                throw thA;
            }
            n5g n5gVar3 = rk6Var.u;
            do {
                value = n5gVar3.getValue();
                uj6Var = (uj6) value;
            } while (!n5gVar3.i(value, uj6.a(uj6Var, uj6Var.a.c(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -2, -1, 63)));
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
        }
        return ((hk6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                hk6 hk6Var = new hk6(this.z, this.A, ja3Var, (byte) 0);
                hk6Var.y = obj;
                return hk6Var;
            case 1:
                hk6 hk6Var2 = new hk6(this.z, this.A, ja3Var, (byte) 1);
                hk6Var2.y = obj;
                return hk6Var2;
            case 2:
                hk6 hk6Var3 = new hk6(this.z, this.A, ja3Var, (byte) 2);
                hk6Var3.y = obj;
                return hk6Var3;
            default:
                hk6 hk6Var4 = new hk6(this.z, this.A, ja3Var, (byte) 3);
                hk6Var4.y = obj;
                return hk6Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Object acdVar;
        Object value;
        uj6 uj6Var;
        Object value2;
        uj6 uj6Var2;
        Object objU;
        Object acdVar2;
        Object value3;
        uj6 uj6Var3;
        Object value4;
        uj6 uj6Var4;
        a3b a3bVar;
        v2 v2Var;
        Object value5;
        uj6 uj6Var5;
        Object objD;
        Object acdVar3;
        Object value6;
        uj6 uj6Var6;
        Object value7;
        uj6 uj6Var7;
        a3b a3bVar2;
        v2 v2Var2;
        Integer numG0;
        Object value8;
        uj6 uj6Var8;
        Object objM;
        hk6 hk6Var = this;
        byte b = hk6Var.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        rk6 rk6Var = hk6Var.z;
        byte b2 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = hk6Var.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        n5g n5gVar = rk6Var.u;
                        while (true) {
                            Object value9 = n5gVar.getValue();
                            uj6 uj6Var9 = (uj6) value9;
                            if (n5gVar.i(value9, uj6.a(uj6Var9, null, null, a3b.a(uj6Var9.c, null, false, true, false, null, null, 59), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -5, -1, 63))) {
                                uj6 uj6Var10 = (uj6) rk6Var.u.getValue();
                                int i = hk6Var.A;
                                w73 w73VarE = rk6Var.e();
                                e84 e84Var = uj6Var10.g;
                                ga4 ga4Var = new ga4(uj6Var10.o, uj6Var10.q, null, uj6Var10.j.q, 4);
                                hk6Var.y = null;
                                hk6Var.x = true;
                                objU = w73VarE.u(e84Var, i, ga4Var, false, hk6Var);
                                if (objU == jc3Var) {
                                    return jc3Var;
                                }
                            } else {
                                hk6Var = this;
                            }
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objU = obj;
                    }
                    acdVar = (o73) objU;
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (!(acdVar instanceof acd)) {
                    o73 o73Var = (o73) acdVar;
                    v2 v2Var3 = ((uj6) rk6Var.u.getValue()).c.a;
                    ArrayList arrayList = new ArrayList(rl2.t0(v2Var3, 10));
                    Iterator<E> it = v2Var3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((qh9) it.next()).a);
                    }
                    Set setD1 = ql2.D1(arrayList);
                    List list = o73Var.a;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        if (!setD1.contains(((qh9) obj2).a)) {
                            arrayList2.add(obj2);
                        }
                    }
                    n5g n5gVar2 = rk6Var.u;
                    do {
                        value2 = n5gVar2.getValue();
                        uj6Var2 = (uj6) value2;
                    } while (!n5gVar2.i(value2, uj6.a(uj6Var2, null, null, a3b.a(uj6Var2.c, ayc.k0(ql2.f1(uj6Var2.c.a, arrayList2)), false, false, false, null, o73Var.b, 26), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -5, -1, 63)));
                    rk6Var.I();
                }
                Throwable thA = dcd.a(acdVar);
                if (thA == null) {
                    return woiVar;
                }
                if (thA instanceof CancellationException) {
                    throw thA;
                }
                n5g n5gVar3 = rk6Var.u;
                do {
                    value = n5gVar3.getValue();
                    uj6Var = (uj6) value;
                } while (!n5gVar3.i(value, uj6.a(uj6Var, null, null, uj6Var.c.c(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -5, -1, 63)));
                return woiVar;
            case 1:
                boolean z2 = hk6Var.x;
                try {
                    if (!z2) {
                        d26.N(obj);
                        n5g n5gVar4 = rk6Var.u;
                        do {
                            value5 = n5gVar4.getValue();
                            uj6Var5 = (uj6) value5;
                        } while (!n5gVar4.i(value5, uj6.a(uj6Var5, null, null, null, a3b.a(uj6Var5.d, null, false, true, false, null, null, 59), null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -9, -1, 63)));
                        uj6 uj6Var11 = (uj6) rk6Var.u.getValue();
                        int i2 = hk6Var.A;
                        w73 w73VarE2 = rk6Var.e();
                        ma4 ma4Var = uj6Var11.k;
                        la4 la4Var = uj6Var11.l;
                        hk6Var.y = null;
                        hk6Var.x = true;
                        objD = w73VarE2.d(ma4Var, la4Var, i2, false, hk6Var);
                        if (objD == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objD = obj;
                    }
                    acdVar2 = (o73) objD;
                    break;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                if (!(acdVar2 instanceof acd)) {
                    o73 o73Var2 = (o73) acdVar2;
                    v2 v2Var4 = ((uj6) rk6Var.u.getValue()).d.a;
                    ArrayList arrayList3 = new ArrayList(rl2.t0(v2Var4, 10));
                    Iterator<E> it2 = v2Var4.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((ka4) it2.next()).a);
                    }
                    Set setD2 = ql2.D1(arrayList3);
                    List list2 = o73Var2.a;
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : list2) {
                        if (!setD2.contains(((ka4) obj3).a)) {
                            arrayList4.add(obj3);
                        }
                    }
                    n5g n5gVar5 = rk6Var.u;
                    do {
                        value4 = n5gVar5.getValue();
                        uj6Var4 = (uj6) value4;
                        a3bVar = uj6Var4.d;
                        v2Var = a3bVar.a;
                        v2Var.getClass();
                    } while (!n5gVar5.i(value4, uj6.a(uj6Var4, null, null, null, a3b.a(a3bVar, v2Var.d(arrayList4), false, false, false, null, o73Var2.b, 26), null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -9, -1, 63)));
                }
                Throwable thA2 = dcd.a(acdVar2);
                if (thA2 == null) {
                    return woiVar;
                }
                if (thA2 instanceof CancellationException) {
                    throw thA2;
                }
                n5g n5gVar6 = rk6Var.u;
                do {
                    value3 = n5gVar6.getValue();
                    uj6Var3 = (uj6) value3;
                } while (!n5gVar6.i(value3, uj6.a(uj6Var3, null, null, null, uj6Var3.d.c(), null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -9, -1, 63)));
                return woiVar;
            case 2:
                return z(obj);
            default:
                boolean z3 = hk6Var.x;
                try {
                    if (!z3) {
                        d26.N(obj);
                        n5g n5gVar7 = rk6Var.u;
                        do {
                            value8 = n5gVar7.getValue();
                            uj6Var8 = (uj6) value8;
                        } while (!n5gVar7.i(value8, uj6.a(uj6Var8, null, a3b.a(uj6Var8.b, null, false, true, false, null, null, 59), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -3, -1, 63)));
                        uj6 uj6Var12 = (uj6) rk6Var.u.getValue();
                        int i3 = hk6Var.A;
                        w73 w73VarE3 = rk6Var.e();
                        zb4 zb4Var = uj6Var12.f;
                        ga4 ga4VarO = rk6Var.o(uj6Var12, true);
                        hk6Var.y = null;
                        hk6Var.x = true;
                        objM = w73VarE3.m(zb4Var, i3, ga4VarO, false, hk6Var);
                        if (objM == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objM = obj;
                    }
                    acdVar3 = (o73) objM;
                    break;
                } catch (Throwable th3) {
                    acdVar3 = new acd(th3);
                }
                if (!(acdVar3 instanceof acd)) {
                    o73 o73Var3 = (o73) acdVar3;
                    v2 v2Var5 = ((uj6) rk6Var.u.getValue()).b.a;
                    ArrayList arrayList5 = new ArrayList(rl2.t0(v2Var5, 10));
                    Iterator<E> it3 = v2Var5.iterator();
                    while (it3.hasNext()) {
                        arrayList5.add(((qh9) it3.next()).a);
                    }
                    Set setD3 = ql2.D1(arrayList5);
                    List list3 = o73Var3.a;
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj4 : list3) {
                        if (!setD3.contains(((qh9) obj4).a)) {
                            arrayList6.add(obj4);
                        }
                    }
                    n5g n5gVar8 = rk6Var.u;
                    do {
                        value7 = n5gVar8.getValue();
                        uj6Var7 = (uj6) value7;
                        a3bVar2 = uj6Var7.b;
                        v2Var2 = a3bVar2.a;
                        v2Var2.getClass();
                    } while (!n5gVar8.i(value7, uj6.a(uj6Var7, null, a3b.a(a3bVar2, v2Var2.d(arrayList6), false, false, false, null, o73Var3.b, 26), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -3, -1, 63)));
                    rk6Var.K();
                    if (rk6Var.q.i()) {
                        ArrayList arrayList7 = new ArrayList();
                        int size = arrayList6.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj5 = arrayList6.get(i4);
                            i4++;
                            qh9 qh9Var = (qh9) obj5;
                            String str = (String) qh9Var.j.get(zs6.v);
                            k3b k3bVar = (str == null || (numG0 = edg.G0(10, str)) == null) ? null : new k3b(qh9Var.a, new Integer(numG0.intValue()));
                            if (k3bVar != null) {
                                arrayList7.add(k3bVar);
                            }
                        }
                        Map mapB0 = jk8.b0(arrayList7);
                        if (!mapB0.isEmpty()) {
                            i53.A(e9e.r(rk6Var), null, null, new jk6(rk6Var, mapB0, ja3Var, b2), 3);
                        }
                    }
                }
                Throwable thA3 = dcd.a(acdVar3);
                if (thA3 == null) {
                    return woiVar;
                }
                if (thA3 instanceof CancellationException) {
                    throw thA3;
                }
                n5g n5gVar9 = rk6Var.u;
                do {
                    value6 = n5gVar9.getValue();
                    uj6Var6 = (uj6) value6;
                } while (!n5gVar9.i(value6, uj6.a(uj6Var6, null, uj6Var6.b.c(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, false, false, false, null, false, false, false, false, false, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, false, false, false, false, false, false, false, false, false, false, false, false, null, null, null, null, null, 0, -3, -1, 63)));
                return woiVar;
        }
    }
}
