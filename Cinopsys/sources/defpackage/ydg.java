package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final class ydg implements Collection, zc7, j$.util.Collection {
    public final q3a q = bsa.a();

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        return this.q.a(obj);
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        this.q.b();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.q.c(obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.q.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.q.g == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new s3a(this.q).iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        return this.q.h(obj);
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.q.h(collection);
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        return this.q.j(collection);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.q.g;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return bki.b0(this);
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return bki.c0(this, objArr);
    }
}
