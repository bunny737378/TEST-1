package defpackage;

import j$.util.Collection;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class agc extends AbstractList implements RandomAccess, j67, Collection {
    public static final Object[] v;
    public static final agc w;
    public boolean q;
    public Object[] t;
    public int u;

    static {
        Object[] objArr = new Object[0];
        v = objArr;
        w = new agc(objArr, 0, false);
    }

    public agc(Object[] objArr, int i, boolean z) {
        this.q = z;
        this.t = objArr;
        this.u = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        d();
        if (i < 0 || i > (i2 = this.u)) {
            vbd.j(this.u, lra.t(i, "Index:", ", Size:"));
            return;
        }
        Object[] objArr = this.t;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        } else {
            Object[] objArr2 = new Object[bjb.c(objArr.length, 3, 2, 1, 10)];
            System.arraycopy(this.t, 0, objArr2, 0, i);
            System.arraycopy(this.t, i, objArr2, i + 1, this.u - i);
            this.t = objArr2;
        }
        this.t[i] = obj;
        this.u++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(java.util.Collection collection) {
        d();
        return super.addAll(collection);
    }

    public final void b(int i) {
        if (i < 0 || i >= this.u) {
            vbd.j(this.u, lra.t(i, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        super.clear();
    }

    public final void d() {
        if (this.q) {
            return;
        }
        vbd.i();
    }

    public final boolean e(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (!get(i).equals(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return e(obj);
        }
        List list = (List) obj;
        int i = this.u;
        if (i != list.size()) {
            return false;
        }
        if (!(obj instanceof agc)) {
            for (int i2 = 0; i2 < i; i2++) {
                if (!this.t[i2].equals(list.get(i2))) {
                    return false;
                }
            }
            return true;
        }
        agc agcVar = (agc) obj;
        for (int i3 = 0; i3 < i; i3++) {
            if (!this.t[i3].equals(agcVar.t[i3])) {
                return false;
            }
        }
        return true;
    }

    public final agc f(int i) {
        if (i >= this.u) {
            return new agc(i == 0 ? v : Arrays.copyOf(this.t, i), this.u, true);
        }
        vbd.q();
        return null;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        b(i);
        return this.t[i];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = this.u;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode = (iHashCode * 31) + this.t[i2].hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        d();
        b(i);
        Object[] objArr = this.t;
        Object obj = objArr[i];
        int i2 = this.u;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.u--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(java.util.Collection collection) {
        d();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(java.util.Collection collection) {
        d();
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        d();
        b(i);
        Object[] objArr = this.t;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.u;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, java.util.Collection collection) {
        d();
        return super.addAll(i, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        d();
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d();
        int i = this.u;
        Object[] objArrCopyOf = this.t;
        if (i == objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(this.t, bjb.c(objArrCopyOf.length, 3, 2, 1, 10));
            this.t = objArrCopyOf;
        }
        int i2 = this.u;
        this.u = i2 + 1;
        objArrCopyOf[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
