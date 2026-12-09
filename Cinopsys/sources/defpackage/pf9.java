package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class pf9 {
    public static final zk4 a = new zk4(new za7((byte) 19), (byte) 1);

    public static final void a(mzf mzfVar, Map map) {
        mzfVar.getClass();
        map.getClass();
        Object it = mzfVar.t.iterator();
        while (true) {
            b2 b2Var = (b2) it;
            if (!b2Var.hasNext()) {
                break;
            } else if (!map.containsKey(((Map.Entry) ((u5g) it).next()).getKey())) {
                b2Var.remove();
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (!e77.i(mzfVar.get(key), value)) {
                mzfVar.put(key, value);
            }
        }
    }

    public static final void b(mzf mzfVar, Set set) {
        Object it = mzfVar.u.iterator();
        while (true) {
            b2 b2Var = (b2) it;
            if (!b2Var.hasNext()) {
                break;
            } else if (!set.contains(((u5g) it).next())) {
                b2Var.remove();
            }
        }
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (!mzfVar.containsKey(str)) {
                mzfVar.put(str, woi.a);
            }
        }
    }
}
