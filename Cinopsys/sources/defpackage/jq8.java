package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jq8 {
    public static final Map a = jk8.S(new k3b("returning series", "0"), new k3b("planned", "1"), new k3b("in production", "2"), new k3b("ended", "3"), new k3b("canceled", "4"), new k3b("cancelled", "4"));
    public static final Map b = jk8.S(new k3b("vote_average.gte", fq8.z), new k3b("vote_average.lte", gq8.z), new k3b("with_runtime.gte", hq8.z), new k3b("with_runtime.lte", iq8.z));

    public static ArrayList a(ga4 ga4Var) {
        ArrayList arrayListA = dr4.A(ga4Var.a);
        ArrayList arrayList = new ArrayList();
        int size = arrayListA.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListA.get(i);
            i++;
            String str = (String) obj;
            if (!xcg.X0(str)) {
                int i2 = 0;
                while (true) {
                    if (i2 >= str.length()) {
                        arrayList.add(obj);
                        break;
                    }
                    if (!Character.isDigit(str.charAt(i2))) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return arrayList;
    }

    public static zi8 b(ga4 ga4Var, String str, boolean z, String str2) {
        zi8 zi8Var = new zi8();
        rc5 rc5VarG = ga4Var.c.g();
        ArrayList arrayListC = c(ga4Var);
        ArrayList arrayList = !arrayListC.isEmpty() ? arrayListC : null;
        if (arrayList != null) {
        }
        ArrayList arrayListA = a(ga4Var);
        ArrayList arrayList2 = !arrayListA.isEmpty() ? arrayListA : null;
        if (arrayList2 != null) {
        }
        ArrayList arrayListG = g(ga4Var);
        ArrayList arrayList3 = !arrayListG.isEmpty() ? arrayListG : null;
        if (arrayList3 != null) {
        }
        String strH = h(ga4Var);
        if (strH != null) {
        }
        ti2 ti2Var = rc5VarG.c;
        if (ti2Var != null) {
            zi8Var.put("vote_average.gte", String.valueOf(ti2Var.a));
        }
        u47 u47Var = rc5VarG.d;
        if (u47Var != null) {
            zi8Var.put(str.concat(".gte"), u47Var.q + "-01-01");
        }
        u47 u47Var2 = rc5VarG.e;
        if (u47Var2 != null) {
            zi8Var.put("with_runtime.gte", String.valueOf(u47Var2.q));
        }
        mx6 mx6Var = rc5VarG.k;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : mx6Var) {
            if (((Number) obj).intValue() > 0) {
                arrayList4.add(obj);
            }
        }
        List listY1 = ql2.y1(ql2.C1(arrayList4));
        List list = !listY1.isEmpty() ? listY1 : null;
        if (list != null) {
            zi8Var.put("with_watch_providers", ql2.R0(list, "|", null, null, null, 62));
        }
        if (z) {
            mx6 mx6Var2 = rc5VarG.i;
            ArrayList arrayList5 = new ArrayList();
            Iterator<E> it = mx6Var2.iterator();
            while (it.hasNext()) {
                String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                String str3 = (String) a.get(lowerCase);
                if (str3 != null) {
                    arrayList5.add(str3);
                }
            }
            List listY2 = ql2.y1(ql2.C1(arrayList5));
            List list2 = !listY2.isEmpty() ? listY2 : null;
            if (list2 != null) {
                zi8Var.put("with_status", ql2.R0(list2, "|", null, null, null, 62));
            }
        } else {
            mx6 mx6Var3 = rc5VarG.h;
            ArrayList arrayList6 = new ArrayList();
            for (Object obj2 : mx6Var3) {
                if (!xcg.X0((String) obj2)) {
                    arrayList6.add(obj2);
                }
            }
            ArrayList arrayList7 = new ArrayList(rl2.t0(arrayList6, 10));
            int size = arrayList6.size();
            int i = 0;
            while (i < size) {
                Object obj3 = arrayList6.get(i);
                i++;
                String upperCase = ((String) obj3).toUpperCase(Locale.ROOT);
                upperCase.getClass();
                arrayList7.add(upperCase);
            }
            List listY3 = ql2.y1(ql2.C1(arrayList7));
            List list3 = !listY3.isEmpty() ? listY3 : null;
            if (list3 != null) {
                zi8Var.put("certification_country", "US");
                zi8Var.put("certification", ql2.R0(list3, "|", null, null, null, 62));
            }
        }
        return zi8Var.b();
    }

    public static ArrayList c(ga4 ga4Var) {
        ArrayList arrayListZ = dr4.Z(ga4Var.a);
        ArrayList arrayList = new ArrayList();
        int size = arrayListZ.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListZ.get(i);
            i++;
            String str = (String) obj;
            if (!xcg.X0(str)) {
                int i2 = 0;
                while (true) {
                    if (i2 >= str.length()) {
                        arrayList.add(obj);
                        break;
                    }
                    if (!Character.isDigit(str.charAt(i2))) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return arrayList;
    }

    public static boolean d(ga4 ga4Var) {
        rc5 rc5VarG = ga4Var.c.g();
        if (!c(ga4Var).isEmpty() || !a(ga4Var).isEmpty() || rc5VarG.c != null || rc5VarG.d != null || rc5VarG.e != null || h(ga4Var) != null || !g(ga4Var).isEmpty() || !rc5VarG.k.isEmpty() || !rc5VarG.h.isEmpty()) {
            return true;
        }
        mx6 mx6Var = rc5VarG.i;
        if (mx6Var != null && mx6Var.isEmpty()) {
            return false;
        }
        Iterator<E> it = mx6Var.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (a.containsKey(lowerCase)) {
                return true;
            }
        }
        return false;
    }

    public static LinkedHashMap e(zi8 zi8Var, int i, ga4 ga4Var, String str, boolean z, String str2) {
        Integer numG0;
        Double dP0;
        String str3;
        Double dP1;
        Map mapSingletonMap = Collections.singletonMap("page", String.valueOf(zsk.u(i, 1, 500)));
        mapSingletonMap.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(jk8.W(jk8.W(zi8Var, mapSingletonMap), b(ga4Var, str, z, str2)));
        for (Map.Entry entry : b.entrySet()) {
            String str4 = (String) entry.getKey();
            ut5 ut5Var = (ut5) entry.getValue();
            String str5 = (String) zi8Var.get(str4);
            if (str5 != null && (dP0 = ddg.p0(str5)) != null && (str3 = (String) b(ga4Var, str, z, str2).get(str4)) != null && (dP1 = ddg.p0(str3)) != null) {
                double dDoubleValue = ((Number) ut5Var.p(dP0, dP1)).doubleValue();
                linkedHashMap.put(str4, dDoubleValue % 1.0d == 0.0d ? String.valueOf((int) dDoubleValue) : String.valueOf(dDoubleValue));
            }
        }
        if (ga4Var.c.c != null) {
            String str6 = (String) zi8Var.get("vote_count.gte");
            linkedHashMap.put("vote_count.gte", String.valueOf(Math.max((str6 == null || (numG0 = edg.G0(10, str6)) == null) ? 0 : numG0.intValue(), 50)));
        }
        return linkedHashMap;
    }

    public static LinkedHashMap f(na4 na4Var, int i, ga4 ga4Var, ea8 ea8Var, String str) {
        zi8 zi8Var = new zi8();
        zi8Var.put("include_video", "false");
        int iOrdinal = na4Var.ordinal();
        if (iOrdinal != 0 && iOrdinal != 2) {
            switch (iOrdinal) {
                case 10:
                    zi8Var.put("sort_by", "vote_average.desc");
                    break;
                case 11:
                    zi8Var.put("sort_by", "popularity.desc");
                    zi8Var.put("primary_release_date.gte", tl8.A(ea8Var, new zq3(0, 0, 45, 3)).toString());
                    break;
                case 12:
                    zi8Var.put("sort_by", "vote_average.desc");
                    zi8Var.put("vote_average.gte", "7.0");
                    zi8Var.put("vote_count.gte", "50");
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    zi8Var.put("sort_by", "popularity.desc");
                    zi8Var.put("with_runtime.lte", "95");
                    break;
                default:
                    break;
            }
        } else {
            zi8Var.put("sort_by", "popularity.desc");
        }
        return e(zi8Var.b(), i, ga4Var, "primary_release_date", false, str);
    }

    public static ArrayList g(ga4 ga4Var) {
        int i;
        mx6 mx6Var = ga4Var.c.g().g;
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = mx6Var.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            if (str.length() == 2) {
                while (true) {
                    if (i >= str.length()) {
                        arrayList.add(next);
                        break;
                    }
                    if (!Character.isLetter(str.charAt(i))) {
                        break;
                    }
                    i++;
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String upperCase = ((String) obj).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            arrayList2.add(upperCase);
        }
        return arrayList2;
    }

    public static String h(ga4 ga4Var) {
        Object next;
        Iterator<E> it = ga4Var.c.f.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (xcg.X0((String) next));
        String str = (String) next;
        if (str == null) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }

    public static LinkedHashMap i(zb4 zb4Var, int i, ga4 ga4Var, ea8 ea8Var, String str) {
        zi8 zi8Var = new zi8();
        int iOrdinal = zb4Var.ordinal();
        if (iOrdinal != 0 && iOrdinal != 2) {
            switch (iOrdinal) {
                case 9:
                    zi8Var.put("sort_by", "vote_average.desc");
                    break;
                case 10:
                    zi8Var.put("sort_by", "popularity.desc");
                    zi8Var.put("first_air_date.gte", tl8.A(ea8Var, new zq3(0, 0, 45, 3)).toString());
                    break;
                case 11:
                    zi8Var.put("sort_by", "vote_average.desc");
                    zi8Var.put("vote_average.gte", "7.0");
                    zi8Var.put("vote_count.gte", "50");
                    break;
                default:
                    break;
            }
        } else {
            zi8Var.put("sort_by", "popularity.desc");
        }
        return e(zi8Var.b(), i, ga4Var, "first_air_date", true, str);
    }
}
