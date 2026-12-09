package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class fx6 extends npi implements ListIterator {
    public final int t;
    public int u;
    public final nx6 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx6(nx6 nx6Var, int i) {
        super((byte) 0);
        int size = nx6Var.size();
        qgl.z(i, size);
        this.t = size;
        this.u = i;
        this.v = nx6Var;
    }

    public final Object a(int i) {
        return this.v.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.u < this.t;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.u > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        int i = this.u;
        this.u = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.u;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            w46.b();
            return null;
        }
        int i = this.u - 1;
        this.u = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.u - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
