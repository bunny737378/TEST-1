package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class n3a implements List, bd7 {
    public final p3a q;

    public n3a(p3a p3aVar) {
        this.q = p3aVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.q.b(obj);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        p3a p3aVar = this.q;
        if (i < 0 || i > p3aVar.b) {
            p7b.p0("Index " + i + " must be in 0.." + p3aVar.b);
            throw null;
        }
        int i2 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size() + p3aVar.b;
        Object[] objArr = p3aVar.a;
        if (objArr.length < size) {
            p3aVar.o(size, objArr);
        }
        Object[] objArr2 = p3aVar.a;
        if (i != p3aVar.b) {
            ze0.z0(collection.size() + i, i, p3aVar.b, objArr2, objArr2);
        }
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                bn1.b0();
                throw null;
            }
            objArr2[i2 + i] = obj;
            i2 = i3;
        }
        p3aVar.b = collection.size() + p3aVar.b;
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.q.e();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.q.f(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.q.f(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        rka.a(i, this);
        return this.q.h(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return this.q.i(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.q.j();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new m3a(this, 0, (byte) 0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        p3a p3aVar = this.q;
        Object[] objArr = p3aVar.a;
        int i = p3aVar.b - 1;
        if (obj == null) {
            while (-1 < i) {
                if (objArr[i] == null) {
                    return i;
                }
                i--;
            }
        } else {
            while (-1 < i) {
                if (obj.equals(objArr[i])) {
                    return i;
                }
                i--;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new m3a(this, 0, (byte) 0);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        rka.a(i, this);
        return this.q.m(i);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        p3a p3aVar = this.q;
        int i = p3aVar.b;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            p3aVar.l(it.next());
        }
        return i != p3aVar.b;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        p3a p3aVar = this.q;
        int i = p3aVar.b;
        Object[] objArr = p3aVar.a;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!collection.contains(objArr[i2])) {
                p3aVar.m(i2);
            }
        }
        return i != p3aVar.b;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        rka.a(i, this);
        return this.q.p(i, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.q.b;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        rka.b(i, i2, this);
        return new o3a(this, i, i2, (byte) 0);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return bki.c0(this, objArr);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        this.q.a(i, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new m3a(this, i, (byte) 0);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return bki.b0(this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.q.l(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        p3a p3aVar = this.q;
        int i = p3aVar.b;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            p3aVar.b(it.next());
        }
        return i != p3aVar.b;
    }
}
