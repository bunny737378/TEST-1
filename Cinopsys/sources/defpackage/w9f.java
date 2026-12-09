package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w9f {
    public static final Set a = ze0.f1(new String[]{"ended", "canceled", "cancelled"});

    /* JADX WARN: Code duplicated, block: B:83:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0109 A[SYNTHETIC] */
    public static Map a(ArrayList arrayList, String str, Map map) {
        String lowerCase;
        rx4 rx4Var;
        rx4 rx4Var2;
        if (arrayList.isEmpty()) {
            return np4.q;
        }
        Set set = a;
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        boolean zE0 = ql2.E0(set, lowerCase);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Integer numValueOf = Integer.valueOf(((Number) ((k3b) obj).q).intValue());
            Object objV = linkedHashMap.get(numValueOf);
            if (objV == null) {
                objV = cg5.v(linkedHashMap, numValueOf);
            }
            ((List) objV).add(obj);
        }
        int iIntValue = ((Number) ql2.b1(linkedHashMap.keySet())).intValue();
        int iIntValue2 = ((Number) ql2.X0(linkedHashMap.keySet())).intValue();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue3 = ((Number) entry.getKey()).intValue();
            List<k3b> list = (List) entry.getValue();
            Iterator it = list.iterator();
            if (!it.hasNext()) {
                w46.b();
                return null;
            }
            int iIntValue4 = ((Number) ((k3b) it.next()).t).intValue();
            while (it.hasNext()) {
                int iIntValue5 = ((Number) ((k3b) it.next()).t).intValue();
                if (iIntValue4 > iIntValue5) {
                    iIntValue4 = iIntValue5;
                }
            }
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                w46.b();
                return null;
            }
            int iIntValue6 = ((Number) ((k3b) it2.next()).t).intValue();
            while (it2.hasNext()) {
                int iIntValue7 = ((Number) ((k3b) it2.next()).t).intValue();
                if (iIntValue6 < iIntValue7) {
                    iIntValue6 = iIntValue7;
                }
            }
            boolean z = zE0 || iIntValue3 < iIntValue2;
            for (k3b k3bVar : list) {
                int iIntValue8 = ((Number) k3bVar.q).intValue();
                int iIntValue9 = ((Number) k3bVar.t).intValue();
                if (iIntValue8 == iIntValue && iIntValue9 == iIntValue4) {
                    rx4Var2 = rx4.u;
                } else {
                    if (iIntValue9 == iIntValue4) {
                        rx4Var2 = rx4.v;
                    } else {
                        rx4Var = (rx4) map.get(new k3b(Integer.valueOf(iIntValue8), Integer.valueOf(iIntValue9)));
                        if (rx4Var == null) {
                            rx4Var = (iIntValue8 == iIntValue2 && zE0 && iIntValue9 == iIntValue6) ? rx4.y : (z && iIntValue9 == iIntValue6) ? rx4.x : null;
                        }
                    }
                    if (rx4Var != null) {
                        map2.put(new k3b(Integer.valueOf(iIntValue8), Integer.valueOf(iIntValue9)), rx4Var);
                    }
                }
                rx4Var = rx4Var2;
                if (rx4Var != null) {
                    map2.put(new k3b(Integer.valueOf(iIntValue8), Integer.valueOf(iIntValue9)), rx4Var);
                }
            }
        }
        return map2;
    }

    public static Map b(List list, boolean z) {
        Integer num;
        if (z) {
            return np4.q;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o9f o9fVar = (o9f) it.next();
            Integer num2 = o9fVar.b;
            k3b k3bVar = null;
            if (num2 != null && (num = o9fVar.a) != null) {
                Integer num3 = o9fVar.g;
                rx4.t.getClass();
                rx4 rx4VarJ = er4.j(num3);
                if (rx4VarJ != null) {
                    k3bVar = new k3b(new k3b(num2, num), rx4VarJ);
                }
            }
            if (k3bVar != null) {
                arrayList.add(k3bVar);
            }
        }
        return jk8.b0(arrayList);
    }
}
