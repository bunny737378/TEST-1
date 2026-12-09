package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class aeb implements Iterator, zc7 {
    public final /* synthetic */ byte q = 0;
    public final Iterator t;

    public aeb(vdb vdbVar) {
        this.t = new ceb(vdbVar.q, vdbVar.u, (byte) 0);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        Iterator it = this.t;
        switch (b) {
            case 0:
                return ((ceb) it).hasNext();
            default:
                return it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.q;
        Iterator it = this.t;
        switch (b) {
            case 0:
                ceb cebVar = (ceb) it;
                return new cj8(cebVar.t, cebVar.a().a, (byte) 1);
            default:
                return (zwi) it.next();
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

    public aeb(ywi ywiVar) {
        this.t = ywiVar.B.iterator();
    }
}
