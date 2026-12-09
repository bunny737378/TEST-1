package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class k2d extends vx6 {
    public static final k2d z;
    public final transient nx6 y;

    static {
        fx6 fx6Var = nx6.t;
        z = new k2d(d2d.w, l5a.q);
    }

    public k2d(nx6 nx6Var, Comparator comparator) {
        super(comparator);
        this.y = nx6Var;
    }

    @Override // defpackage.rx6, defpackage.cx6
    public final nx6 b() {
        return this.y;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        int iV = v(obj, true);
        nx6 nx6Var = this.y;
        if (iV == nx6Var.size()) {
            return null;
        }
        return nx6Var.get(iV);
    }

    @Override // defpackage.cx6, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            try {
                if (Collections.binarySearch(this.y, obj, this.v) >= 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof t2a) {
            collection = ((t2a) collection).h();
        }
        Comparator comparator = this.v;
        if (!z6e.Y(comparator, collection) || collection.size() <= 1) {
            return super.containsAll(collection);
        }
        npi it = iterator();
        Iterator it2 = collection.iterator();
        fx6 fx6Var = (fx6) it;
        if (!fx6Var.hasNext()) {
            return false;
        }
        Object next = it2.next();
        Object next2 = fx6Var.next();
        while (true) {
            try {
                int iCompare = comparator.compare(next2, next);
                if (iCompare < 0) {
                    if (!fx6Var.hasNext()) {
                        return false;
                    }
                    next2 = fx6Var.next();
                } else if (iCompare == 0) {
                    if (!it2.hasNext()) {
                        return true;
                    }
                    next = it2.next();
                } else if (iCompare > 0) {
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }
    }

    @Override // defpackage.cx6
    public final int d(Object[] objArr) {
        return this.y.d(objArr);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return this.y.q().listIterator(0);
    }

    @Override // defpackage.cx6
    public final Object[] e() {
        return this.y.e();
    }

    @Override // defpackage.rx6, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        Object next;
        Object next2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (this.y.size() != set.size()) {
            return false;
        }
        if (isEmpty()) {
            return true;
        }
        Comparator comparator = this.v;
        if (!z6e.Y(comparator, set)) {
            return containsAll(set);
        }
        Iterator it = set.iterator();
        try {
            npi it2 = iterator();
            do {
                fx6 fx6Var = (fx6) it2;
                if (!fx6Var.hasNext()) {
                    return true;
                }
                next = fx6Var.next();
                next2 = it.next();
                if (next2 == null) {
                    return false;
                }
            } while (comparator.compare(next, next2) == 0);
            return false;
        } catch (ClassCastException | NoSuchElementException unused) {
            return false;
        }
    }

    @Override // defpackage.cx6
    public final int f() {
        return this.y.f();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        if (!isEmpty()) {
            return this.y.get(0);
        }
        w46.b();
        return null;
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        int iU = u(obj, true) - 1;
        if (iU == -1) {
            return null;
        }
        return this.y.get(iU);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        int iV = v(obj, false);
        nx6 nx6Var = this.y;
        if (iV == nx6Var.size()) {
            return null;
        }
        return nx6Var.get(iV);
    }

    @Override // defpackage.cx6
    public final int i() {
        return this.y.i();
    }

    @Override // defpackage.cx6
    public final boolean k() {
        return this.y.k();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    /* JADX INFO: renamed from: l */
    public final npi iterator() {
        return this.y.listIterator(0);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        if (isEmpty()) {
            w46.b();
            return null;
        }
        nx6 nx6Var = this.y;
        return nx6Var.get(nx6Var.size() - 1);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        int iU = u(obj, false) - 1;
        if (iU == -1) {
            return null;
        }
        return this.y.get(iU);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.y.size();
    }

    public final k2d t(int i, int i2) {
        nx6 nx6Var = this.y;
        if (i == 0 && i2 == nx6Var.size()) {
            return this;
        }
        Comparator comparator = this.v;
        return i < i2 ? new k2d(nx6Var.subList(i, i2), comparator) : vx6.r(comparator);
    }

    public final int u(Object obj, boolean z2) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.y, obj, this.v);
        if (iBinarySearch >= 0) {
            return z2 ? iBinarySearch + 1 : iBinarySearch;
        }
        return ~iBinarySearch;
    }

    public final int v(Object obj, boolean z2) {
        obj.getClass();
        int iBinarySearch = Collections.binarySearch(this.y, obj, this.v);
        if (iBinarySearch >= 0) {
            return z2 ? iBinarySearch : iBinarySearch + 1;
        }
        return ~iBinarySearch;
    }
}
