package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b4a implements ed7, Set, zc7 {
    public final z3a q;
    public final z3a t;

    public b4a(z3a z3aVar) {
        this.q = z3aVar;
        this.t = z3aVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.t.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        z3a z3aVar = this.t;
        int i = z3aVar.d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            z3aVar.k(it.next());
        }
        return i != z3aVar.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.t.b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.q.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.q.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b4a.class != obj.getClass()) {
            return false;
        }
        return this.q.equals(((b4a) obj).q);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.q.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.q.g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new t02(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.t.l(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        z3a z3aVar = this.t;
        int i = z3aVar.d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            z3aVar.i(it.next());
        }
        return i != z3aVar.d;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[LOOP:0: B:5:0x0014->B:17:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x0056 A[EDGE_INSN: B:24:0x0056->B:18:0x0056 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x0053], SYNTHETIC] */
    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        z3a z3aVar = this.t;
        Object[] objArr = z3aVar.b;
        int i = z3aVar.d;
        long[] jArr = z3aVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (!ql2.E0(collection, objArr[i5])) {
                                z3aVar.m(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return i != z3aVar.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.q.d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return bki.c0(this, objArr);
    }

    public final String toString() {
        return this.q.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return bki.b0(this);
    }
}
