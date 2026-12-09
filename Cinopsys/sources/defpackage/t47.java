package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class t47 implements Iterator, zc7 {
    public final int q;
    public final int t;
    public boolean u;
    public int v;

    public t47(int i, int i2, int i3) {
        this.q = i3;
        this.t = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.u = z;
        this.v = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.u;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i = this.v;
        if (i != this.t) {
            this.v = this.q + i;
            return i;
        }
        if (this.u) {
            this.u = false;
            return i;
        }
        w46.b();
        return 0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
