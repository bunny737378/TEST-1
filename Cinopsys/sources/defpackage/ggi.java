package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ggi implements Iterator, zc7 {
    public final Iterator q;
    public final /* synthetic */ hgi t;

    public ggi(hgi hgiVar) {
        this.t = hgiVar;
        this.q = hgiVar.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.q.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.t.b.j(this.q.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
