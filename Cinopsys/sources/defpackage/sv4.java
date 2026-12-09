package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class sv4 {
    public static final sv4 a = new sv4();
    public static final z1d b = new z1d("\\p{M}+");
    public static final z1d c = new z1d("[^\\p{L}\\p{N}]+");
    public static final z1d d = new z1d("^(episode|ep|part|chapter)?\\d*$");

    public static boolean a(String str) {
        return str.length() < 4 || d.e(str);
    }

    public static String b(String str) {
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        StringBuilder sb = new StringBuilder();
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:152:0x036f  */
    /* JADX WARN: Code duplicated, block: B:155:0x0379  */
    /* JADX WARN: Code duplicated, block: B:159:0x0391  */
    /* JADX WARN: Code duplicated, block: B:160:0x0394  */
    /* JADX WARN: Code duplicated, block: B:165:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:169:0x03ab A[LOOP:14: B:167:0x03a5->B:169:0x03ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:213:0x03c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0387 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x039c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0373 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0373 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x012e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0138  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [mp4] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r20v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static ArrayList c(List list, List list2) {
        kt4 kt4Var;
        Iterator it;
        int i;
        kt4 kt4Var2;
        ?? r5;
        Iterator it2;
        Object obj;
        kt4 kt4Var3;
        Object obj2;
        ArrayList arrayList;
        long j;
        Long l;
        Iterator it3;
        list.getClass();
        list2.getClass();
        ArrayList arrayList2 = new ArrayList(rl2.t0(list, 10));
        Iterator it4 = list.iterator();
        while (true) {
            int i2 = 1;
            kt4Var = null;
            if (!it4.hasNext()) {
                break;
            }
            rm9 rm9Var = (rm9) it4.next();
            rm9Var.getClass();
            String str = rm9Var.e;
            int i3 = rm9Var.b;
            Integer num = rm9Var.a;
            if (num != null) {
                int iIntValue = num.intValue();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : list2) {
                    Integer num2 = ((kt4) obj3).e;
                    if (num2 != null && num2.intValue() == iIntValue) {
                        arrayList3.add(obj3);
                    }
                }
                j = 129600000;
                HashSet hashSet = new HashSet();
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList3.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj4 = arrayList3.get(i4);
                    i4++;
                    if (hashSet.add(((kt4) obj4).f)) {
                        arrayList4.add(obj4);
                    }
                }
                if (!arrayList4.isEmpty()) {
                    kt4Var = (kt4) ql2.l1(arrayList4);
                }
                arrayList2.add(kt4Var);
            } else {
                j = 129600000;
            }
            if (i3 >= 1 && (l = rm9Var.f) != null) {
                long jLongValue = l.longValue();
                ArrayList arrayList5 = new ArrayList();
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    Object next = it5.next();
                    kt4 kt4Var4 = (kt4) next;
                    Long l2 = kt4Var4.d;
                    String str2 = kt4Var4.c;
                    int i5 = kt4Var4.a;
                    if (l2 != null) {
                        long jAbs = Math.abs(l2.longValue() - jLongValue);
                        if (i5 < i2 || jAbs > j) {
                            it3 = it5;
                        } else if (d(str, str2)) {
                            it3 = it5;
                            arrayList5.add(next);
                        } else if (i3 != i5 || rm9Var.c != kt4Var4.b) {
                            it3 = it5;
                        } else if (jAbs <= 43200000 || a(b(str)) || a(b(str2))) {
                            it3 = it5;
                            arrayList5.add(next);
                        } else {
                            Set setE = e(str);
                            Set setE2 = e(str2);
                            if (setE.isEmpty() || setE2.isEmpty()) {
                                it3 = it5;
                            } else {
                                Set set = setE;
                                Set set2 = setE2;
                                double size2 = ql2.O0(set, set2).size();
                                Set setC1 = ql2.C1(set);
                                vl2.x0(setC1, set2);
                                it3 = it5;
                                if (size2 / ((double) setC1.size()) < 0.34d) {
                                }
                            }
                            arrayList5.add(next);
                        }
                    } else {
                        it3 = it5;
                    }
                    it5 = it3;
                    i2 = 1;
                }
                kt4Var = (kt4) ql2.l1(arrayList5);
            }
            arrayList2.add(kt4Var);
        }
        HashMap map = new HashMap();
        int i6 = 0;
        for (Object obj5 : list) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                bn1.b0();
                throw null;
            }
            rm9 rm9Var2 = (rm9) obj5;
            kt4 kt4Var5 = (kt4) arrayList2.get(i6);
            if (kt4Var5 != null) {
                Object obj6 = kt4Var5.f;
                Object linkedHashSet = map.get(obj6);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    map.put(obj6, linkedHashSet);
                }
                ((Set) linkedHashSet).add(new iji(rm9Var2.a, Integer.valueOf(rm9Var2.b), Integer.valueOf(rm9Var2.c)));
            }
            i6 = i7;
        }
        ArrayList arrayList6 = new ArrayList(rl2.t0(arrayList2, 10));
        int size3 = arrayList2.size();
        int i8 = 0;
        while (i8 < size3) {
            Object obj7 = arrayList2.get(i8);
            i8++;
            kt4 kt4Var6 = (kt4) obj7;
            if (kt4Var6 == null || ((Set) jk8.R(kt4Var6.f, map)).size() != 1) {
                kt4Var6 = null;
            }
            arrayList6.add(kt4Var6);
        }
        HashSet hashSet2 = new HashSet();
        int size4 = arrayList6.size();
        int i9 = 0;
        while (i9 < size4) {
            Object obj8 = arrayList6.get(i9);
            i9++;
            kt4 kt4Var7 = (kt4) obj8;
            if (kt4Var7 != null) {
                hashSet2.add(kt4Var7.f);
            }
        }
        ArrayList arrayList7 = new ArrayList(rl2.t0(list, 10));
        Iterator it6 = list.iterator();
        int i10 = 0;
        while (it6.hasNext()) {
            Object next2 = it6.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                ?? r20 = kt4Var;
                bn1.b0();
                throw r20;
            }
            rm9 rm9Var3 = (rm9) next2;
            Long l3 = rm9Var3.f;
            ?? P = mp4.q;
            if (l3 != null) {
                long jLongValue2 = l3.longValue();
                String str3 = rm9Var3.e;
                if (str3 == null) {
                    str3 = "";
                }
                List listM1 = xcg.m1(str3, new String[]{" / "}, 6);
                ArrayList arrayList8 = new ArrayList(rl2.t0(listM1, 10));
                Iterator it7 = listM1.iterator();
                while (it7.hasNext()) {
                    arrayList8.add(xcg.y1((String) it7.next()).toString());
                }
                ArrayList arrayList9 = new ArrayList();
                int size5 = arrayList8.size();
                int i12 = 0;
                while (true) {
                    kt4Var2 = kt4Var;
                    if (i12 >= size5) {
                        break;
                    }
                    Object obj9 = arrayList8.get(i12);
                    i12++;
                    if (((String) obj9).length() > 0) {
                        arrayList9.add(obj9);
                    }
                    kt4Var = kt4Var2;
                }
                if (rm9Var3.b < 1 || arrayList9.size() < 2) {
                    it = it6;
                    i = i11;
                } else {
                    ArrayList arrayList10 = new ArrayList(rl2.t0(arrayList9, 10));
                    int size6 = arrayList9.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size6) {
                            it = it6;
                            i = i11;
                            ArrayList arrayList11 = arrayList9;
                            HashSet hashSet3 = new HashSet();
                            ArrayList arrayList12 = new ArrayList();
                            int size7 = arrayList10.size();
                            int i14 = 0;
                            while (i14 < size7) {
                                Object obj10 = arrayList10.get(i14);
                                i14++;
                                if (hashSet3.add(((kt4) obj10).f)) {
                                    arrayList12.add(obj10);
                                }
                            }
                            r5 = arrayList10;
                            if (arrayList12.size() != arrayList11.size()) {
                                r5 = kt4Var2;
                            }
                            if (r5 != 0) {
                                break;
                            }
                            break;
                        }
                        Object obj11 = arrayList9.get(i13);
                        i13++;
                        String str4 = (String) obj11;
                        ArrayList arrayList13 = new ArrayList();
                        for (Object obj12 : list2) {
                            Iterator it8 = it6;
                            kt4 kt4Var8 = (kt4) obj12;
                            int i15 = i11;
                            Long l4 = kt4Var8.d;
                            if (l4 != null) {
                                long jAbs2 = Math.abs(l4.longValue() - jLongValue2);
                                arrayList = arrayList9;
                                if (kt4Var8.a >= 1 && jAbs2 <= 129600000 && d(str4, kt4Var8.c)) {
                                    arrayList13.add(obj12);
                                }
                            } else {
                                arrayList = arrayList9;
                            }
                            it6 = it8;
                            i11 = i15;
                            arrayList9 = arrayList;
                        }
                        it = it6;
                        i = i11;
                        ArrayList arrayList14 = arrayList9;
                        HashSet hashSet4 = new HashSet();
                        ArrayList arrayList15 = new ArrayList();
                        int size8 = arrayList13.size();
                        int i16 = 0;
                        while (i16 < size8) {
                            Object obj13 = arrayList13.get(i16);
                            i16++;
                            int i17 = size6;
                            if (hashSet4.add(((kt4) obj13).f)) {
                                arrayList15.add(obj13);
                            }
                            size6 = i17;
                        }
                        int i18 = size6;
                        kt4 kt4Var9 = (kt4) ql2.l1(arrayList15);
                        if (kt4Var9 != null) {
                            arrayList10.add(kt4Var9);
                            size6 = i18;
                            it6 = it;
                            i11 = i;
                            arrayList9 = arrayList14;
                        }
                    }
                    if (!r5.isEmpty()) {
                        for (kt4 kt4Var10 : r5) {
                            if (hashSet2.contains(kt4Var10.f)) {
                                obj = kt4Var10.f;
                                kt4Var3 = (kt4) arrayList6.get(i10);
                                if (kt4Var3 != null) {
                                    obj2 = kt4Var3.f;
                                } else {
                                    obj2 = kt4Var2;
                                }
                                if (!obj.equals(obj2)) {
                                    r5 = kt4Var2;
                                    break;
                                }
                            }
                        }
                    }
                    if (r5 != 0) {
                        P = r5;
                    }
                    it2 = P.iterator();
                    while (it2.hasNext()) {
                        hashSet2.add(((kt4) it2.next()).f);
                    }
                    if (P.isEmpty()) {
                        P = bn1.P(arrayList6.get(i10));
                    }
                    arrayList7.add(P);
                    kt4Var = kt4Var2;
                    it6 = it;
                    i10 = i;
                }
            } else {
                it = it6;
                i = i11;
                kt4Var2 = kt4Var;
            }
            r5 = P;
            if (!r5.isEmpty()) {
                while (r0.hasNext()) {
                    if (hashSet2.contains(kt4Var10.f)) {
                        obj = kt4Var10.f;
                        kt4Var3 = (kt4) arrayList6.get(i10);
                        if (kt4Var3 != null) {
                            obj2 = kt4Var3.f;
                        } else {
                            obj2 = kt4Var2;
                        }
                        if (!obj.equals(obj2)) {
                            r5 = kt4Var2;
                            break;
                        }
                    }
                }
            }
            if (r5 != 0) {
                P = r5;
            }
            it2 = P.iterator();
            while (it2.hasNext()) {
                hashSet2.add(((kt4) it2.next()).f);
            }
            if (P.isEmpty()) {
                P = bn1.P(arrayList6.get(i10));
            }
            arrayList7.add(P);
            kt4Var = kt4Var2;
            it6 = it;
            i10 = i;
        }
        return arrayList7;
    }

    public static boolean d(String str, String str2) {
        String strB = b(str);
        String strB2 = b(str2);
        if (!a(strB) && !a(strB2)) {
            if (strB.equals(strB2)) {
                return true;
            }
            if (strB.length() >= 8 && xcg.K0(strB2, strB, false)) {
                return true;
            }
            if (strB2.length() >= 8 && xcg.K0(strB, strB2, false)) {
                return true;
            }
        }
        return false;
    }

    public static Set e(String str) {
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strNormalize = Normalizer.normalize(lowerCase, Normalizer.Form.NFD);
        strNormalize.getClass();
        List listH = c.h(b.g(strNormalize, ""));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (((String) obj).length() > 2) {
                arrayList.add(obj);
            }
        }
        return ql2.D1(arrayList);
    }
}
