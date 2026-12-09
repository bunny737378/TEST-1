package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class mg2 {
    public final HashMap a = new HashMap();
    public final HashMap b;

    public mg2(HashMap map) {
        this.b = map;
        for (Map.Entry entry : map.entrySet()) {
            cs7 cs7Var = (cs7) entry.getValue();
            List arrayList = (List) this.a.get(cs7Var);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a.put(cs7Var, arrayList);
            }
            arrayList.add((ng2) entry.getKey());
        }
    }

    public static void a(List list, ns7 ns7Var, cs7 cs7Var, ms7 ms7Var) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ng2 ng2Var = (ng2) list.get(size);
                Method method = ng2Var.b;
                try {
                    byte b = ng2Var.a;
                    if (b == 0) {
                        method.invoke(ms7Var, null);
                    } else if (b == 1) {
                        method.invoke(ms7Var, ns7Var);
                    } else if (b == 2) {
                        method.invoke(ms7Var, ns7Var, cs7Var);
                    }
                } catch (IllegalAccessException e) {
                    w46.n(e);
                    return;
                } catch (InvocationTargetException e2) {
                    fn2.h("Failed to call observer method", e2.getCause());
                    return;
                }
            }
        }
    }
}
