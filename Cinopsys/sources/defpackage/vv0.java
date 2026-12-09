package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class vv0 {
    public static final hb7 q = dtk.b(new n3(16));
    public final k90 a;
    public final sc4 b;
    public final sc4 c;
    public final tq0 d;
    public final gy0 e;
    public final sc4 f;
    public volatile LinkedHashMap g = new LinkedHashMap();
    public volatile LinkedHashMap h = new LinkedHashMap();
    public volatile LinkedHashMap i = new LinkedHashMap();
    public volatile LinkedHashMap j = new LinkedHashMap();
    public volatile LinkedHashMap k = new LinkedHashMap();
    public volatile LinkedHashMap l = new LinkedHashMap();
    public volatile LinkedHashMap m = new LinkedHashMap();
    public volatile LinkedHashMap n = new LinkedHashMap();
    public volatile LinkedHashMap o = new LinkedHashMap();
    public volatile LinkedHashMap p = new LinkedHashMap();

    public vv0(k90 k90Var, sc4 sc4Var, sc4 sc4Var2, tq0 tq0Var, gy0 gy0Var, sc4 sc4Var3) {
        this.a = k90Var;
        this.b = sc4Var;
        this.c = sc4Var2;
        this.d = tq0Var;
        this.e = gy0Var;
        this.f = sc4Var3;
    }

    public final synchronized void a(Map map, v21 v21Var, sc4 sc4Var, v11 v11Var, k3b k3bVar, lz3 lz3Var) {
        v11 v11Var2;
        v11 v11Var3 = new v11(v11Var.a, false);
        boolean zContainsKey = map.containsKey(v11Var3);
        if (v11Var.b && zContainsKey) {
            se8 se8Var = se8.DEBUG;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.d("[Purchases] - " + se8Var.name(), String.format("Request already scheduled without jitter delay, adding callbacks to unjittered request with key: %s", Arrays.copyOf(new Object[]{v11Var3}, 1)));
            }
            v11Var2 = v11Var3;
        } else {
            v11Var2 = v11Var;
        }
        b(map, v21Var, sc4Var, v11Var2, k3bVar, lz3Var);
        v11 v11Var4 = new v11(v11Var.a, true);
        boolean zContainsKey2 = map.containsKey(v11Var3);
        if (!v11Var.b && zContainsKey2) {
            se8 se8Var2 = se8.DEBUG;
            if (m23.a.compareTo(se8Var2) <= 0) {
                Log.d("[Purchases] - " + se8Var2.name(), String.format("Request already scheduled with jitter delay, adding existing callbacks to unjittered request with key: %s", Arrays.copyOf(new Object[]{v11Var3}, 1)));
            }
            List list = (List) map.remove(v11Var4);
            if (list != null) {
                if (list.isEmpty()) {
                    list = null;
                }
                if (list != null) {
                    if (map.containsKey(v11Var)) {
                        List list2 = (List) map.get(v11Var);
                        if (list2 != null) {
                            list2.addAll(list);
                        }
                    } else {
                        map.put(v11Var, list);
                    }
                }
            }
        }
    }

    public final void b(Map map, v21 v21Var, sc4 sc4Var, Object obj, k3b k3bVar, lz3 lz3Var) {
        if (!map.containsKey(obj)) {
            map.put(obj, bn1.R(k3bVar));
            gy0.o(v21Var, sc4Var, lz3Var);
            return;
        }
        se8 se8Var = se8.DEBUG;
        if (m23.a.compareTo(se8Var) <= 0) {
            Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), String.format("Same call already in progress, adding to callbacks map with key: %s", Arrays.copyOf(new Object[]{obj}, 1)));
        }
        Object obj2 = map.get(obj);
        obj2.getClass();
        ((List) obj2).add(k3bVar);
    }

    public final void c(List list, ra raVar, f6 f6Var) throws Throwable {
        vv0 vv0Var;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((JSONObject) it.next()).hashCode()));
        }
        Map mapSingletonMap = Collections.singletonMap("entries", new JSONArray((Collection) list));
        mapSingletonMap.getClass();
        tv0 tv0Var = new tv0(this, mapSingletonMap, arrayList);
        synchronized (this) {
            try {
                vv0Var = this;
                try {
                    vv0Var.b(this.k, tv0Var, this.c, arrayList, new k3b(raVar, f6Var), lz3.LONG);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                vv0Var = this;
            }
        }
    }
}
