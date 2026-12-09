package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class k93 extends ojg implements wt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k93(et5 et5Var, Object obj, ja3 ja3Var, byte b) {
        super(4, ja3Var);
        this.w = b;
        this.z = et5Var;
        this.A = obj;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj5 = this.A;
        switch (b) {
            case 0:
                k93 k93Var = new k93((et5) this.z, (p93) obj5, (ja3) obj4, (byte) 0);
                k93Var.x = (xn7) obj2;
                k93Var.y = (xn7) obj3;
                k93Var.x(woiVar);
                return woiVar;
            case 1:
                k93 k93Var2 = new k93((et5) this.z, (ut5) obj5, (ja3) obj4, (byte) 1);
                k93Var2.x = (xn7) obj2;
                k93Var2.y = (xn7) obj3;
                k93Var2.x(woiVar);
                return woiVar;
            case 2:
                k93 k93Var3 = new k93((et5) this.z, (d28) obj5, (ja3) obj4, (byte) 2);
                k93Var3.x = (yk7) obj2;
                k93Var3.y = (yk7) obj3;
                k93Var3.x(woiVar);
                return woiVar;
            case 3:
                k93 k93Var4 = new k93((yec) obj5, (ja3) obj4, (byte) 3);
                k93Var4.x = (List) obj;
                k93Var4.y = (tdb) obj2;
                k93Var4.z = (txf) obj3;
                return k93Var4.x(woiVar);
            case 4:
                k93 k93Var5 = new k93((et5) this.z, (n6d) obj5, (ja3) obj4, (byte) 4);
                k93Var5.x = (xn7) obj2;
                k93Var5.y = (xn7) obj3;
                k93Var5.x(woiVar);
                return woiVar;
            case 5:
                k93 k93Var6 = new k93((et5) this.z, (u6d) obj5, (ja3) obj4, (byte) 5);
                k93Var6.x = (xn7) obj2;
                k93Var6.y = (xn7) obj3;
                k93Var6.x(woiVar);
                return woiVar;
            case 6:
                k93 k93Var7 = new k93((et5) this.z, (i7d) obj5, (ja3) obj4, (byte) 6);
                k93Var7.x = (xn7) obj2;
                k93Var7.y = (xn7) obj3;
                k93Var7.x(woiVar);
                return woiVar;
            case 7:
                k93 k93Var8 = new k93((et5) this.z, (e8d) obj5, (ja3) obj4, (byte) 7);
                k93Var8.x = (xn7) obj2;
                k93Var8.y = (xn7) obj3;
                k93Var8.x(woiVar);
                return woiVar;
            default:
                k93 k93Var9 = new k93((e8d) obj5, (ja3) obj4, (byte) 8);
                k93Var9.x = (List) obj;
                k93Var9.y = (Set) obj2;
                k93Var9.z = (wv0) obj3;
                return k93Var9.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        List<jwf> listN1;
        Object value;
        byte b = this.w;
        byte b2 = 10;
        int i = 0;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        Object obj2 = this.A;
        switch (b) {
            case 0:
                xn7 xn7Var = (xn7) this.x;
                xn7 xn7Var2 = (xn7) this.y;
                d26.N(obj);
                ((et5) this.z).b();
                ((p93) obj2).e(new a93(xn7Var.a, xn7Var2.a));
                return woiVar;
            case 1:
                xn7 xn7Var3 = (xn7) this.x;
                xn7 xn7Var4 = (xn7) this.y;
                d26.N(obj);
                ((et5) this.z).b();
                ((ut5) obj2).p(new Integer(xn7Var3.a), new Integer(xn7Var4.a));
                return woiVar;
            case 2:
                yk7 yk7Var = (yk7) this.x;
                yk7 yk7Var2 = (yk7) this.y;
                d26.N(obj);
                ((et5) this.z).b();
                ((d28) obj2).q(new yx7(yk7Var.a, yk7Var2.a));
                return woiVar;
            case 3:
                List list = (List) this.x;
                tdb tdbVar = (tdb) this.y;
                txf txfVar = (txf) this.z;
                d26.N(obj);
                boolean z = txfVar.b == i1g.q;
                int iOrdinal = txfVar.a.ordinal();
                if (iOrdinal == 0) {
                    listN1 = z ? ql2.n1(list, v76.y(new jac((byte) 19), new jac((byte) 20))) : ql2.n1(list, new s7(new mcc((byte) 5), (byte) 23));
                } else if (iOrdinal == 1) {
                    listN1 = z ? ql2.n1(list, new mcc((byte) 6)) : ql2.n1(list, new mcc((byte) 8));
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return null;
                    }
                    listN1 = z ? ql2.n1(list, new mcc((byte) 7)) : ql2.n1(list, new mcc((byte) 9));
                }
                ArrayList arrayList = new ArrayList(rl2.t0(listN1, 10));
                for (jwf jwfVar : listN1) {
                    String str = jwfVar.b;
                    String str2 = jwfVar.e;
                    boolean z2 = jwfVar.c != null;
                    mx6 mx6VarH0 = ayc.h0(sxf.a(jwfVar.f, jwfVar.g, jwfVar.h, true));
                    Iterable iterable = (List) tdbVar.get(jwfVar.b);
                    if (iterable == null) {
                        iterable = mp4.q;
                    }
                    ArrayList arrayList2 = new ArrayList(rl2.t0(iterable, 10));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new rqb(null, null, (String) it.next(), null));
                    }
                    arrayList.add(new iwf(str, str2, z2, mx6VarH0, arrayList2));
                }
                return arrayList;
            case 4:
                xn7 xn7Var5 = (xn7) this.x;
                xn7 xn7Var6 = (xn7) this.y;
                d26.N(obj);
                ((et5) this.z).b();
                ((n6d) obj2).e(new b6d(xn7Var5.a, xn7Var6.a));
                return woiVar;
            case 5:
                xn7 xn7Var7 = (xn7) this.x;
                xn7 xn7Var8 = (xn7) this.y;
                d26.N(obj);
                ((et5) this.z).b();
                u6d u6dVar = (u6d) obj2;
                int i2 = xn7Var7.a;
                int i3 = xn7Var8.a;
                s6d s6dVar = (s6d) u6dVar.c.getValue();
                if (i2 >= 0 && i2 < s6dVar.c().size() && i3 >= 0 && i3 < s6dVar.c().size()) {
                    ArrayList arrayListA1 = ql2.A1(s6dVar.c());
                    arrayListA1.add(i3, arrayListA1.remove(i2));
                    mx6 mx6VarH1 = ayc.h0(arrayListA1);
                    u6dVar.f(mx6VarH1, s6dVar.a);
                    i53.A(e9e.r(u6dVar), null, null, new oza(u6dVar, s6dVar, mx6VarH1, null, (byte) 19), 3);
                }
                return woiVar;
            case 6:
                xn7 xn7Var9 = (xn7) this.x;
                xn7 xn7Var10 = (xn7) this.y;
                d26.N(obj);
                ((et5) this.z).b();
                i7d i7dVar = (i7d) obj2;
                int i4 = xn7Var9.a;
                int i5 = xn7Var10.a;
                n5g n5gVar = i7dVar.f;
                g7d g7dVar = (g7d) n5gVar.getValue();
                mx6 mx6Var = g7dVar.b;
                if (i4 >= 0 && i4 < mx6Var.size() && i5 >= 0 && i5 < mx6Var.size()) {
                    ArrayList arrayList3 = new ArrayList(mx6Var);
                    arrayList3.add(i5, (cyb) arrayList3.remove(i4));
                    ArrayList arrayList4 = new ArrayList(arrayList3);
                    for (Object obj3 : g7dVar.a) {
                        int i6 = i + 1;
                        if (i < 0) {
                            bn1.b0();
                            throw null;
                        }
                        cyb cybVar = (cyb) obj3;
                        if (!mx6Var.contains(cybVar)) {
                            int size = arrayList4.size();
                            if (i > size) {
                                i = size;
                            }
                            arrayList4.add(i, cybVar);
                        }
                        i = i6;
                    }
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, g7d.b((g7d) value, ayc.h0(arrayList4), ayc.h0(arrayList3), null, 4)));
                    i53.A(e9e.r(i7dVar), null, null, new lbc(b2, ja3Var, i7dVar, arrayList4), 3);
                }
                return woiVar;
            case 7:
                xn7 xn7Var11 = (xn7) this.x;
                xn7 xn7Var12 = (xn7) this.y;
                d26.N(obj);
                ((et5) this.z).b();
                e8d e8dVar = (e8d) obj2;
                int i7 = xn7Var11.a;
                int i8 = xn7Var12.a;
                n5g n5gVar2 = e8dVar.c;
                d8d d8dVar = (d8d) n5gVar2.getValue();
                mx6 mx6Var2 = d8dVar.b;
                if (i7 >= 0 && i7 < mx6Var2.size() && i8 >= 0 && i8 < mx6Var2.size()) {
                    ArrayList arrayList5 = new ArrayList(mx6Var2);
                    arrayList5.add(i8, arrayList5.remove(i7));
                    ArrayList arrayList6 = new ArrayList(arrayList5);
                    for (Object obj4 : d8dVar.a) {
                        int i9 = i + 1;
                        if (i < 0) {
                            bn1.b0();
                            throw null;
                        }
                        xtc xtcVar = (xtc) obj4;
                        if (!mx6Var2.contains(xtcVar)) {
                            int size2 = arrayList6.size();
                            if (i > size2) {
                                i = size2;
                            }
                            arrayList6.add(i, xtcVar);
                        }
                        i = i9;
                    }
                    n5gVar2.n(null, d8d.a(d8dVar, ayc.h0(arrayList6), ayc.h0(arrayList5), null, 12));
                    i53.A(e9e.r(e8dVar), null, null, new lbc((byte) 12, ja3Var, (Object) e8dVar, (Object) arrayList6), 3);
                }
                return woiVar;
            default:
                List list2 = (List) this.x;
                Set set = (Set) this.y;
                wv0 wv0Var = (wv0) this.z;
                d26.N(obj);
                return e8d.e(list2, set, wv0Var);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k93(pzi pziVar, ja3 ja3Var, byte b) {
        super(4, ja3Var);
        this.w = b;
        this.A = pziVar;
    }
}
