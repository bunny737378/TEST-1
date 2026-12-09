package defpackage;

import android.util.Log;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class u9a {
    public final LinkedHashMap a;

    public u9a(v9a v9aVar) {
        Map map = v9aVar.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), ql2.A1((Collection) entry.getValue()));
        }
        this.a = linkedHashMap;
    }

    public final void a(bm9 bm9Var) {
        bm9Var.getClass();
        byte b = bm9Var.a;
        byte b2 = bm9Var.b;
        Integer numValueOf = Integer.valueOf(b);
        LinkedHashMap linkedHashMap = this.a;
        Object treeMap = linkedHashMap.get(numValueOf);
        if (treeMap == null) {
            treeMap = new TreeMap();
            linkedHashMap.put(numValueOf, treeMap);
        }
        TreeMap treeMap2 = (TreeMap) treeMap;
        if (treeMap2.containsKey(Integer.valueOf(b2))) {
            Log.w("ROOM", "Overriding migration " + treeMap2.get(Integer.valueOf(b2)) + " with " + bm9Var);
        }
        treeMap2.put(Integer.valueOf(b2), bm9Var);
    }

    public final void b(String str) {
        String lowerCase = "Cache-Control".toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        this.a.put(lowerCase, bn1.R(str));
    }

    public u9a() {
        this.a = new LinkedHashMap();
    }
}
