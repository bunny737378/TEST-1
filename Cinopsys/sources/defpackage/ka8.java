package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes3.dex */
public final class ka8 implements Collection, zc7, j$.util.Collection {
    public static final /* synthetic */ int v = 0;
    public final eg8 q;
    public final ea8 t;
    public final ea8 u;

    static {
        new ka8(new ea8(1970, 1, 2), new ea8(1970, 1, 1));
    }

    public ka8(ea8 ea8Var, ea8 ea8Var2) {
        ea8Var2.getClass();
        long epochDay = ea8Var.q.toEpochDay();
        eg8 eg8Var = new eg8(epochDay, ea8Var2.q.toEpochDay());
        this.q = eg8Var;
        ea8.Companion.getClass();
        this.t = ca8.a(epochDay);
        this.u = ca8.a(eg8Var.t);
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof ea8)) {
            return false;
        }
        ea8 ea8Var = (ea8) obj;
        return this.t.compareTo(ea8Var) <= 0 && ea8Var.compareTo(this.u) <= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof ea8) || !contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof ka8) {
            return this.q.equals(((ka8) obj).q);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.q.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.t.compareTo(this.u) > 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        eg8 eg8Var = this.q;
        return new ja8(new fg8(eg8Var.q, eg8Var.t), (byte) 0);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return lyb.v(this.q);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return bki.c0(this, objArr);
    }

    public final String toString() {
        return this.t + ".." + this.u;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return bki.b0(this);
    }
}
