package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class mca implements Iterator {
    public xba q;
    public final wyg t;

    public mca(xba xbaVar, wyg wygVar) {
        this.q = xbaVar;
        this.t = wygVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        xba xbaVar = this.q;
        return (xbaVar == null || xbaVar == this.t) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        xba xbaVar = this.q;
        this.q = xbaVar.e;
        return xbaVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("remove");
    }
}
