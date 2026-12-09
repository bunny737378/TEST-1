package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class pw7 extends r2 implements RandomAccess, Serializable {
    public static final pw7 v;
    public Object[] q;
    public int t;
    public boolean u;

    static {
        pw7 pw7Var = new pw7(0);
        pw7Var.u = true;
        v = pw7Var;
    }

    public pw7(int i) {
        if (i >= 0) {
            this.q = new Object[i];
        } else {
            ds.i("capacity must be non-negative.");
            throw null;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        o();
        int i2 = this.t;
        if (i < 0 || i > i2) {
            ds.l(bjb.i(i, i2, "index: ", ", size: "));
            return;
        }
        ((AbstractList) this).modCount++;
        p(i, 1);
        this.q[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        o();
        int i2 = this.t;
        if (i < 0 || i > i2) {
            ds.l(bjb.i(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        l(i, collection, size);
        return size > 0;
    }

    @Override // defpackage.r2
    public final int b() {
        return this.t;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        o();
        r(0, this.t);
    }

    @Override // defpackage.r2
    public final Object d(int i) {
        o();
        int i2 = this.t;
        if (i >= 0 && i < i2) {
            return q(i);
        }
        ds.l(bjb.i(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.q;
            int i = this.t;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (e77.i(objArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.t;
        if (i >= 0 && i < i2) {
            return this.q[i];
        }
        ds.l(bjb.i(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.q;
        int i = this.t;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.t; i++) {
            if (e77.i(this.q[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.t == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void l(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        p(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.q[i + i3] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.t - 1; i >= 0; i--) {
            if (e77.i(this.q[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        int i2 = this.t;
        if (i >= 0 && i <= i2) {
            return new ow7(this, i);
        }
        ds.l(bjb.i(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void m(int i, Object obj) {
        ((AbstractList) this).modCount++;
        p(i, 1);
        this.q[i] = obj;
    }

    public final void o() {
        if (this.u) {
            vbd.i();
        }
    }

    public final void p(int i, int i2) {
        int i3 = this.t + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArrCopyOf = this.q;
        if (i3 > objArrCopyOf.length) {
            int length = objArrCopyOf.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
            this.q = objArrCopyOf;
        }
        ze0.z0(i + i2, i, this.t, objArrCopyOf, objArrCopyOf);
        this.t += i2;
    }

    public final Object q(int i) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.q;
        Object obj = objArr[i];
        ze0.z0(i, i + 1, this.t, objArr, objArr);
        Object[] objArr2 = this.q;
        int i2 = this.t - 1;
        objArr2.getClass();
        objArr2[i2] = null;
        this.t--;
        return obj;
    }

    public final void r(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        Object[] objArr = this.q;
        ze0.z0(i, i + i2, this.t, objArr, objArr);
        Object[] objArr2 = this.q;
        int i3 = this.t;
        bn1.V(objArr2, i3 - i2, i3);
        this.t -= i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        o();
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        d(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        o();
        return s(0, this.t, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        o();
        return s(0, this.t, collection, true) > 0;
    }

    public final int s(int i, int i2, Collection collection, boolean z) {
        Object[] objArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr = this.q;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(objArr[i5]) == z) {
                Object[] objArr2 = this.q;
                i3++;
                objArr2[i4 + i] = objArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        ze0.z0(i + i4, i2 + i, this.t, objArr, objArr);
        Object[] objArr3 = this.q;
        int i7 = this.t;
        bn1.V(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.t -= i6;
        return i6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        o();
        int i2 = this.t;
        if (i < 0 || i >= i2) {
            ds.l(bjb.i(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.q;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        e9e.h(i, i2, this.t);
        return new nw7(this.q, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.t;
        Object[] objArr2 = this.q;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, 0, i, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        ze0.z0(0, 0, i, objArr2, objArr);
        int i2 = this.t;
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return bn1.Z(this.q, 0, this.t, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        o();
        int i = this.t;
        ((AbstractList) this).modCount++;
        p(i, 1);
        this.q[i] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return ze0.F0(this.q, 0, this.t);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        o();
        int size = collection.size();
        l(this.t, collection, size);
        return size > 0;
    }
}
