package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a2 implements Iterator, zc7 {
    public byte q;
    public Object t;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        if (b == 0) {
            this.q = (byte) 3;
            a();
            return this.q == 1;
        }
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        ds.i("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.q;
        if (b == 1) {
            this.q = (byte) 0;
            return this.t;
        }
        if (b != 2) {
            this.q = (byte) 3;
            a();
            if (this.q == 1) {
                this.q = (byte) 0;
                return this.t;
            }
        }
        w46.b();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
