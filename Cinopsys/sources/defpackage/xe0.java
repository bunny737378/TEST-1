package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class xe0 implements Collection, Set, ad7, ed7, j$.util.Collection {
    public int[] q;
    public Object[] t;
    public int u;

    public xe0(int i) {
        this.q = qt.b;
        this.t = qt.d;
        if (i > 0) {
            this.q = new int[i];
            this.t = new Object[i];
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int iM;
        int i2 = this.u;
        if (obj == null) {
            iM = ual.M(this, null, 0);
            i = 0;
        } else {
            int iHashCode = obj.hashCode();
            i = iHashCode;
            iM = ual.M(this, obj, iHashCode);
        }
        if (iM >= 0) {
            return false;
        }
        int i3 = ~iM;
        int[] iArr = this.q;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.t;
            int[] iArr2 = new int[i4];
            this.q = iArr2;
            this.t = new Object[i4];
            if (i2 != this.u) {
                ds.f();
                return false;
            }
            if (iArr2.length != 0) {
                ze0.C0(0, iArr.length, 6, iArr, iArr2);
                ze0.D0(0, objArr.length, 6, objArr, this.t);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.q;
            int i5 = i3 + 1;
            ze0.y0(i5, i3, i2, iArr3, iArr3);
            Object[] objArr2 = this.t;
            ze0.z0(i5, i3, i2, objArr2, objArr2);
        }
        int i6 = this.u;
        if (i2 == i6) {
            int[] iArr4 = this.q;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.t[i3] = obj;
                this.u = i6 + 1;
                return true;
            }
        }
        ds.f();
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        int size = collection.size() + this.u;
        int i = this.u;
        int[] iArr = this.q;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.t;
            int[] iArr2 = new int[size];
            this.q = iArr2;
            this.t = new Object[size];
            if (i > 0) {
                ze0.C0(0, i, 6, iArr, iArr2);
                ze0.D0(0, this.u, 6, objArr, this.t);
            }
        }
        if (this.u != i) {
            ds.f();
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public final Object b(int i) {
        int i2 = this.u;
        Object[] objArr = this.t;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i3 = i2 - 1;
        int[] iArr = this.q;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                ze0.y0(i, i4, i2, iArr, iArr);
                Object[] objArr2 = this.t;
                ze0.z0(i, i4, i2, objArr2, objArr2);
            }
            this.t[i3] = null;
        } else {
            int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArr2 = new int[i5];
            this.q = iArr2;
            this.t = new Object[i5];
            if (i > 0) {
                ze0.C0(0, i, 6, iArr, iArr2);
                ze0.D0(0, i, 6, objArr, this.t);
            }
            if (i < i3) {
                int i6 = i + 1;
                ze0.y0(i, i6, i2, iArr, this.q);
                ze0.z0(i, i6, i2, objArr, this.t);
            }
        }
        if (i2 == this.u) {
            this.u = i3;
            return obj;
        }
        ds.f();
        return null;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.u;
        if (i != 0) {
            this.q = qt.b;
            this.t = qt.d;
            i = 0;
            this.u = 0;
        }
        if (i == 0) {
            return;
        }
        ds.f();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? ual.M(this, null, 0) : ual.M(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.u != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = this.u;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(this.t[i2])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.q;
        int i = this.u;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.u <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new pe0(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iM = obj == null ? ual.M(this, null, 0) : ual.M(this, obj, obj.hashCode());
        if (iM < 0) {
            return false;
        }
        b(iM);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int i = this.u - 1; -1 < i; i--) {
            if (!ql2.E0(collection, this.t[i])) {
                b(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.u;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        Object[] objArrK0 = dbg.k0(this.u, objArr);
        ze0.z0(0, 0, this.u, this.t, objArrK0);
        return objArrK0;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.u * 14);
        sb.append('{');
        int i = this.u;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.t[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return ze0.F0(this.t, 0, this.u);
    }
}
