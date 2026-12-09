package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class thj {
    public static final Set a = ze0.f1(new String[]{"trending", "favorited", "watched"});
    public static final Map b = jk8.S(new k3b("returning series", "6"), new k3b("in production", "2"), new k3b("planned", "0"), new k3b("canceled", "8"), new k3b("ended", "7"));
    public static final Set c = ze0.f1(new String[]{"popular", "toprated", "trending", "favorited", "watched"});

    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    public static shj a(String str, Map map, String str2, int i, ga4 ga4Var) {
        String lowerCase;
        int i2 = 1;
        k3b[] k3bVarArr = {new k3b("limit", "20"), new k3b("page", String.valueOf(zsk.u(i, 1, 500))), new k3b("extended", str2.concat("_level_1"))};
        LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(3));
        jk8.Y(linkedHashMap, k3bVarArr);
        if (a.contains(str)) {
            String str3 = ga4Var.d;
            if (str3 != null) {
                lowerCase = str3.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase == null) {
                i2 = 7;
            } else {
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != 99228) {
                    if (iHashCode != 104080000) {
                        if (iHashCode != 110534465 || !lowerCase.equals("today")) {
                            i2 = 7;
                        }
                    } else if (lowerCase.equals("month")) {
                        i2 = 30;
                    } else {
                        i2 = 7;
                    }
                } else if (!lowerCase.equals("day")) {
                    i2 = 7;
                }
            }
            linkedHashMap.put("days", String.valueOf(i2));
        }
        linkedHashMap.putAll(map);
        str.getClass();
        if (c.contains(str)) {
            linkedHashMap.putAll(b(ga4Var, str2.equals("show")));
        }
        return new shj(str, linkedHashMap, str.equals("toprated"));
    }

    public static zi8 b(ga4 ga4Var, boolean z) {
        Map map;
        List list = ga4Var.a;
        zi8 zi8Var = new zi8();
        rc5 rc5Var = ga4Var.c;
        int i = 0;
        if (z) {
            ArrayList arrayListZ = dr4.Z(rc5Var.i);
            ArrayList arrayList = new ArrayList();
            int size = arrayListZ.size();
            int i2 = 0;
            while (true) {
                map = b;
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayListZ.get(i2);
                i2++;
                String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                String str = (String) map.get(lowerCase);
                if (str != null) {
                    arrayList.add(str);
                }
            }
            f(zi8Var, "status_in", arrayList);
            ArrayList arrayListA = dr4.A(rc5Var.i);
            ArrayList arrayList2 = new ArrayList();
            int size2 = arrayListA.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayListA.get(i3);
                i3++;
                String lowerCase2 = ((String) obj2).toLowerCase(Locale.ROOT);
                lowerCase2.getClass();
                String str2 = (String) map.get(lowerCase2);
                if (str2 != null) {
                    arrayList2.add(str2);
                }
            }
            f(zi8Var, "status_not", arrayList2);
        }
        ArrayList arrayListZ2 = dr4.Z(list);
        ArrayList arrayList3 = new ArrayList();
        int size3 = arrayListZ2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayListZ2.get(i4);
            i4++;
            if (!xcg.X0((String) obj3)) {
                arrayList3.add(obj3);
            }
        }
        f(zi8Var, "genres_in", arrayList3);
        ArrayList arrayListA2 = dr4.A(list);
        ArrayList arrayList4 = new ArrayList();
        int size4 = arrayListA2.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj4 = arrayListA2.get(i5);
            i5++;
            if (!xcg.X0((String) obj4)) {
                arrayList4.add(obj4);
            }
        }
        f(zi8Var, "genres_not", arrayList4);
        ti2 ti2Var = rc5Var.c;
        mx6 mx6Var = rc5Var.h;
        mx6 mx6Var2 = rc5Var.g;
        if (ti2Var != null) {
            zi8Var.put("rating_min", String.valueOf(ti2Var.a));
        }
        u47 u47Var = rc5Var.d;
        if (u47Var != null) {
            zi8Var.put("release_from", u47Var.q + "-01-01");
        }
        u47 u47Var2 = rc5Var.e;
        if (u47Var2 != null) {
            zi8Var.put("runtime_min", String.valueOf(u47Var2.q));
        }
        mx6 mx6Var3 = rc5Var.f;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj5 : mx6Var3) {
            if (!xcg.X0((String) obj5)) {
                arrayList5.add(obj5);
            }
        }
        f(zi8Var, "original_language_in", arrayList5);
        ArrayList arrayListZ3 = dr4.Z(mx6Var2);
        ArrayList arrayList6 = new ArrayList();
        int size5 = arrayListZ3.size();
        int i6 = 0;
        while (i6 < size5) {
            Object obj6 = arrayListZ3.get(i6);
            i6++;
            if (((String) obj6).length() == 2) {
                arrayList6.add(obj6);
            }
        }
        f(zi8Var, "origin_country_in", arrayList6);
        ArrayList arrayListA3 = dr4.A(mx6Var2);
        ArrayList arrayList7 = new ArrayList();
        int size6 = arrayListA3.size();
        int i7 = 0;
        while (i7 < size6) {
            Object obj7 = arrayListA3.get(i7);
            i7++;
            if (((String) obj7).length() == 2) {
                arrayList7.add(obj7);
            }
        }
        f(zi8Var, "origin_country_not", arrayList7);
        ArrayList arrayListZ4 = dr4.Z(mx6Var);
        ArrayList arrayList8 = new ArrayList();
        int size7 = arrayListZ4.size();
        int i8 = 0;
        while (i8 < size7) {
            Object obj8 = arrayListZ4.get(i8);
            i8++;
            if (!xcg.X0((String) obj8)) {
                arrayList8.add(obj8);
            }
        }
        ArrayList arrayList9 = new ArrayList(rl2.t0(arrayList8, 10));
        int size8 = arrayList8.size();
        int i9 = 0;
        while (i9 < size8) {
            Object obj9 = arrayList8.get(i9);
            i9++;
            String upperCase = ((String) obj9).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            arrayList9.add(upperCase);
        }
        f(zi8Var, "age_rating", arrayList9);
        ArrayList arrayListA4 = dr4.A(mx6Var);
        ArrayList arrayList10 = new ArrayList();
        int size9 = arrayListA4.size();
        int i10 = 0;
        while (i10 < size9) {
            Object obj10 = arrayListA4.get(i10);
            i10++;
            if (!xcg.X0((String) obj10)) {
                arrayList10.add(obj10);
            }
        }
        ArrayList arrayList11 = new ArrayList(rl2.t0(arrayList10, 10));
        int size10 = arrayList10.size();
        while (i < size10) {
            Object obj11 = arrayList10.get(i);
            i++;
            String upperCase2 = ((String) obj11).toUpperCase(Locale.ROOT);
            upperCase2.getClass();
            arrayList11.add(upperCase2);
        }
        f(zi8Var, "age_rating_not", arrayList11);
        return zi8Var.b();
    }

    public static Map c() {
        return jk8.S(new k3b("rating_min", "7"), new k3b("votes_min", "50"), new k3b("votes_max", "1500"));
    }

    public static shj d(na4 na4Var, int i, ga4 ga4Var, ea8 ea8Var) {
        k3b k3bVar;
        k3b k3bVar2;
        Map mapSingletonMap;
        int iOrdinal = na4Var.ordinal();
        np4 np4Var = np4.q;
        if (iOrdinal == 0) {
            k3bVar = new k3b("trending", np4Var);
        } else if (iOrdinal == 3) {
            k3bVar = new k3b("favorited", np4Var);
        } else if (iOrdinal != 5) {
            if (iOrdinal != 7) {
                switch (iOrdinal) {
                    case 10:
                        k3bVar = new k3b("toprated", np4Var);
                        break;
                    case 11:
                        Map mapE = e(ea8Var);
                        if (mapE.isEmpty()) {
                            mapSingletonMap = Collections.singletonMap("is_premiered", "1");
                            mapSingletonMap.getClass();
                        } else {
                            LinkedHashMap linkedHashMap = new LinkedHashMap(mapE);
                            linkedHashMap.put("is_premiered", "1");
                            mapSingletonMap = linkedHashMap;
                        }
                        k3bVar2 = new k3b("popular", mapSingletonMap);
                        break;
                    case 12:
                        k3bVar2 = new k3b("popular", c());
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        Map mapSingletonMap2 = Collections.singletonMap("runtime_max", "95");
                        mapSingletonMap2.getClass();
                        k3bVar2 = new k3b("popular", mapSingletonMap2);
                        break;
                    default:
                        k3bVar = new k3b("popular", np4Var);
                        break;
                }
            } else {
                Map mapSingletonMap3 = Collections.singletonMap("release_from", ea8Var.toString());
                mapSingletonMap3.getClass();
                k3bVar2 = new k3b("popular", mapSingletonMap3);
            }
            k3bVar = k3bVar2;
        } else {
            k3bVar = new k3b("watched", np4Var);
        }
        return a((String) k3bVar.q, (Map) k3bVar.t, "movie", i, ga4Var);
    }

    public static Map e(ea8 ea8Var) {
        return jk8.S(new k3b("release_from", tl8.A(ea8Var, new zq3(0, 0, 45, 3)).toString()), new k3b("release_to", ea8Var.toString()));
    }

    public static void f(zi8 zi8Var, String str, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        zi8Var.put(str, ql2.R0(arrayList, ",", null, null, null, 62));
    }

    public static shj g(zb4 zb4Var, int i, ga4 ga4Var, ea8 ea8Var) {
        k3b k3bVar;
        k3b k3bVar2;
        int iOrdinal = zb4Var.ordinal();
        np4 np4Var = np4.q;
        if (iOrdinal == 0) {
            k3bVar = new k3b("trending", np4Var);
        } else if (iOrdinal == 3) {
            k3bVar = new k3b("favorited", np4Var);
        } else if (iOrdinal != 5) {
            if (iOrdinal != 7) {
                switch (iOrdinal) {
                    case 9:
                        k3bVar = new k3b("toprated", np4Var);
                        break;
                    case 10:
                        k3bVar2 = new k3b("popular", e(ea8Var));
                        break;
                    case 11:
                        k3bVar2 = new k3b("popular", c());
                        break;
                    default:
                        k3bVar = new k3b("popular", np4Var);
                        break;
                }
            } else {
                Map mapSingletonMap = Collections.singletonMap("release_from", ea8Var.toString());
                mapSingletonMap.getClass();
                k3bVar2 = new k3b("popular", mapSingletonMap);
            }
            k3bVar = k3bVar2;
        } else {
            k3bVar = new k3b("watched", np4Var);
        }
        return a((String) k3bVar.q, (Map) k3bVar.t, "show", i, ga4Var);
    }
}
