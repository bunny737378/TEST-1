package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class wj1 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ List x;
    public /* synthetic */ List y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wj1(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 3;
        List list = (List) obj;
        List list2 = (List) obj2;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                wj1 wj1Var = new wj1(b2, ja3Var, (byte) 0);
                wj1Var.x = list;
                wj1Var.y = list2;
                return wj1Var.x(woiVar);
            case 1:
                wj1 wj1Var2 = new wj1(b2, ja3Var, (byte) 1);
                wj1Var2.x = list;
                wj1Var2.y = list2;
                return wj1Var2.x(woiVar);
            case 2:
                wj1 wj1Var3 = new wj1(b2, ja3Var, (byte) 2);
                wj1Var3.x = list;
                wj1Var3.y = list2;
                return wj1Var3.x(woiVar);
            case 3:
                wj1 wj1Var4 = new wj1(b2, ja3Var, b2);
                wj1Var4.x = list;
                wj1Var4.y = list2;
                return wj1Var4.x(woiVar);
            case 4:
                wj1 wj1Var5 = new wj1(b2, ja3Var, (byte) 4);
                wj1Var5.x = list;
                wj1Var5.y = list2;
                return wj1Var5.x(woiVar);
            default:
                wj1 wj1Var6 = new wj1(b2, ja3Var, (byte) 5);
                wj1Var6.x = list;
                wj1Var6.y = list2;
                return wj1Var6.x(woiVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01dc  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object acdVar;
        switch (this.w) {
            case 0:
                List list = this.x;
                List list2 = this.y;
                d26.N(obj);
                return new vj1(ayc.k0(list), ayc.k0(list2), true);
            case 1:
                List list3 = this.x;
                List list4 = this.y;
                d26.N(obj);
                if (list4.isEmpty()) {
                    return list3;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list3) {
                    if (!list4.contains(((n0a) obj2).b)) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            case 2:
                List list5 = this.x;
                List list6 = this.y;
                d26.N(obj);
                return new k3b(list5, list6);
            case 3:
                List<fu9> list7 = this.x;
                List<apb> list8 = this.y;
                d26.N(obj);
                int iQ = kk8.Q(rl2.t0(list8, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                for (apb apbVar : list8) {
                    linkedHashMap.put(apbVar.a, new Double(apbVar.b));
                }
                int iQ2 = kk8.Q(rl2.t0(list7, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ2 >= 16 ? iQ2 : 16);
                for (fu9 fu9Var : list7) {
                    String str = fu9Var.a;
                    Double d = (Double) linkedHashMap.get(str);
                    linkedHashMap2.put(str, new Double(d != null ? d.doubleValue() : fu9Var.b));
                }
                return linkedHashMap2;
            case 4:
                List<cse> list9 = this.x;
                List<apb> list10 = this.y;
                d26.N(obj);
                int iQ3 = kk8.Q(rl2.t0(list10, 10));
                if (iQ3 < 16) {
                    iQ3 = 16;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iQ3);
                for (apb apbVar2 : list10) {
                    linkedHashMap3.put(apbVar2.a, new Double(apbVar2.b));
                }
                int iQ4 = kk8.Q(rl2.t0(list9, 10));
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(iQ4 >= 16 ? iQ4 : 16);
                for (cse cseVar : list9) {
                    String str2 = cseVar.a;
                    Double d2 = (Double) linkedHashMap3.get(str2);
                    linkedHashMap4.put(str2, new Double(d2 != null ? d2.doubleValue() : cseVar.b));
                }
                return linkedHashMap4;
            default:
                List<gn3> list11 = this.x;
                List list12 = this.y;
                d26.N(obj);
                gu3 gu3Var = gu3.a;
                ea8 ea8VarN = gu3.N();
                list11.getClass();
                list12.getClass();
                eu3.Companion.getClass();
                zt3 zt3Var = eu3.a;
                ea8 ea8VarZ = tl8.z(ea8VarN, 6, zt3Var);
                ea8 ea8VarZ2 = tl8.z(ea8VarN, 13, zt3Var);
                ArrayList arrayList2 = new ArrayList();
                for (gn3 gn3Var : list11) {
                    try {
                        acdVar = ca8.b(ea8.Companion, gn3Var.a);
                    } catch (Throwable th) {
                        acdVar = new acd(th);
                    }
                    if (acdVar instanceof acd) {
                        acdVar = null;
                    }
                    ea8 ea8Var = (ea8) acdVar;
                    k3b k3bVar = ea8Var != null ? new k3b(ea8Var, gn3Var) : null;
                    if (k3bVar != null) {
                        arrayList2.add(k3bVar);
                    }
                    break;
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList2.get(i);
                    i++;
                    ea8 ea8Var2 = (ea8) ((k3b) obj3).q;
                    if (ea8Var2.compareTo(ea8VarZ) >= 0 && ea8Var2.compareTo(ea8VarN) <= 0) {
                        arrayList3.add(obj3);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj4 = arrayList2.get(i2);
                    i2++;
                    ea8 ea8Var3 = (ea8) ((k3b) obj4).q;
                    if (ea8Var3.compareTo(ea8VarZ2) >= 0 && ea8Var3.compareTo(ea8VarZ) < 0) {
                        arrayList4.add(obj4);
                    }
                }
                long jF = p7b.F(arrayList3) + p7b.G(arrayList3);
                long jF2 = p7b.F(arrayList4) + p7b.G(arrayList4);
                long j = jF / 7;
                long j2 = jF2 / 7;
                ea8 ea8Var4 = ea8VarZ;
                int iQ5 = ul8.Q((jF / 6720.0d) * 100.0d);
                int iQ6 = ul8.Q((jF2 / 6720.0d) * 100.0d);
                int iQ7 = kk8.Q(rl2.t0(arrayList3, 10));
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(iQ7 >= 16 ? iQ7 : 16);
                int size3 = arrayList3.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj5 = arrayList3.get(i3);
                    i3++;
                    k3b k3bVar2 = (k3b) obj5;
                    ea8 ea8Var5 = (ea8) k3bVar2.q;
                    gn3 gn3Var2 = (gn3) k3bVar2.t;
                    linkedHashMap5.put(ea8Var5, Long.valueOf(((long) gn3Var2.b) + ((long) gn3Var2.c)));
                    arrayList3 = arrayList3;
                    arrayList4 = arrayList4;
                }
                ArrayList arrayList5 = arrayList3;
                ArrayList arrayList6 = arrayList4;
                u47 u47Var = new u47(0, 6, 1);
                ArrayList arrayList7 = new ArrayList(rl2.t0(u47Var, 10));
                Iterator it = u47Var.iterator();
                while (true) {
                    t47 t47Var = (t47) it;
                    if (!t47Var.u) {
                        ea8 ea8Var6 = ea8Var4;
                        List list13 = list12;
                        int i4 = iQ6;
                        ws4 ws4Var = rab.v;
                        ArrayList arrayList8 = new ArrayList(rl2.t0(ws4Var, 10));
                        Iterator it2 = ws4Var.iterator();
                        while (it2.hasNext()) {
                            rab rabVar = (rab) it2.next();
                            ArrayList arrayList9 = new ArrayList();
                            for (Object obj6 : list13) {
                                int i5 = ((gl6) obj6).a;
                                ArrayList arrayList10 = arrayList7;
                                byte b = rabVar.q;
                                Iterator it3 = it2;
                                byte b2 = rabVar.t;
                                if (b <= b2) {
                                    if (i5 <= b2 && b <= i5) {
                                        arrayList9.add(obj6);
                                    }
                                } else if (i5 >= b || i5 <= b2) {
                                    arrayList9.add(obj6);
                                }
                                arrayList7 = arrayList10;
                                it2 = it3;
                            }
                            ArrayList arrayList11 = arrayList7;
                            Iterator it4 = it2;
                            int size4 = arrayList9.size();
                            int i6 = 0;
                            int i7 = 0;
                            while (i7 < size4) {
                                Object obj7 = arrayList9.get(i7);
                                i7++;
                                i6 += ((gl6) obj7).b;
                            }
                            int size5 = arrayList9.size();
                            int i8 = 0;
                            int i9 = 0;
                            while (i9 < size5) {
                                Object obj8 = arrayList9.get(i9);
                                i9++;
                                i8 += ((gl6) obj8).c;
                            }
                            arrayList8.add(new sab(rabVar, i6, i8, i6 - i8));
                            arrayList7 = arrayList11;
                            it2 = it4;
                        }
                        return new jpd(ea8Var6, new kpd(jF, jF - jF2, j, j - j2, p7b.F(arrayList5), p7b.F(arrayList5) - p7b.F(arrayList6), p7b.G(arrayList5), p7b.G(arrayList5) - p7b.G(arrayList6), iQ5, iQ5 - i4), ayc.h0(arrayList7), ayc.h0(arrayList8));
                    }
                    int iNextInt = t47Var.nextInt();
                    eu3.Companion.getClass();
                    ea8 ea8Var7 = ea8Var4;
                    ea8 ea8VarI = tl8.I(ea8Var7, iNextInt, eu3.a);
                    Long l = (Long) linkedHashMap5.get(ea8VarI);
                    long jLongValue = l != null ? l.longValue() : 0L;
                    List list14 = list12;
                    int i10 = iQ6;
                    arrayList7.add(new hn3(ea8VarI, jLongValue));
                    iQ6 = i10;
                    ea8Var4 = ea8Var7;
                    list12 = list14;
                }
                break;
        }
    }
}
