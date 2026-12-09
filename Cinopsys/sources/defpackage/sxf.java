package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class sxf {
    public static final sxf a = new sxf();

    public static List a(String str, String str2, String str3, boolean z) {
        bjb.z(str, str2, str3);
        rwf rwfVarA = kwf.a(str, str2, str3);
        if (rwfVarA == null) {
            return bn1.O(new ovf(c(str)), new ovf(str2));
        }
        Integer num = rwfVarA.j;
        ArrayList arrayList = s6e.D(rwfVarA).a;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof jxf) {
                arrayList2.add(obj);
            }
        }
        int iQ = kk8.Q(rl2.t0(arrayList2, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            linkedHashMap.put(((jxf) obj2).a, obj2);
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new ovf(c(rwfVarA.a.q)));
        arrayList3.add(new nvf(rwfVarA.b));
        String strB = b(linkedHashMap, bxf.q);
        if (strB != null) {
            arrayList3.add(new ovf(strB));
        }
        String strD = d(rwfVarA.e, rwfVarA.f);
        if (strD != null) {
            arrayList3.add(new ovf(strD));
        }
        String strD2 = d(rwfVarA.g, rwfVarA.h);
        if (strD2 != null) {
            arrayList3.add(new pvf(strD2));
        }
        Integer num2 = rwfVarA.i;
        if (num2 != null || num != null) {
            arrayList3.add(new ovf(bjb.i(num2 != null ? num2.intValue() : 0, num != null ? num.intValue() : 100, "Trakt ", "–")));
        }
        Double d = rwfVarA.k;
        if (d != null) {
            arrayList3.add(new ovf("IMDB " + d + "+"));
        }
        String strB2 = b(linkedHashMap, bxf.w);
        if (strB2 != null) {
            arrayList3.add(new ovf(strB2));
        }
        String strB3 = b(linkedHashMap, bxf.x);
        if (strB3 != null) {
            arrayList3.add(new ovf(strB3));
        }
        String strB4 = b(linkedHashMap, bxf.y);
        if (strB4 != null) {
            arrayList3.add(new ovf(strB4));
        }
        String strB5 = b(linkedHashMap, bxf.z);
        if (strB5 != null) {
            arrayList3.add(new ovf(strB5));
        }
        if (rwfVarA.q) {
            arrayList3.add(lvf.a);
        }
        if (rwfVarA.r) {
            arrayList3.add(mvf.a);
        }
        if (z) {
            for (Map.Entry entry : rwfVarA.s.q.entrySet()) {
                String str4 = (String) entry.getKey();
                Object obj3 = (wa7) entry.getValue();
                obj3.getClass();
                arrayList3.add(new ovf(cg5.m(str4, ": ", obj3 instanceof ja7 ? ql2.R0((Iterable) obj3, ",", null, null, new n6f((byte) 22), 30) : obj3 instanceof zb7 ? ((zb7) obj3).d() : obj3.toString())));
            }
        }
        return arrayList3;
    }

    public static final String b(LinkedHashMap linkedHashMap, bxf bxfVar) {
        jxf jxfVar = (jxf) linkedHashMap.get(bxfVar);
        if (jxfVar != null) {
            return ql2.R0(jxfVar.b, ", ", null, null, new n6f((byte) 21), 30);
        }
        return null;
    }

    public static String c(String str) {
        str.getClass();
        return ql2.R0(xcg.l1(str, new char[]{'-', '_', ' '}, 6), " ", null, null, new n6f((byte) 23), 30);
    }

    public static String d(Integer num, Integer num2) {
        if (num == null) {
            if (num2 == null) {
                return null;
            }
            return "≤" + num2;
        }
        if (num2 == null) {
            return num + "+";
        }
        return num + "–" + num2;
    }
}
