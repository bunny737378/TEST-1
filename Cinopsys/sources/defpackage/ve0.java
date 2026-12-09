package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ve0 extends rrf implements Map {
    public oe0 v;
    public qe0 w;
    public se0 x;

    @Override // java.util.Map
    public final Set entrySet() {
        oe0 oe0Var = this.v;
        if (oe0Var != null) {
            return oe0Var;
        }
        oe0 oe0Var2 = new oe0(this, (byte) 1);
        this.v = oe0Var2;
        return oe0Var2;
    }

    @Override // java.util.Map
    public final Set keySet() {
        qe0 qe0Var = this.w;
        if (qe0Var != null) {
            return qe0Var;
        }
        qe0 qe0Var2 = new qe0(this);
        this.w = qe0Var2;
        return qe0Var2;
    }

    public final boolean l(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean m(Collection collection) {
        int i = this.u;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.u;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.u;
        int i = this.u;
        int[] iArr = this.q;
        if (iArr.length < size) {
            this.q = Arrays.copyOf(iArr, size);
            this.t = Arrays.copyOf(this.t, size << 1);
        }
        if (this.u != i) {
            ds.f();
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        se0 se0Var = this.x;
        if (se0Var != null) {
            return se0Var;
        }
        se0 se0Var2 = new se0(this);
        this.x = se0Var2;
        return se0Var2;
    }
}
