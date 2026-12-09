package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class hii implements Iterator, zc7 {
    public Object[] q = fii.e.d;
    public int t;
    public int u;

    public final void a(Object[] objArr, int i, int i2) {
        this.q = objArr;
        this.t = i;
        this.u = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.u < this.t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
