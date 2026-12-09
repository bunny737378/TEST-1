package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class s3a implements ed7, Set, zc7 {
    public final q3a q;
    public final q3a t;

    public s3a(q3a q3aVar) {
        this.q = q3aVar;
        this.t = q3aVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.t.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        collection.getClass();
        q3a q3aVar = this.t;
        int i = q3aVar.g;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            q3aVar.g(it.next());
        }
        return i != q3aVar.g;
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
        if (obj == null || s3a.class != obj.getClass()) {
            return false;
        }
        return this.q.equals(((s3a) obj).q);
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.q.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.q.g == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new t02(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.t.h(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int iNumberOfTrailingZeros;
        collection.getClass();
        q3a q3aVar = this.t;
        int i = q3aVar.g;
        Iterator it = collection.iterator();
        while (true) {
            int i2 = 1;
            int i3 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int iHashCode = next != null ? next.hashCode() : 0;
            int i4 = (iHashCode ^ (iHashCode >>> 16)) * (-862048943);
            int i5 = i4 ^ (i4 >>> 16);
            int i6 = i5 & 127;
            int i7 = q3aVar.f;
            int i8 = (i5 >>> 7) & i7;
            while (true) {
                long[] jArr = q3aVar.a;
                int i9 = i8 >> 3;
                int i10 = (i8 & 7) << 3;
                long j = (jArr[i9] >>> i10) | ((jArr[i9 + i2] << (64 - i10)) & ((-i10) >> 63));
                long j2 = (((long) i6) * 72340172838076673L) ^ j;
                long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L);
                while (j3 != 0) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i8) & i7;
                    int i11 = i2;
                    if (e77.i(q3aVar.b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                    j3 &= j3 - 1;
                    i2 = i11;
                }
                int i12 = i2;
                if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i3 += 8;
                i8 = (i8 + i3) & i7;
                i2 = i12;
            }
            if (iNumberOfTrailingZeros >= 0) {
                q3aVar.i(iNumberOfTrailingZeros);
            }
        }
        return i != q3aVar.g;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        return this.t.j(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.q.g;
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
