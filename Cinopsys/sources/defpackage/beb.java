package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class beb implements Iterator, zc7 {
    public final /* synthetic */ byte q;
    public final ceb t;

    public beb(vdb vdbVar, byte b) {
        this.q = b;
        switch (b) {
            case 1:
                this.t = new ceb(vdbVar.q, vdbVar.u, (byte) 0);
                break;
            default:
                this.t = new ceb(vdbVar.q, vdbVar.u, (byte) 0);
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        ceb cebVar = this.t;
        switch (b) {
            case 0:
                break;
        }
        return cebVar.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.q;
        ceb cebVar = this.t;
        switch (b) {
            case 0:
                Object obj = cebVar.t;
                cebVar.a();
                return obj;
            default:
                return cebVar.a().a;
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
