package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class t1g implements Iterator, zc7 {
    public final zuf q;
    public final int t;
    public final a7e u;
    public final int v;
    public int w;

    public t1g(zuf zufVar, int i, wu5 wu5Var, a7e a7eVar) {
        this.q = zufVar;
        this.t = i;
        this.u = a7eVar;
        this.v = zufVar.z;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        throw null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
