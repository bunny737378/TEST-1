package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class jk8 extends kk8 {
    public static Object R(Object obj, Map map) {
        map.getClass();
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return obj2;
        }
        vbd.m(bjb.m(obj, "Key ", " is missing in the map."));
        return null;
    }

    public static Map S(k3b... k3bVarArr) {
        k3bVarArr.getClass();
        if (k3bVarArr.length <= 0) {
            return np4.q;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(k3bVarArr.length));
        Y(linkedHashMap, k3bVarArr);
        return linkedHashMap;
    }

    public static Map T(Object obj, Map map) {
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.remove(obj);
        return V(linkedHashMap);
    }

    public static Map U(Map map, Iterable iterable) {
        iterable.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        Set setKeySet = linkedHashMap.keySet();
        setKeySet.getClass();
        setKeySet.removeAll(vl2.y0(iterable));
        return V(linkedHashMap);
    }

    public static final Map V(LinkedHashMap linkedHashMap) {
        int size = linkedHashMap.size();
        if (size == 0) {
            return np4.q;
        }
        if (size != 1) {
            return linkedHashMap;
        }
        Map.Entry entry = (Map.Entry) linkedHashMap.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static LinkedHashMap W(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static void X(LinkedHashMap linkedHashMap, Iterable iterable) {
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            k3b k3bVar = (k3b) it.next();
            linkedHashMap.put(k3bVar.q, k3bVar.t);
        }
    }

    public static void Y(Map map, k3b[] k3bVarArr) {
        map.getClass();
        k3bVarArr.getClass();
        for (k3b k3bVar : k3bVarArr) {
            map.put(k3bVar.q, k3bVar.t);
        }
    }

    public static List Z(Map map) {
        map.getClass();
        int size = map.size();
        mp4 mp4Var = mp4.q;
        if (size == 0) {
            return mp4Var;
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return mp4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (!it.hasNext()) {
            return bn1.N(new k3b(entry.getKey(), entry.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new k3b(entry.getKey(), entry.getValue()));
        do {
            Map.Entry entry2 = (Map.Entry) it.next();
            arrayList.add(new k3b(entry2.getKey(), entry2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }

    public static Map a0(b9e b9eVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = b9eVar.iterator();
        while (it.hasNext()) {
            k3b k3bVar = (k3b) it.next();
            linkedHashMap.put(k3bVar.q, k3bVar.t);
        }
        return V(linkedHashMap);
    }

    public static Map b0(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            X(linkedHashMap, iterable);
            return V(linkedHashMap);
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return np4.q;
        }
        if (size != 1) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(collection.size()));
            X(linkedHashMap2, iterable);
            return linkedHashMap2;
        }
        k3b k3bVar = (k3b) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
        k3bVar.getClass();
        Map mapSingletonMap = Collections.singletonMap(k3bVar.q, k3bVar.t);
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static Map c0(Map map) {
        map.getClass();
        int size = map.size();
        if (size == 0) {
            return np4.q;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static LinkedHashMap d0(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}
