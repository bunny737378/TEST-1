package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class nw7 extends r2 implements RandomAccess, Serializable {
    public Object[] q;
    public final int t;
    public int u;
    public final nw7 v;
    public final pw7 w;

    public nw7(Object[] objArr, int i, int i2, nw7 nw7Var, pw7 pw7Var) {
        objArr.getClass();
        pw7Var.getClass();
        this.q = objArr;
        this.t = i;
        this.u = i2;
        this.v = nw7Var;
        this.w = pw7Var;
        ((AbstractList) this).modCount = ((AbstractList) pw7Var).modCount;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        p();
        o();
        int i2 = this.u;
        if (i < 0 || i > i2) {
            ds.l(bjb.i(i, i2, "index: ", ", size: "));
        } else {
            m(this.t + i, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        p();
        o();
        int i2 = this.u;
        if (i < 0 || i > i2) {
            ds.l(bjb.i(i, i2, "index: ", ", size: "));
            return false;
        }
        int size = collection.size();
        l(this.t + i, collection, size);
        return size > 0;
    }

    @Override // defpackage.r2
    public final int b() {
        o();
        return this.u;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        p();
        o();
        r(this.t, this.u);
    }

    @Override // defpackage.r2
    public final Object d(int i) {
        p();
        o();
        int i2 = this.u;
        if (i >= 0 && i < i2) {
            return q(this.t + i);
        }
        ds.l(bjb.i(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        o();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.q;
            int i = this.u;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (e77.i(objArr[this.t + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        o();
        int i2 = this.u;
        if (i >= 0 && i < i2) {
            return this.q[this.t + i];
        }
        ds.l(bjb.i(i, i2, "index: ", ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        o();
        Object[] objArr = this.q;
        int i = this.u;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[this.t + i2];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        o();
        for (int i = 0; i < this.u; i++) {
            if (e77.i(this.q[this.t + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        o();
        return this.u == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void l(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        pw7 pw7Var = this.w;
        nw7 nw7Var = this.v;
        if (nw7Var != null) {
            nw7Var.l(i, collection, i2);
        } else {
            pw7 pw7Var2 = pw7.v;
            pw7Var.l(i, collection, i2);
        }
        this.q = pw7Var.q;
        this.u += i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        o();
        for (int i = this.u - 1; i >= 0; i--) {
            if (e77.i(this.q[this.t + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        o();
        int i2 = this.u;
        if (i >= 0 && i <= i2) {
            return new hf6(this, i);
        }
        ds.l(bjb.i(i, i2, "index: ", ", size: "));
        return null;
    }

    public final void m(int i, Object obj) {
        ((AbstractList) this).modCount++;
        pw7 pw7Var = this.w;
        nw7 nw7Var = this.v;
        if (nw7Var != null) {
            nw7Var.m(i, obj);
        } else {
            pw7 pw7Var2 = pw7.v;
            pw7Var.m(i, obj);
        }
        this.q = pw7Var.q;
        this.u++;
    }

    public final void o() {
        if (((AbstractList) this.w).modCount == ((AbstractList) this).modCount) {
            return;
        }
        ds.f();
    }

    public final void p() {
        if (this.w.u) {
            vbd.i();
        }
    }

    public final Object q(int i) {
        Object objQ;
        ((AbstractList) this).modCount++;
        nw7 nw7Var = this.v;
        if (nw7Var != null) {
            objQ = nw7Var.q(i);
        } else {
            pw7 pw7Var = pw7.v;
            objQ = this.w.q(i);
        }
        this.u--;
        return objQ;
    }

    public final void r(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        nw7 nw7Var = this.v;
        if (nw7Var != null) {
            nw7Var.r(i, i2);
        } else {
            pw7 pw7Var = pw7.v;
            this.w.r(i, i2);
        }
        this.u -= i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        p();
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
        p();
        o();
        return s(this.t, this.u, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        p();
        o();
        return s(this.t, this.u, collection, true) > 0;
    }

    public final int s(int i, int i2, Collection collection, boolean z) {
        int iS;
        nw7 nw7Var = this.v;
        if (nw7Var != null) {
            iS = nw7Var.s(i, i2, collection, z);
        } else {
            pw7 pw7Var = pw7.v;
            iS = this.w.s(i, i2, collection, z);
        }
        if (iS > 0) {
            ((AbstractList) this).modCount++;
        }
        this.u -= iS;
        return iS;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        p();
        o();
        int i2 = this.u;
        if (i < 0 || i >= i2) {
            ds.l(bjb.i(i, i2, "index: ", ", size: "));
            return null;
        }
        Object[] objArr = this.q;
        int i3 = this.t;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        e9e.h(i, i2, this.u);
        return new nw7(this.q, this.t + i, i2 - i, this, this.w);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        o();
        int length = objArr.length;
        int i = this.u;
        Object[] objArr2 = this.q;
        int i2 = this.t;
        if (length < i) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            objArrCopyOfRange.getClass();
            return objArrCopyOfRange;
        }
        ze0.z0(0, i2, i + i2, objArr2, objArr);
        int i3 = this.u;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        o();
        return bn1.Z(this.q, this.t, this.u, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        p();
        o();
        m(this.t + this.u, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        o();
        Object[] objArr = this.q;
        int i = this.u;
        int i2 = this.t;
        return ze0.F0(objArr, i2, i + i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        p();
        o();
        int size = collection.size();
        l(this.t + this.u, collection, size);
        return size > 0;
    }
}
