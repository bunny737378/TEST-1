package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class g4a implements List, bd7 {
    public final h4a q;

    public g4a(h4a h4aVar) {
        this.q = h4aVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.q.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        h4a h4aVar = this.q;
        return h4aVar.f(h4aVar.u, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.q.i();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.q.j(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.q.j(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        i4a.a(i, this);
        return this.q.q[i];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.q.k(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.q.u == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new m3a(this, 0, (byte) 1);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        h4a h4aVar = this.q;
        Object[] objArr = h4aVar.q;
        for (int i = h4aVar.u - 1; i >= 0; i--) {
            if (e77.i(obj, objArr[i])) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new m3a(this, 0, (byte) 1);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        i4a.a(i, this);
        return this.q.m(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        h4a h4aVar = this.q;
        int i = h4aVar.u;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            h4aVar.l(it.next());
        }
        return i != h4aVar.u;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        h4a h4aVar = this.q;
        int i = h4aVar.u;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(h4aVar.q[i2])) {
                h4aVar.m(i2);
            }
        }
        return i != h4aVar.u;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        i4a.a(i, this);
        Object[] objArr = this.q.q;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.q.u;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        i4a.b(i, i2, this);
        return new o3a(this, i, i2, (byte) 1);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return bki.b0(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return bki.c0(this, objArr);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        this.q.a(i, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new m3a(this, i, (byte) 1);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return this.q.f(i, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.q.l(obj);
    }
}
