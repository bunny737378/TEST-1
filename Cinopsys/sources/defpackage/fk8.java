package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final class fk8 implements Map, zc7 {
    public final y3a q;
    public qs4 t;
    public qs4 u;
    public rwi v;

    public fk8(y3a y3aVar) {
        this.q = y3aVar;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.q.c(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.q.d(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        qs4 qs4Var = this.t;
        if (qs4Var != null) {
            return qs4Var;
        }
        qs4 qs4Var2 = new qs4(this.q, (byte) 0);
        this.t = qs4Var2;
        return qs4Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fk8.class != obj.getClass()) {
            return false;
        }
        return this.q.equals(((fk8) obj).q);
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.q.g(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.q.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.q.i();
    }

    @Override // java.util.Map
    public final Set keySet() {
        qs4 qs4Var = this.u;
        if (qs4Var != null) {
            return qs4Var;
        }
        qs4 qs4Var2 = new qs4(this.q, (byte) 1);
        this.u = qs4Var2;
        return qs4Var2;
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.q.e;
    }

    public final String toString() {
        return this.q.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        rwi rwiVar = this.v;
        if (rwiVar != null) {
            return rwiVar;
        }
        rwi rwiVar2 = new rwi(this.q);
        this.v = rwiVar2;
        return rwiVar2;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
