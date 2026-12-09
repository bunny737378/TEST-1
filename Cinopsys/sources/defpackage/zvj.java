package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zvj {
    public static final zvj a = new zvj();
    public static final z1d b = new z1d("[0-9a-f]{24}");
    public static final Set c;
    public static final Set d;
    public static final Set e;
    public static final z1d f;

    static {
        wh9 wh9Var = wh9.t;
        wh9 wh9Var2 = wh9.u;
        c = ze0.f1(new wh9[]{wh9Var, wh9Var2});
        wh9 wh9Var3 = wh9.v;
        wh9 wh9Var4 = wh9.w;
        d = ze0.f1(new wh9[]{wh9Var3, wh9Var4});
        e = ze0.f1(new wh9[]{wh9Var, wh9Var2, wh9Var3, wh9Var4, wh9.z});
        f = new z1d("(\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}:\\d{2})(\\.\\d+)?Z");
    }

    public static zbj a(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            vtg vtgVar = (vtg) obj;
            if (e.contains(vtgVar.c) && edg.J0(vtgVar.d) != null) {
                arrayList.add(obj);
            }
        }
        return c(new o6k(b(arrayList, wh9.t), b(arrayList, wh9.u), b(arrayList, wh9.v), b(arrayList, wh9.w), b(arrayList, wh9.z), (Boolean) null, 32), arrayList, ql2.e1(list, ql2.D1(arrayList)));
    }

    public static final ArrayList b(ArrayList arrayList, wh9 wh9Var) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((vtg) obj).c == wh9Var) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            arrayList3.add(new v6k(Long.valueOf(Long.parseLong(((vtg) obj2).d)), null, null, null, null, null, null, 254));
        }
        if (arrayList3.isEmpty()) {
            return null;
        }
        return arrayList3;
    }

    public static zbj c(o6k o6kVar, ArrayList arrayList, List list) {
        int i = 0;
        ArrayList arrayList2 = (ArrayList) ze0.M0(new List[]{o6kVar.a, o6kVar.b, o6kVar.c, o6kVar.d, o6kVar.e});
        boolean zIsEmpty = arrayList2.isEmpty();
        mp4 mp4Var = mp4.q;
        if (!zIsEmpty) {
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                if (!((List) obj).isEmpty()) {
                    return new zbj(o6kVar, arrayList, list, mp4Var);
                }
            }
        }
        return new zbj(o6kVar, mp4Var, ql2.f1(list, arrayList), mp4Var);
    }

    public static String d(vtg vtgVar) {
        Object acdVar;
        de6 de6Var;
        vtgVar.getClass();
        String str = vtgVar.n;
        if (str != null) {
            try {
                acdVar = de6.valueOf(str);
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            de6Var = (de6) acdVar;
        } else {
            de6Var = null;
        }
        wh9 wh9Var = vtgVar.c;
        if (wh9Var != wh9.t || de6Var != de6.t) {
            if (wh9Var != wh9.u) {
                return null;
            }
            if (de6Var != de6.v) {
                if (de6Var == de6.u) {
                    return "hold";
                }
                return null;
            }
        }
        return "dropped";
    }

    public static String e(int i, String str, String str2, ArrayList arrayList) {
        str.getClass();
        arrayList.getClass();
        str2.getClass();
        String strR0 = ql2.R0(ql2.m1(arrayList), ",", null, null, null, 62);
        StringBuilder sbN = b3.n("v1|", i, str, "|", "|");
        sbN.append(strR0);
        sbN.append("|");
        sbN.append(str2);
        return wj7.X(edg.v0(sbN.toString()));
    }

    public static boolean f(vtg vtgVar) {
        return (vtgVar.c != wh9.w || edg.J0(vtgVar.d) == null || vtgVar.e == null || vtgVar.f == null) ? false : true;
    }

    public static boolean g(String str) {
        return str != null && b.e(str);
    }

    public static boolean h(vtg vtgVar) {
        wh9 wh9Var = vtgVar.c;
        rmg rmgVar = vtgVar.b;
        if (rmgVar == rmg.u && e77.i(vtgVar.j, "unknown")) {
            if (wh9Var == wh9.t) {
                return true;
            }
            if (wh9Var == wh9.w && vtgVar.r) {
                return true;
            }
        }
        return (rmgVar == rmg.L || rmgVar == rmg.M || rmgVar == rmg.N) && d.contains(wh9Var);
    }

    public static boolean i(vtg vtgVar) {
        boolean zF;
        vtgVar.getClass();
        if (vtgVar.b == rmg.w && g(vtgVar.g) && r(vtgVar.j) != null) {
            if (vtgVar.c == wh9.t) {
                zF = edg.J0(vtgVar.d) != null;
            } else {
                zF = f(vtgVar);
            }
            if (zF) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(s6k s6kVar, vtg vtgVar) {
        s6kVar.getClass();
        Long l = s6kVar.c;
        String str = s6kVar.a;
        Integer num = s6kVar.e;
        Integer num2 = s6kVar.d;
        Long l2 = s6kVar.b;
        vtgVar.getClass();
        Integer num3 = vtgVar.e;
        wh9 wh9Var = vtgVar.c;
        Long lJ0 = edg.J0(vtgVar.d);
        if (lJ0 == null) {
            return false;
        }
        long jLongValue = lJ0.longValue();
        rmg rmgVar = vtgVar.b;
        String str2 = "seasons";
        if (rmgVar != rmg.U && rmgVar != rmg.V) {
            boolean z = wh9Var == wh9.v;
            int iOrdinal = wh9Var.ordinal();
            if (iOrdinal == 2 || iOrdinal == 3) {
                if (e77.i(str, z ? "episodes" : "seasons")) {
                    return false;
                }
                if (l == null) {
                    if (l2 == null || l2.longValue() != jLongValue) {
                        return false;
                    }
                } else if (l.longValue() != jLongValue) {
                    return false;
                }
                if (num2 != null && !num2.equals(num3)) {
                    return false;
                }
                if (num != null) {
                    if (!z) {
                        num3 = vtgVar.f;
                    }
                    if (!num.equals(num3)) {
                        return false;
                    }
                }
            } else if (l2 == null || l2.longValue() != jLongValue || num2 != null || num != null) {
                return false;
            }
        } else {
            if (l2 == null || l2.longValue() != jLongValue) {
                return false;
            }
            int iOrdinal2 = wh9Var.ordinal();
            if (iOrdinal2 == 0) {
                str2 = "movies";
            } else if (iOrdinal2 == 1) {
                str2 = "shows";
            } else if (iOrdinal2 != 2) {
                if (iOrdinal2 != 3) {
                    str2 = iOrdinal2 != 6 ? null : "people";
                } else {
                    str2 = "episodes";
                }
            }
            if (!e77.i(str, str2)) {
                return false;
            }
        }
        return true;
    }

    public static zbj k(List list, boolean z, gt5 gt5Var) {
        String str;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            vtg vtgVar = (vtg) obj;
            if (z || ((str = vtgVar.o) != null && !xcg.X0(str))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (l(gt5Var, (vtg) obj2) != null) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj3 = arrayList.get(i);
            i++;
            vtg vtgVar2 = (vtg) obj3;
            if (d.contains(vtgVar2.c) && l(gt5Var, vtgVar2) == null) {
                arrayList3.add(obj3);
            }
        }
        zbj zbjVarC = c(new o6k(m(arrayList2, z, gt5Var, wh9.t), m(arrayList2, z, gt5Var, wh9.u), m(arrayList2, z, gt5Var, wh9.v), m(arrayList2, z, gt5Var, wh9.w), m(arrayList2, z, gt5Var, wh9.z), (Boolean) null, 32), arrayList2, ql2.e1(ql2.e1(list, ql2.D1(arrayList2)), ql2.D1(arrayList3)));
        o6k o6kVar = zbjVarC.a;
        List list2 = zbjVarC.b;
        List list3 = zbjVarC.c;
        o6kVar.getClass();
        list2.getClass();
        list3.getClass();
        return new zbj(o6kVar, list2, list3, arrayList3);
    }

    public static final Long l(gt5 gt5Var, vtg vtgVar) {
        return d.contains(vtgVar.c) ? (Long) gt5Var.j(vtgVar) : edg.J0(vtgVar.d);
    }

    public static final ArrayList m(ArrayList arrayList, boolean z, gt5 gt5Var, wh9 wh9Var) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((vtg) obj).c == wh9Var) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        int size2 = arrayList2.size();
        while (true) {
            if (i >= size2) {
                break;
            }
            Object obj2 = arrayList2.get(i);
            i++;
            vtg vtgVar = (vtg) obj2;
            arrayList3.add(new v6k(l(gt5Var, vtgVar), null, null, null, null, z ? null : vtgVar.o, null, 190));
        }
        if (arrayList3.isEmpty()) {
            return null;
        }
        return arrayList3;
    }

    public static zbj n(List list) {
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            if (i((vtg) obj)) {
                arrayListW.add(obj);
            }
        }
        ArrayList arrayList = new ArrayList();
        int size = arrayListW.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayListW.get(i2);
            i2++;
            if (((vtg) obj2).c == wh9.t) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList.get(i3);
            i3++;
            vtg vtgVar = (vtg) obj3;
            arrayList2.add(new v6k(Long.valueOf(Long.parseLong(vtgVar.d)), "watched", r(vtgVar.j), null, null, null, null, 248));
        }
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayListW.size();
        while (i < size3) {
            Object obj4 = arrayListW.get(i);
            i++;
            if (((vtg) obj4).c == wh9.w) {
                arrayList3.add(obj4);
            }
        }
        ArrayList arrayListS = s(arrayList3, new r8g((byte) 25));
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        return c(new o6k(arrayList2, arrayListS, (ArrayList) null, (ArrayList) null, (ArrayList) null, (Boolean) null, 60), arrayListW, ql2.e1(list, ql2.D1(arrayListW)));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x0174  */
    public static zbj o(List list, boolean z) {
        double d2;
        int i;
        Double d3;
        String str;
        Double dP0;
        Double d4;
        String str2;
        Double dP1;
        Double dP2;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            d2 = 10.0d;
            Double d5 = null;
            i = 0;
            zF = false;
            boolean zF = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            vtg vtgVar = (vtg) next;
            if (edg.J0(vtgVar.d) != null) {
                int iOrdinal = vtgVar.c.ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    zF = true;
                } else if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        zF = f(vtgVar);
                    }
                } else if (vtgVar.e != null) {
                    zF = true;
                }
                if (zF) {
                    if (!z) {
                        String str3 = vtgVar.g;
                        if (str3 != null && (dP2 = ddg.p0(str3)) != null) {
                            double dDoubleValue = dP2.doubleValue();
                            if (dDoubleValue >= 1.0d && dDoubleValue <= 10.0d) {
                                d5 = dP2;
                            }
                        }
                        if (d5 != null) {
                        }
                    }
                    arrayList.add(next);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            wh9 wh9Var = ((vtg) obj).c;
            if (wh9Var == wh9.v || wh9Var == wh9.w) {
                arrayList2.add(obj);
            }
        }
        Iterable iterableS = s(arrayList2, new kri(z));
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (((vtg) obj2).c == wh9.u) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
        int size3 = arrayList3.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList3.get(i4);
            i4++;
            vtg vtgVar2 = (vtg) obj3;
            double d6 = d2;
            Long lValueOf = Long.valueOf(Long.parseLong(vtgVar2.d));
            if (z || (str2 = vtgVar2.g) == null || (dP1 = ddg.p0(str2)) == null) {
                d4 = null;
            } else {
                double dDoubleValue2 = dP1.doubleValue();
                if (dDoubleValue2 < 1.0d || dDoubleValue2 > d6) {
                    d4 = null;
                } else {
                    d4 = dP1;
                }
            }
            arrayList4.add(new v6k(lValueOf, null, null, d4, z ? null : vtgVar2.h, null, null, 206));
            d2 = d6;
        }
        double d7 = d2;
        if (iterableS == null) {
            iterableS = mp4.q;
        }
        ArrayList arrayListF1 = ql2.f1(arrayList4, iterableS);
        ArrayList arrayList5 = new ArrayList();
        int size4 = arrayList.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj4 = arrayList.get(i5);
            i5++;
            if (((vtg) obj4).c == wh9.t) {
                arrayList5.add(obj4);
            }
        }
        ArrayList arrayList6 = new ArrayList(rl2.t0(arrayList5, 10));
        int size5 = arrayList5.size();
        while (i < size5) {
            Object obj5 = arrayList5.get(i);
            i++;
            vtg vtgVar3 = (vtg) obj5;
            Long lValueOf2 = Long.valueOf(Long.parseLong(vtgVar3.d));
            if (z || (str = vtgVar3.g) == null || (dP0 = ddg.p0(str)) == null) {
                d3 = null;
            } else {
                double dDoubleValue3 = dP0.doubleValue();
                if (dDoubleValue3 < 1.0d || dDoubleValue3 > d7) {
                    d3 = null;
                } else {
                    d3 = dP0;
                }
            }
            arrayList6.add(new v6k(lValueOf2, null, null, d3, z ? null : vtgVar3.h, null, null, 206));
        }
        return c(new o6k(arrayList6.isEmpty() ? null : arrayList6, arrayListF1.isEmpty() ? null : arrayListF1, (ArrayList) null, (ArrayList) null, (ArrayList) null, (Boolean) null, 60), arrayList, ql2.e1(list, ql2.D1(arrayList)));
    }

    public static zbj p(gt5 gt5Var, List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            vtg vtgVar = (vtg) obj;
            if (c.contains(vtgVar.c) && edg.J0(vtgVar.d) != null && gt5Var.j(vtgVar) != null) {
                arrayList.add(obj);
            }
        }
        return c(new o6k(q(arrayList, gt5Var, wh9.t), q(arrayList, gt5Var, wh9.u), (ArrayList) null, (ArrayList) null, (ArrayList) null, (Boolean) null, 60), arrayList, ql2.e1(list, ql2.D1(arrayList)));
    }

    public static final ArrayList q(ArrayList arrayList, gt5 gt5Var, wh9 wh9Var) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((vtg) obj).c == wh9Var) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            vtg vtgVar = (vtg) obj2;
            arrayList3.add(new v6k(Long.valueOf(Long.parseLong(vtgVar.d)), (String) gt5Var.j(vtgVar), null, null, null, null, null, 252));
        }
        if (arrayList3.isEmpty()) {
            return null;
        }
        return arrayList3;
    }

    public static String r(String str) {
        ol8 ol8VarD;
        if (str != null) {
            if (str.equals("unknown")) {
                str = null;
            }
            if (str != null && (ol8VarD = f.d(str)) != null) {
                return ((ml8) ol8VarD.a()).get(1) + ".000Z";
            }
        }
        return null;
    }

    public static ArrayList s(ArrayList arrayList, ut5 ut5Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            vtg vtgVar = (vtg) obj;
            Integer num = vtgVar.e;
            int iIntValue = num != null ? num.intValue() : 0;
            Long lValueOf = Long.valueOf(Long.parseLong(vtgVar.d));
            Object linkedHashMap2 = linkedHashMap.get(lValueOf);
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                linkedHashMap.put(lValueOf, linkedHashMap2);
            }
            Map map = (Map) linkedHashMap2;
            k3b k3bVar = new k3b(Integer.valueOf(iIntValue), Boolean.valueOf(vtgVar.c == wh9.w));
            Object yvjVar = map.get(k3bVar);
            if (yvjVar == null) {
                yvjVar = new yvj(iIntValue);
                map.put(k3bVar, yvjVar);
            }
            ut5Var.p(vtgVar, (yvj) yvjVar);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            LinkedHashMap linkedHashMap3 = (LinkedHashMap) entry.getValue();
            Long lValueOf2 = Long.valueOf(jLongValue);
            Collection collectionValues = linkedHashMap3.values();
            collectionValues.getClass();
            Collection<yvj> collection = collectionValues;
            ArrayList arrayList3 = new ArrayList(rl2.t0(collection, 10));
            for (yvj yvjVar2 : collection) {
                int i2 = yvjVar2.a;
                String str = yvjVar2.b;
                Double d2 = yvjVar2.c;
                String str2 = yvjVar2.d;
                ArrayList arrayList4 = yvjVar2.e;
                arrayList3.add(new c7k(i2, str, d2, str2, arrayList4.isEmpty() ? null : arrayList4));
            }
            arrayList2.add(new v6k(lValueOf2, null, null, null, null, null, arrayList3, 126));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }
}
