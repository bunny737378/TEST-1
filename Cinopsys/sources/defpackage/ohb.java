package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ohb {
    public static final List a = bn1.O("self", "himself", "herself", "themselves", "él mismo", "ella misma", "si mismo", "lui-même", "elle-même", "sich selbst", "se stesso", "se stessa", "zelf", "zichzelf");
    public static final z1d b = new z1d("\\s+");
    public static final List c = bn1.O("- guest", "- presenter", "- cameo", "- interviewee", "(archive footage)");

    public static mhb a(ArrayList arrayList, int i, long j, long j2, Integer num, wva wvaVar) {
        Object next;
        Long l;
        long jMax = Math.max(j2, j - 7);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int i4 = ((ihb) obj).a;
            if (i4 > 0) {
                if (i4 > (num != null ? num.intValue() : 0)) {
                    arrayList2.add(obj);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList2.get(i5);
            i5++;
            Integer num2 = ((ihb) obj2).c;
            int iIntValue = num2 != null ? num2.intValue() : 0;
            if (iIntValue <= 0 || (i << 1) >= iIntValue) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        int i6 = 0;
        while (true) {
            next = null;
            if (i6 >= size3) {
                break;
            }
            Object obj3 = arrayList3.get(i6);
            i6++;
            ihb ihbVar = (ihb) obj3;
            String str = ihbVar.b;
            if (str != null) {
                if (xcg.X0(str)) {
                    str = null;
                }
                if (str != null && (l = (Long) wvaVar.j(str)) != null) {
                    next = new iji(Integer.valueOf(ihbVar.a), str, l);
                }
            }
            if (next != null) {
                arrayList4.add(next);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size4 = arrayList4.size();
        int i7 = 0;
        while (i7 < size4) {
            Object obj4 = arrayList4.get(i7);
            i7++;
            long jLongValue = ((Number) ((iji) obj4).u).longValue();
            if (jMax <= jLongValue && jLongValue <= j) {
                arrayList5.add(obj4);
            }
        }
        Iterator it = arrayList5.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iIntValue2 = ((Number) ((iji) next).q).intValue();
                do {
                    Object next2 = it.next();
                    int iIntValue3 = ((Number) ((iji) next2).q).intValue();
                    if (iIntValue2 < iIntValue3) {
                        next = next2;
                        iIntValue2 = iIntValue3;
                    }
                } while (it.hasNext());
            }
        }
        iji ijiVar = (iji) next;
        if (ijiVar != null) {
            return new jhb(new nhb(((Number) ijiVar.q).intValue(), (String) ijiVar.t));
        }
        if (!arrayList4.isEmpty()) {
            int size5 = arrayList4.size();
            while (i2 < size5) {
                Object obj5 = arrayList4.get(i2);
                i2++;
                if (((Number) ((iji) obj5).u).longValue() > j) {
                    return lhb.a;
                }
            }
        }
        return khb.a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x002f  */
    public static hhb b(String str, String str2, String str3, boolean z) {
        if (str3 == null || xcg.X0(str3)) {
            str3 = null;
        }
        if (str2 == null || xcg.X0(str2)) {
            str2 = null;
        }
        boolean z2 = (z || str3 == null || (str2 != null && str3.compareTo(str2) <= 0)) ? false : true;
        if (str != null) {
            if (xcg.X0(str)) {
                str = null;
            }
            if (str != null) {
                str3 = str;
            } else if (!z2) {
                str3 = str2;
            }
        } else if (!z2 && str2 != null) {
            str3 = str2;
        }
        return new hhb(str3, z2);
    }

    public static List c(final int i, List list, long j, final long j2, HashSet hashSet, final wva wvaVar, boolean z) {
        list.getClass();
        hashSet.getClass();
        final long jMax = Math.max(j, j2 - 7);
        return d9e.Z(new fd5(new td4(d9e.W(new fd5(new df0(list, (byte) 1), false, new q21((byte) 6, z)), new gt5() { // from class: ghb
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                Long l;
                seb sebVar = (seb) obj;
                sebVar.getClass();
                String str = sebVar.d;
                if (str != null) {
                    String str2 = !xcg.X0(str) ? str : null;
                    if (str2 != null && (l = (Long) wvaVar.j(str2)) != null) {
                        long jLongValue = l.longValue();
                        if (jLongValue <= j2 && jLongValue >= jMax) {
                            return new phb(i, sebVar.a, sebVar.c, str2, sebVar.b, sebVar.e);
                        }
                    }
                }
                return null;
            }
        }), new wva((byte) 17), (byte) 0), true, new o69(hashSet, (byte) 15)));
    }

    public static String d(phb phbVar) {
        phbVar.getClass();
        return phbVar.a + ":" + (phbVar.c ? "movie" : "show") + ":" + phbVar.b;
    }

    public static boolean e(String str) {
        String strG;
        String string;
        Object obj = null;
        if (str == null || (string = xcg.y1(str).toString()) == null) {
            strG = null;
        } else {
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            strG = b.g(lowerCase, " ");
        }
        if (strG == null) {
            strG = "";
        }
        if (strG.length() != 0) {
            for (Object obj2 : a) {
                String str2 = (String) obj2;
                if (!strG.equals(str2)) {
                    if (!edg.E0(strG, str2 + " ", false)) {
                        if (edg.E0(strG, str2 + "(", false)) {
                        }
                    }
                }
                obj = obj2;
            }
            String str3 = (String) obj;
            if (str3 != null) {
                String string2 = xcg.y1(xcg.f1(strG, str3)).toString();
                if (string2.length() == 0) {
                    return true;
                }
                List<String> list = c;
                if (list == null || !list.isEmpty()) {
                    for (String str4 : list) {
                        if (edg.E0(string2, str4, false)) {
                            String string3 = xcg.y1(xcg.f1(string2, str4)).toString();
                            if (string3.length() == 0 || edg.E0(string3, "(", false)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
