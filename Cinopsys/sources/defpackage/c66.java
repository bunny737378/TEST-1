package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class c66 implements Iterator, zc7 {
    public final zuf q;
    public final int t;
    public int u;
    public final int v;

    public c66(zuf zufVar, int i, int i2) {
        this.q = zufVar;
        this.t = i2;
        this.u = i;
        this.v = zufVar.z;
        if (zufVar.y) {
            bvf.e();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.u < this.t;
    }

    @Override // java.util.Iterator
    public final Object next() {
        zuf zufVar = this.q;
        int i = zufVar.z;
        int i2 = this.v;
        if (i != i2) {
            bvf.e();
        }
        int i3 = this.u;
        this.u = zufVar.q[(i3 * 5) + 3] + i3;
        return new avf(zufVar, i3, i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
