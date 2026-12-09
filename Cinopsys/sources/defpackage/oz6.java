package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class oz6 implements Iterator, zc7 {
    public final /* synthetic */ byte q = 0;
    public int t;
    public final Iterator u;

    public oz6(pxg pxgVar) {
        this.t = pxgVar.b;
        this.u = pxgVar.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.q) {
            case 0:
                return this.u.hasNext();
            default:
                return this.t > 0 && this.u.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.q) {
            case 0:
                int i = this.t;
                this.t = i + 1;
                if (i >= 0) {
                    return new mz6(i, this.u.next());
                }
                bn1.b0();
                throw null;
            default:
                int i2 = this.t;
                if (i2 != 0) {
                    this.t = i2 - 1;
                    return this.u.next();
                }
                w46.b();
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public oz6(Iterator it) {
        it.getClass();
        this.u = it;
    }
}
