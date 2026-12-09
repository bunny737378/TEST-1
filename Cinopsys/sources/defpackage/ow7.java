package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class ow7 implements ListIterator, zc7 {
    public final pw7 q;
    public int t;
    public int u = -1;
    public int v;

    public ow7(pw7 pw7Var, int i) {
        this.q = pw7Var;
        this.t = i;
        this.v = ((AbstractList) pw7Var).modCount;
    }

    public final void a() {
        if (((AbstractList) this.q).modCount == this.v) {
            return;
        }
        ds.f();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.t;
        this.t = i + 1;
        pw7 pw7Var = this.q;
        pw7Var.add(i, obj);
        this.u = -1;
        this.v = ((AbstractList) pw7Var).modCount;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.t < this.q.t;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.t > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        int i = this.t;
        pw7 pw7Var = this.q;
        if (i >= pw7Var.t) {
            w46.b();
            return null;
        }
        this.t = i + 1;
        this.u = i;
        return pw7Var.q[i];
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.t;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        int i = this.t;
        if (i <= 0) {
            w46.b();
            return null;
        }
        int i2 = i - 1;
        this.t = i2;
        this.u = i2;
        return this.q.q[i2];
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.t - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.u;
        if (i == -1) {
            ds.r("Call next() or previous() before removing element from the iterator.");
            return;
        }
        pw7 pw7Var = this.q;
        pw7Var.d(i);
        this.t = this.u;
        this.u = -1;
        this.v = ((AbstractList) pw7Var).modCount;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.u;
        if (i != -1) {
            this.q.set(i, obj);
        } else {
            ds.r("Call next() or previous() before replacing element from the iterator.");
        }
    }
}
