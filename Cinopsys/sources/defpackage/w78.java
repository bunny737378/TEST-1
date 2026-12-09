package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class w78 implements ListIterator {
    public boolean q;
    public final /* synthetic */ ListIterator t;
    public final /* synthetic */ x78 u;

    public w78(x78 x78Var, ListIterator listIterator) {
        this.t = listIterator;
        this.u = x78Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        ListIterator listIterator = this.t;
        listIterator.add(obj);
        listIterator.previous();
        this.q = false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.t.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.t.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        ListIterator listIterator = this.t;
        if (listIterator.hasPrevious()) {
            this.q = true;
            return listIterator.previous();
        }
        w46.b();
        return null;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.u.d(this.t.nextIndex());
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        ListIterator listIterator = this.t;
        if (listIterator.hasNext()) {
            this.q = true;
            return listIterator.next();
        }
        w46.b();
        return null;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return nextIndex() - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        qgl.B("no calls to next() since the last call to remove()", this.q);
        this.t.remove();
        this.q = false;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        qgl.C(this.q);
        this.t.set(obj);
    }
}
