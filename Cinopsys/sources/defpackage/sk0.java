package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class sk0 {
    public static final Set a = ze0.f1(new String[]{"SU", "YU", "XC", "XG", "CS"});

    public static final uj0 a(List list) {
        list.getClass();
        int size = list.size();
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wj0 wj0Var = (wj0) it.next();
            arrayList.add(new pk0(wj0Var.a, wj0Var.b));
        }
        v2 v2VarK0 = ayc.k0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            String str = ((wj0) obj).a;
            if (!a.contains(str) && (xj0.c.containsKey(str) || xj0.d.containsKey(str))) {
                arrayList2.add(obj);
            }
        }
        int iQ = kk8.Q(rl2.t0(arrayList2, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        int size2 = arrayList2.size();
        int i = 0;
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            wj0 wj0Var2 = (wj0) obj2;
            linkedHashMap.put(wj0Var2.a, Integer.valueOf(wj0Var2.b));
        }
        return new uj0(size, v2VarK0, ayc.l0(linkedHashMap));
    }

    public static final w81 b(z71 z71Var) {
        w81 w81Var;
        z71Var.getClass();
        nba nbaVar = z71Var.c;
        kba kbaVar = nbaVar instanceof kba ? (kba) nbaVar : null;
        if (kbaVar != null && (w81Var = kbaVar.e) != null) {
            return w81Var;
        }
        qb1 qb1Var = z71Var.a;
        return x71.a(qb1Var.a, qb1Var.b);
    }

    public static final String c(float f, float f2, float f3, gt5 gt5Var) {
        int i;
        Object next;
        Set setEntrySet = xj0.d.entrySet();
        ArrayList arrayList = new ArrayList(rl2.t0(setEntrySet, 10));
        Iterator it = setEntrySet.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            arrayList.add(new k3b(entry.getKey(), Float.valueOf((float) Math.hypot(((float[]) entry.getValue())[0] - f, ((float[]) entry.getValue())[1] - f2))));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k3b k3bVar = (k3b) obj;
            String str = (String) k3bVar.q;
            if (((Number) k3bVar.t).floatValue() < f3 && ((Boolean) gt5Var.j(str)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                float fFloatValue = ((Number) ((k3b) next).t).floatValue();
                do {
                    Object next2 = it2.next();
                    float fFloatValue2 = ((Number) ((k3b) next2).t).floatValue();
                    if (Float.compare(fFloatValue, fFloatValue2) > 0) {
                        next = next2;
                        fFloatValue = fFloatValue2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        k3b k3bVar2 = (k3b) next;
        if (k3bVar2 != null) {
            return (String) k3bVar2.q;
        }
        return null;
    }

    public static final long d(float f, int i, long j, long j2) {
        return ((long) ((((1.0f - f) * ((j2 >>> i) & 255)) + (((j >>> i) & 255) * f)) + 0.5f)) << i;
    }
}
