package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r12 {
    public static final List a = bn1.O("Directing", "Writing", "Production");

    public static final pw7 a(keh kehVar) {
        pw7 pw7VarW = bn1.w();
        List list = kehVar.a;
        mp4 mp4Var = mp4.q;
        if (list == null) {
            list = mp4Var;
        }
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (true) {
            String strConcat = null;
            if (!it.hasNext()) {
                break;
            }
            heh hehVar = (heh) it.next();
            int i = hehVar.a;
            String str = hehVar.b;
            List list2 = hehVar.c;
            if (list2 == null) {
                list2 = mp4Var;
            }
            List listN1 = ql2.n1(list2, new pk5((byte) 13));
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listN1.iterator();
            while (it2.hasNext()) {
                String str2 = ((teh) it2.next()).a;
                if (str2 != null) {
                    arrayList2.add(str2);
                }
            }
            String strE = e(" / ", arrayList2);
            String str3 = hehVar.f;
            if (str3 != null) {
                strConcat = "https://image.tmdb.org/t/p/w185".concat(str3);
            }
            arrayList.add(new ah3(i, hehVar.e, str, strE, strConcat));
        }
        bh3 bh3VarB = b(ch3.q, arrayList);
        if (bh3VarB != null) {
            pw7VarW.add(bh3VarB);
        }
        List<neh> list3 = kehVar.b;
        if (list3 == null) {
            list3 = mp4Var;
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(list3, 10));
        for (neh nehVar : list3) {
            String str4 = nehVar.d;
            int i2 = nehVar.a;
            String str5 = nehVar.b;
            List list4 = nehVar.c;
            if (list4 == null) {
                list4 = mp4Var;
            }
            List listN2 = ql2.n1(list4, new pk5((byte) 14));
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = listN2.iterator();
            while (it3.hasNext()) {
                String str6 = ((qeh) it3.next()).a;
                if (str6 != null) {
                    arrayList4.add(str6);
                }
            }
            String strE2 = e(", ", arrayList4);
            String str7 = nehVar.f;
            arrayList3.add(new k3b(str4, new ah3(i2, nehVar.e, str5, strE2, str7 != null ? "https://image.tmdb.org/t/p/w185".concat(str7) : null)));
        }
        pw7VarW.addAll(d(arrayList3));
        return bn1.n(pw7VarW);
    }

    public static final bh3 b(ch3 ch3Var, ArrayList arrayList) {
        ArrayList arrayListF = f(" / ", arrayList);
        if (arrayListF.isEmpty()) {
            arrayListF = null;
        }
        if (arrayListF != null) {
            return new bh3(ch3Var, ayc.k0(arrayListF), null);
        }
        return null;
    }

    public static final pw7 c(List list, List list2, List list3) {
        pw7 pw7VarW = bn1.w();
        mp4 mp4Var = mp4.q;
        if (list == null) {
            list = mp4Var;
        }
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (true) {
            String strConcat = null;
            if (!it.hasNext()) {
                break;
            }
            weh wehVar = (weh) it.next();
            int i = wehVar.a;
            String str = wehVar.b;
            String str2 = wehVar.c;
            String str3 = wehVar.e;
            if (str3 != null) {
                strConcat = "https://image.tmdb.org/t/p/w185".concat(str3);
            }
            arrayList.add(new ah3(i, null, str, str2, strConcat));
        }
        bh3 bh3VarB = b(ch3.q, arrayList);
        if (bh3VarB != null) {
            pw7VarW.add(bh3VarB);
        }
        if (list2 == null) {
            list2 = mp4Var;
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(list2, 10));
        for (weh wehVar2 : list2) {
            int i2 = wehVar2.a;
            String str4 = wehVar2.b;
            String str5 = wehVar2.c;
            String str6 = wehVar2.e;
            arrayList2.add(new ah3(i2, null, str4, str5, str6 != null ? "https://image.tmdb.org/t/p/w185".concat(str6) : null));
        }
        bh3 bh3VarB2 = b(ch3.t, arrayList2);
        if (bh3VarB2 != null) {
            pw7VarW.add(bh3VarB2);
        }
        if (list3 == null) {
            list3 = mp4Var;
        }
        ArrayList arrayList3 = new ArrayList(rl2.t0(list3, 10));
        for (cgh cghVar : list3) {
            String str7 = cghVar.d;
            int i3 = cghVar.a;
            String str8 = cghVar.b;
            String str9 = cghVar.c;
            String str10 = cghVar.e;
            arrayList3.add(new k3b(str7, new ah3(i3, null, str8, str9, str10 != null ? "https://image.tmdb.org/t/p/w185".concat(str10) : null)));
        }
        pw7VarW.addAll(d(arrayList3));
        return bn1.n(pw7VarW);
    }

    public static final ArrayList d(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k3b k3bVar = (k3b) obj;
            String str = (String) k3bVar.q;
            Object objU = linkedHashMap.get(str);
            if (objU == null) {
                objU = cg5.u(str, linkedHashMap);
            }
            ((List) objU).add((ah3) k3bVar.t);
        }
        List<k3b> listN1 = ql2.n1(jk8.Z(linkedHashMap), v76.y(new a12((byte) 27), new a12((byte) 28)));
        ArrayList arrayList2 = new ArrayList(rl2.t0(listN1, 10));
        for (k3b k3bVar2 : listN1) {
            arrayList2.add(new bh3(ch3.u, ayc.k0(f(", ", (List) k3bVar2.t)), (String) k3bVar2.q));
        }
        return arrayList2;
    }

    public static final String e(String str, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!xcg.X0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        String strR0 = ql2.R0(ql2.y1(ql2.C1(arrayList2)), str, null, null, null, 62);
        if (strR0.length() == 0) {
            return null;
        }
        return strR0;
    }

    public static final ArrayList f(String str, List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Integer numValueOf = Integer.valueOf(((ah3) obj).a);
            Object objV = linkedHashMap.get(numValueOf);
            if (objV == null) {
                objV = cg5.v(linkedHashMap, numValueOf);
            }
            ((List) objV).add(obj);
        }
        Collection<List> collectionValues = linkedHashMap.values();
        ArrayList arrayList = new ArrayList(rl2.t0(collectionValues, 10));
        for (List list2 : collectionValues) {
            ah3 ah3Var = (ah3) ql2.K0(list2);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                String str2 = ((ah3) it.next()).c;
                if (str2 != null) {
                    arrayList2.add(str2);
                }
            }
            String strE = e(str, arrayList2);
            int i = ah3Var.a;
            String str3 = ah3Var.b;
            String str4 = ah3Var.d;
            Integer num = ah3Var.e;
            str3.getClass();
            arrayList.add(new ah3(i, num, str3, strE, str4));
        }
        return arrayList;
    }
}
