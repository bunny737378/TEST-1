package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class r5g implements ListIterator, zc7 {
    public final kzf q;
    public int t;
    public int u = -1;
    public w2 v;
    public int w;

    public r5g(kzf kzfVar, int i) {
        this.q = kzfVar;
        this.t = i - 1;
        this.v = tl8.q(kzfVar).c;
        this.w = tl8.r(kzfVar);
    }

    public final void a() {
        if (tl8.r(this.q) == this.w) {
            return;
        }
        ds.f();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.t + 1;
        kzf kzfVar = this.q;
        kzfVar.add(i, obj);
        this.u = -1;
        this.t++;
        this.v = tl8.q(kzfVar).c;
        this.w = tl8.r(kzfVar);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.t < this.v.b() - 1;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.t >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        int i = this.t + 1;
        this.u = i;
        tl8.V(i, this.v.b());
        Object obj = this.v.get(i);
        this.t = i;
        return obj;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.t + 1;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        tl8.V(this.t, this.v.b());
        int i = this.t;
        this.u = i;
        Object obj = this.v.get(i);
        this.t--;
        return obj;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.t;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.u;
        kzf kzfVar = this.q;
        kzfVar.remove(i);
        this.t--;
        this.u = -1;
        this.v = tl8.q(kzfVar).c;
        this.w = tl8.r(kzfVar);
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.u;
        if (i < 0) {
            ds.r("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
            return;
        }
        kzf kzfVar = this.q;
        kzfVar.set(i, obj);
        this.v = tl8.q(kzfVar).c;
        this.w = tl8.r(kzfVar);
    }
}
