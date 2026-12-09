package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class of7 extends LinkedHashMap {
    public final b0 q;
    public final x5a t;
    public final byte u;

    public of7(b0 b0Var, x5a x5aVar) {
        super(10, 0.75f, true);
        this.q = b0Var;
        this.t = x5aVar;
        this.u = (byte) 10;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Object objJ;
        if (this.u == 0) {
            return this.q.j(obj);
        }
        synchronized (this) {
            objJ = super.get(obj);
            if (objJ == null) {
                objJ = this.q.j(obj);
                put(obj, objJ);
            }
        }
        return objJ;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) throws Throwable {
        entry.getClass();
        boolean z = super.size() > this.u;
        if (z) {
            this.t.j(entry.getValue());
        }
        return z;
    }
}
