package defpackage;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class qe0 implements Set {
    public final /* synthetic */ ve0 q;

    public qe0(ve0 ve0Var) {
        this.q = ve0Var;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.q.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.q.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.q.l(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        ve0 ve0Var = this.q;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            return ve0Var.u == set.size() && ve0Var.l(set);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        ve0 ve0Var = this.q;
        int iHashCode = 0;
        for (int i = ve0Var.u - 1; i >= 0; i--) {
            Object objF = ve0Var.f(i);
            iHashCode += objF == null ? 0 : objF.hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.q.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new pe0(this.q);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        ve0 ve0Var = this.q;
        int iC = ve0Var.c(obj);
        if (iC < 0) {
            return false;
        }
        ve0Var.g(iC);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.q.m(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        ve0 ve0Var = this.q;
        int i = ve0Var.u;
        for (int i2 = i - 1; i2 >= 0; i2--) {
            if (!collection.contains(ve0Var.f(i2))) {
                ve0Var.g(i2);
            }
        }
        return i != ve0Var.u;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.q.u;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        ve0 ve0Var = this.q;
        int i = ve0Var.u;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = ve0Var.f(i2);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        ve0 ve0Var = this.q;
        int i = ve0Var.u;
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = ve0Var.f(i2);
        }
        return objArr;
    }
}
