package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class usk implements Iterator {
    public final Iterator q;

    public usk(wsk wskVar) {
        this.q = wskVar.q.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.q.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (String) this.q.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
