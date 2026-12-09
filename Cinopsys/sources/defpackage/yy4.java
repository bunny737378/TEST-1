package defpackage;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class yy4 implements aeg, zgc {
    public final HashMap a = new HashMap();
    public ArrayDeque b = new ArrayDeque();

    public final synchronized void a() {
        y74 y74Var = y74.u;
        fvg fvgVar = fvg.t;
        synchronized (this) {
            if (!this.a.containsKey(rn3.class)) {
                this.a.put(rn3.class, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.a.get(rn3.class)).put(fvgVar, y74Var);
        }
    }
}
