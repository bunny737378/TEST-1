package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class r2e extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ z3e y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r2e(z3e z3eVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = z3eVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((r2e) v((ja3) obj2, (Map) obj)).x(woiVar);
                break;
            case 1:
                ((r2e) v((ja3) obj2, (s4c) obj)).x(woiVar);
                break;
            case 2:
                ((r2e) v((ja3) obj2, (v30) obj)).x(woiVar);
                break;
            case 3:
                ((r2e) v((ja3) obj2, (wv0) obj)).x(woiVar);
                break;
            default:
                ((r2e) v((ja3) obj2, (iji) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        z3e z3eVar = this.y;
        switch (b) {
            case 0:
                r2e r2eVar = new r2e(z3eVar, ja3Var, (byte) 0);
                r2eVar.x = obj;
                return r2eVar;
            case 1:
                r2e r2eVar2 = new r2e(z3eVar, ja3Var, (byte) 1);
                r2eVar2.x = obj;
                return r2eVar2;
            case 2:
                r2e r2eVar3 = new r2e(z3eVar, ja3Var, (byte) 2);
                r2eVar3.x = obj;
                return r2eVar3;
            case 3:
                r2e r2eVar4 = new r2e(z3eVar, ja3Var, (byte) 3);
                r2eVar4.x = obj;
                return r2eVar4;
            default:
                r2e r2eVar5 = new r2e(z3eVar, ja3Var, (byte) 4);
                r2eVar5.x = obj;
                return r2eVar5;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        Object value3;
        boolean z;
        Object value4;
        p2e p2eVar;
        int i;
        pe6 pe6VarB;
        pe6 pe6Var;
        tdb tdbVarL0;
        ArrayList arrayList;
        byte b = this.w;
        woi woiVar = woi.a;
        z3e z3eVar = this.y;
        switch (b) {
            case 0:
                Map map = (Map) this.x;
                ArrayList arrayListV = tb2.v(obj);
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    n58 n58VarA = ((d78) entry.getValue()).a();
                    k3b k3bVar = n58VarA != null ? new k3b(str, n58VarA) : null;
                    if (k3bVar != null) {
                        arrayListV.add(k3bVar);
                    }
                }
                tdb tdbVarL1 = ayc.l0(jk8.b0(arrayListV));
                n5g n5gVar = z3eVar.J;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, p2e.a((p2e) value, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, tdbVarL1, null, null, null, null, false, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -33554433, 16383)));
                z3eVar.D();
                break;
            case 1:
                s4c s4cVar = (s4c) this.x;
                d26.N(obj);
                n5g n5gVar2 = z3eVar.J;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, p2e.a((p2e) value2, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, s4cVar, null, false, false, null, false, null, null, false, null, null, null, -1, 16379)));
                break;
            case 2:
                v30 v30Var = (v30) this.x;
                d26.N(obj);
                n5g n5gVar3 = z3eVar.J;
                do {
                    value3 = n5gVar3.getValue();
                } while (!n5gVar3.i(value3, p2e.a((p2e) value3, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, v30Var, false, false, null, false, null, null, false, null, null, null, -1, 16375)));
                break;
            case 3:
                wv0 wv0Var = (wv0) this.x;
                d26.N(obj);
                n5g n5gVar4 = z3eVar.J;
                while (true) {
                    Object value5 = n5gVar4.getValue();
                    gw0 gw0Var = z3eVar.h;
                    Set set = gw0.b;
                    wv0 wv0Var2 = wv0Var;
                    if (!n5gVar4.i(value5, p2e.a((p2e) value5, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, false, null, 0, false, null, null, false, false, null, gw0Var.b(wv0Var, ty1.t, null), null, null, false, null, null, wv0Var2, -1, 8063))) {
                        wv0Var = wv0Var2;
                    }
                    break;
                }
                break;
            default:
                iji ijiVar = (iji) this.x;
                d26.N(obj);
                List<t2e> list = (List) ijiVar.q;
                Map map2 = (Map) ijiVar.t;
                String str2 = (String) ijiVar.u;
                int i2 = 10;
                ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
                for (t2e t2eVar : list) {
                    pe6 pe6Var2 = t2eVar.a;
                    List<ne6> listA = t2eVar.a(str2);
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : listA) {
                        if (((ne6) obj2).a.length() > 0) {
                            arrayList3.add(obj2);
                        }
                    }
                    ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, i2));
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj3 = arrayList3.get(i3);
                        i3++;
                        ne6 ne6Var = (ne6) obj3;
                        List list2 = list;
                        Long lI0 = edg.I0(10, xcg.f1(ne6Var.a, "local_"));
                        arrayList4.add(new mui(lI0 != null ? lI0.longValue() : ne6Var.a.hashCode(), ne6Var.b, ne6Var.c, ne6Var.d, null, null, null, ne6Var.a, 112));
                        list = list2;
                        i2 = 10;
                    }
                    List list3 = list;
                    int i4 = i2;
                    int iQ = kk8.Q(rl2.t0(listA, i4));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                    for (ne6 ne6Var2 : listA) {
                        String str3 = ne6Var2.a;
                        Integer num = ne6Var2.o;
                        linkedHashMap.put(str3, Integer.valueOf(num != null ? num.intValue() : 0));
                    }
                    arrayList2.add(new k3b(pe6Var2, new ef6(ayc.h0(arrayList4), z3eVar.e(arrayList4, str2.length() == 0 ? map2 : null, t2eVar.a, new rh8(linkedHashMap, (byte) 1)), 0, str2.length() == 0 && t2eVar.b.size() >= t2eVar.c, 20)));
                    i2 = i4;
                    list = list3;
                }
                List list4 = list;
                if (list4.isEmpty()) {
                    z = false;
                } else {
                    Iterator it = list4.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            t2e t2eVar2 = (t2e) it.next();
                            if (t2eVar2.a == pe6.v && !t2eVar2.b.isEmpty()) {
                                z = true;
                            }
                        } else {
                            z = false;
                        }
                    }
                }
                n5g n5gVar5 = z3eVar.J;
                do {
                    value4 = n5gVar5.getValue();
                    p2eVar = (p2e) value4;
                    if (z || !p2eVar.C.c()) {
                        i = 0;
                        pe6VarB = p2eVar.C;
                    } else {
                        i = 0;
                        pe6VarB = p2eVar.C.b(false);
                    }
                    pe6Var = pe6VarB;
                    tdbVarL0 = ayc.l0(jk8.b0(arrayList2));
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        vl2.x0(arrayList5, ((t2e) it2.next()).a(str2));
                    }
                    HashSet hashSet = new HashSet();
                    arrayList = new ArrayList();
                    int size2 = arrayList5.size();
                    int i5 = i;
                    while (i5 < size2) {
                        Object obj4 = arrayList5.get(i5);
                        i5++;
                        if (hashSet.add(((ne6) obj4).a)) {
                            arrayList.add(obj4);
                        }
                    }
                } while (!n5gVar5.i(value4, p2e.a(p2eVar, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, tdbVarL0, ayc.h0(arrayList), null, null, null, null, null, null, pe6Var, z, null, 0, false, null, null, false, false, null, false, null, null, false, null, null, null, -1616904206, 16383)));
                break;
        }
        return woiVar;
    }
}
