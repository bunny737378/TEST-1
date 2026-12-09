package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class kwf {
    public static final Set a = ze0.f1(new String[]{"genres", "years", "runtimes", "ratings", "imdb_ratings", "certifications", "statuses", "languages", "countries", "ignore_watched", "ignore_watchlisted"});

    /* JADX WARN: Code duplicated, block: B:53:0x00e8 A[EDGE_INSN: B:53:0x00e8->B:55:0x00f8 BREAK  A[LOOP:2: B:43:0x00c2->B:52:0x00e4]] */
    public static rwf a(String str, String str2, String str3) {
        Object next;
        Object next2;
        Object acdVar;
        k3b k3bVar;
        bjb.z(str, str2, str3);
        rxf.t.getClass();
        Iterator it = rxf.v.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((rxf) next).q.equals(str));
        rxf rxfVar = (rxf) next;
        if (rxfVar != null) {
            wwf.t.getClass();
            Iterator it2 = wwf.v.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!((wwf) next2).q.equals(str2));
            wwf wwfVar = (wwf) next2;
            if (wwfVar != null) {
                try {
                    Object objD = ha7.d.d(str3);
                    acdVar = objD instanceof pb7 ? (pb7) objD : null;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (acdVar instanceof acd) {
                    acdVar = null;
                }
                pb7 pb7Var = (pb7) acdVar;
                if (pb7Var == null) {
                    pb7Var = new pb7(np4.q);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                k3b k3bVarB = b(pb7Var, linkedHashSet, "years");
                k3b k3bVarB2 = b(pb7Var, linkedHashSet, "runtimes");
                k3b k3bVarB3 = b(pb7Var, linkedHashSet, "ratings");
                wa7 wa7Var = (wa7) pb7Var.get("imdb_ratings");
                ja7 ja7Var = wa7Var instanceof ja7 ? (ja7) wa7Var : null;
                if (ja7Var == null) {
                    k3bVar = null;
                    break;
                }
                List list = ja7Var.q;
                if (list.size() != 2) {
                    k3bVar = null;
                    break;
                }
                ArrayList arrayList = new ArrayList(rl2.t0(ja7Var, 10));
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        k3bVar = new k3b(arrayList.get(0), arrayList.get(1));
                        break;
                    }
                    wa7 wa7Var2 = (wa7) it3.next();
                    zb7 zb7Var = wa7Var2 instanceof zb7 ? (zb7) wa7Var2 : null;
                    if (zb7Var != null) {
                        f17 f17Var = xa7.a;
                        Double dP0 = ddg.p0(zb7Var.d());
                        if (dP0 != null) {
                            arrayList.add(dP0);
                        }
                    }
                    k3bVar = null;
                    break;
                }
                if (k3bVar == null) {
                    k3bVar = new k3b(null, null);
                    if (pb7Var.containsKey("imdb_ratings")) {
                        linkedHashSet.add("imdb_ratings");
                    }
                }
                ywf.t.getClass();
                ywf ywfVarM = okb.m("");
                List listC = c(pb7Var, linkedHashSet, "genres");
                Integer num = (Integer) k3bVarB.q;
                Integer num2 = (Integer) k3bVarB.t;
                Integer num3 = (Integer) k3bVarB2.q;
                Integer num4 = (Integer) k3bVarB2.t;
                Integer num5 = (Integer) k3bVarB3.q;
                Integer num6 = (Integer) k3bVarB3.t;
                Double d = (Double) k3bVar.q;
                Double d2 = (Double) k3bVar.t;
                List listC2 = c(pb7Var, linkedHashSet, "certifications");
                List listC3 = c(pb7Var, linkedHashSet, "statuses");
                List listC4 = c(pb7Var, linkedHashSet, "languages");
                List listC5 = c(pb7Var, linkedHashSet, "countries");
                Object obj = pb7Var.get("ignore_watched");
                zb7 zb7Var2 = obj instanceof zb7 ? (zb7) obj : null;
                boolean zI = zb7Var2 != null ? e77.i(xa7.d(zb7Var2), Boolean.TRUE) : false;
                Object obj2 = pb7Var.get("ignore_watchlisted");
                zb7 zb7Var3 = obj2 instanceof zb7 ? (zb7) obj2 : null;
                boolean zI2 = zb7Var3 != null ? e77.i(xa7.d(zb7Var3), Boolean.TRUE) : false;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it4 = pb7Var.q.entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry = (Map.Entry) it4.next();
                    Iterator it5 = it4;
                    String str4 = (String) entry.getKey();
                    Integer num7 = num2;
                    if (!a.contains(str4) || linkedHashSet.contains(str4)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                    it4 = it5;
                    num2 = num7;
                }
                return new rwf(rxfVar, wwfVar, ywfVarM, listC, num, num2, num3, num4, num5, num6, d, d2, listC2, listC3, listC4, listC5, zI, zI2, new pb7(linkedHashMap));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0049 A[EDGE_INSN: B:20:0x0049->B:22:0x005a BREAK  A[LOOP:0: B:10:0x0029->B:19:0x0045]] */
    public static final k3b b(pb7 pb7Var, LinkedHashSet linkedHashSet, String str) {
        k3b k3bVar;
        Integer numF;
        wa7 wa7Var = (wa7) pb7Var.get(str);
        ja7 ja7Var = wa7Var instanceof ja7 ? (ja7) wa7Var : null;
        if (ja7Var == null) {
            k3bVar = null;
            break;
        }
        List list = ja7Var.q;
        if (list.size() != 2) {
            k3bVar = null;
            break;
        }
        ArrayList arrayList = new ArrayList(rl2.t0(ja7Var, 10));
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                k3bVar = new k3b(arrayList.get(0), arrayList.get(1));
                break;
            }
            wa7 wa7Var2 = (wa7) it.next();
            zb7 zb7Var = wa7Var2 instanceof zb7 ? (zb7) wa7Var2 : null;
            if (zb7Var == null || (numF = xa7.f(zb7Var)) == null) {
                k3bVar = null;
                break;
            }
            arrayList.add(numF);
        }
        if (k3bVar != null) {
            return k3bVar;
        }
        k3b k3bVar2 = new k3b(null, null);
        if (pb7Var.containsKey(str)) {
            linkedHashSet.add(str);
        }
        return k3bVar2;
    }

    public static final List c(pb7 pb7Var, LinkedHashSet linkedHashSet, String str) {
        String strD;
        wa7 wa7Var = (wa7) pb7Var.get(str);
        ArrayList arrayList = null;
        ja7 ja7Var = wa7Var instanceof ja7 ? (ja7) wa7Var : null;
        if (ja7Var != null) {
            ArrayList arrayList2 = new ArrayList(rl2.t0(ja7Var, 10));
            Iterator it = ja7Var.q.iterator();
            while (true) {
                if (!it.hasNext()) {
                    arrayList = arrayList2;
                    break;
                }
                wa7 wa7Var2 = (wa7) it.next();
                zb7 zb7Var = wa7Var2 instanceof zb7 ? (zb7) wa7Var2 : null;
                if (zb7Var == null) {
                    break;
                }
                if (!zb7Var.f()) {
                    zb7Var = null;
                }
                if (zb7Var == null || (strD = zb7Var.d()) == null) {
                    break;
                }
                arrayList2.add(strD);
            }
        }
        if (arrayList != null) {
            return arrayList;
        }
        boolean zContainsKey = pb7Var.containsKey(str);
        mp4 mp4Var = mp4.q;
        if (zContainsKey) {
            linkedHashSet.add(str);
        }
        return mp4Var;
    }
}
