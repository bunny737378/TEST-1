package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes3.dex */
public final class mgk implements Collection, zc7, j$.util.Collection {
    public final eg8 q;
    public final dgk t;
    public final dgk u;

    static {
        new mgk(new dgk(0, 2), new dgk(0, 1));
    }

    public mgk(dgk dgkVar, dgk dgkVar2) {
        long jH = nsh.h(dgkVar);
        eg8 eg8Var = new eg8(jH, nsh.h(dgkVar2));
        this.q = eg8Var;
        cgk cgkVar = dgk.Companion;
        this.t = nsh.e(cgkVar, jH);
        this.u = nsh.e(cgkVar, eg8Var.t);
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
        if (!(obj instanceof dgk)) {
            return false;
        }
        dgk dgkVar = (dgk) obj;
        return this.t.compareTo(dgkVar) <= 0 && dgkVar.compareTo(this.u) <= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof dgk) || !contains(obj)) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj instanceof mgk) {
            return this.q.equals(((mgk) obj).q);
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
        return new ja8(new fg8(eg8Var.q, eg8Var.t), (byte) 1);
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
