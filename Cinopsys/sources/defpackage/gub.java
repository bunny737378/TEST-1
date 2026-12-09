package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gub {
    public static final Map a = jk8.S(new k3b(10, 80), new k3b(9, 70), new k3b(8, 50));
    public static final z1d b = new z1d("(https?://image\\.tmdb\\.org/t/p/)(w\\d+|original)(/)");

    /* JADX WARN: Code duplicated, block: B:21:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(j6h j6hVar, mv0 mv0Var, ja3 ja3Var) {
        fub fubVar;
        if (ja3Var instanceof fub) {
            fubVar = (fub) ja3Var;
            int i = fubVar.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                fubVar.w = i - Integer.MIN_VALUE;
            } else {
                fubVar = new fub(ja3Var);
            }
        } else {
            fubVar = new fub(ja3Var);
        }
        Object objA = fubVar.v;
        int i2 = fubVar.w;
        String str = null;
        if (i2 == 0) {
            d26.N(objA);
            Integer num = mv0Var.c;
            if (num != null) {
                int iIntValue = num.intValue();
                boolean zE0 = edg.E0(mv0Var.a, "movie:", false);
                fubVar.w = 1;
                objA = j6hVar.a(iIntValue, zE0, fubVar);
                Object obj = jc3.q;
                if (objA == obj) {
                    return obj;
                }
            }
            if (str == null) {
                return "";
            }
            return str;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objA);
        str = (String) objA;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final String b(tdb tdbVar, mv0 mv0Var) {
        tdbVar.getClass();
        String str = mv0Var.b;
        Integer num = mv0Var.c;
        byte b2 = 6;
        z1d z1dVar = b;
        String str2 = "w1280";
        if (num == null) {
            str.getClass();
            return z1dVar.f(str, new bj9(str2, b2));
        }
        String str3 = (String) tdbVar.get(mv0Var.a);
        if (str3 == null) {
            return null;
        }
        if (str3.length() != 0) {
            return str3;
        }
        str.getClass();
        return z1dVar.f(str, new bj9(str2, b2));
    }

    public static final long c(String str) {
        str.getClass();
        long j = 2166136261L;
        for (byte b2 : edg.v0(str)) {
            j = ((j ^ (((long) b2) & 255)) * 16777619) & 4294967295L;
        }
        return j;
    }

    public static final mv0 d(String str, List list) {
        list.getClass();
        str.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str2 = ((lv0) obj).b;
            if (str2 != null && !xcg.X0(str2)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            nv0 nv0Var = ((lv0) obj2).c;
            if (nv0Var != nv0.v && nv0Var != nv0.w) {
                arrayList2.add(obj2);
            }
        }
        if (!arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj3 = arrayList2.get(i2);
                i2++;
                if (e((lv0) obj3) > 0) {
                    arrayList = arrayList2;
                    break;
                }
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj4 = arrayList.get(i3);
            i3++;
            String str3 = ((lv0) obj4).a;
            Object objU = linkedHashMap.get(str3);
            if (objU == null) {
                objU = cg5.u(str3, linkedHashMap);
            }
            ((List) objU).add(obj4);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(linkedHashMap.size()));
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            Integer num = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String str4 = (String) entry.getKey();
            List list2 = (List) entry.getValue();
            Iterator it2 = list2.iterator();
            int iE = 0;
            while (it2.hasNext()) {
                iE += e((lv0) it2.next());
            }
            Integer numValueOf = Integer.valueOf(iE);
            String str5 = ((lv0) ql2.K0(list2)).b;
            str5.getClass();
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                Integer num2 = ((lv0) it3.next()).f;
                if (num2 != null) {
                    num = num2;
                    break;
                }
            }
            linkedHashMap2.put(key, new k3b(numValueOf, new mv0(num, str4, str5)));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (((Number) ((k3b) entry2.getValue()).q).intValue() > 0) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        if (linkedHashMap3.isEmpty()) {
            return null;
        }
        List listN1 = ql2.n1(linkedHashMap3.entrySet(), new s7(new c49((byte) 16), (byte) 19));
        int iIntValue = ((Number) ((k3b) ((Map.Entry) ql2.K0(listN1)).getValue()).q).intValue();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj5 : listN1) {
            if (((Number) ((k3b) ((Map.Entry) obj5).getValue()).q).intValue() * 100 >= iIntValue * 90) {
                arrayList3.add(obj5);
            }
        }
        return (mv0) ((k3b) ((Map.Entry) arrayList3.get((int) (c(str) % ((long) arrayList3.size())))).getValue()).t;
    }

    public static final int e(lv0 lv0Var) {
        nv0 nv0Var = lv0Var.c;
        int i = lv0Var.d;
        int iOrdinal = nv0Var.ordinal();
        if (iOrdinal == 0) {
            if (i > 20) {
                i = 20;
            }
            return 100 - (i << 1);
        }
        if (iOrdinal == 1) {
            Integer num = (Integer) a.get(lv0Var.e);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        if (iOrdinal == 2) {
            if (i < 10) {
                return 40 - (i << 1);
            }
            return 0;
        }
        if (iOrdinal != 3) {
            if (iOrdinal == 4) {
                return 10;
            }
            qp3.c();
            return 0;
        }
        int i2 = 30 - (i << 1);
        if (i2 < 0) {
            return 0;
        }
        return i2;
    }
}
