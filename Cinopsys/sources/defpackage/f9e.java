package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class f9e implements Iterator, zc7 {
    public final /* synthetic */ byte q;
    public final Object t;
    public boolean u;

    public f9e(Object obj, byte b) {
        this.q = b;
        switch (b) {
            case 1:
                this.t = obj;
                break;
            default:
                this.t = obj;
                this.u = true;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.q) {
            case 0:
                return this.u;
            default:
                return !this.u;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                if (this.u) {
                    this.u = false;
                    return obj;
                }
                w46.b();
                return null;
            default:
                if (this.u) {
                    w46.b();
                    return null;
                }
                this.u = true;
                return obj;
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
}
