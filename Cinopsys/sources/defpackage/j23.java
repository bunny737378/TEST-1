package defpackage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j23 {
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public final Object a(al0 al0Var, et5 et5Var) {
        al0Var.getClass();
        ConcurrentHashMap concurrentHashMap = this.a;
        Object obj = concurrentHashMap.get(al0Var);
        if (obj != null) {
            return obj;
        }
        Object objB = et5Var.b();
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(al0Var, objB);
        if (objPutIfAbsent != null) {
            objB = objPutIfAbsent;
        }
        objB.getClass();
        return objB;
    }

    public final Object b(al0 al0Var) {
        al0Var.getClass();
        Object obj = c().get(al0Var);
        if (obj != null) {
            return obj;
        }
        w46.u("No instance for key ", al0Var);
        return null;
    }

    public final Map c() {
        return this.a;
    }

    public final Object d(al0 al0Var) {
        al0Var.getClass();
        return c().get(al0Var);
    }

    public final void e(al0 al0Var, Object obj) {
        al0Var.getClass();
        obj.getClass();
        c().put(al0Var, obj);
    }
}
