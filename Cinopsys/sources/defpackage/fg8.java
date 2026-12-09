package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class fg8 implements Iterator, zc7 {
    public final long q;
    public boolean t;
    public long u;

    public fg8(long j, long j2) {
        this.q = j2;
        boolean z = j <= j2;
        this.t = z;
        this.u = z ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.t;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Long.valueOf(nextLong());
    }

    public final long nextLong() {
        long j = this.u;
        if (j != this.q) {
            this.u = 1 + j;
            return j;
        }
        if (this.t) {
            this.t = false;
            return j;
        }
        w46.b();
        return 0L;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
