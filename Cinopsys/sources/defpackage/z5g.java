package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class z5g implements Iterator, zc7 {
    public final qzf q;
    public final Iterator t;
    public Object u;
    public Object v;
    public int w;

    public z5g(qzf qzfVar, Iterator it) {
        this.q = qzfVar;
        this.t = it;
        this.w = ((a6g) xyf.g(qzfVar.q, qzfVar)).d;
        this.u = this.v;
        this.v = it.hasNext() ? it.next() : null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.v != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        qzf qzfVar = this.q;
        if (((a6g) xyf.g(qzfVar.q, qzfVar)).d != this.w) {
            ds.f();
            return null;
        }
        this.u = this.v;
        Iterator it = this.t;
        this.v = it.hasNext() ? it.next() : null;
        Object obj = this.u;
        if (obj != null) {
            return obj;
        }
        w46.q();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        qzf qzfVar = this.q;
        if (((a6g) xyf.g(qzfVar.q, qzfVar)).d != this.w) {
            ds.f();
            return;
        }
        Object obj = this.u;
        if (obj == null) {
            w46.q();
            return;
        }
        qzfVar.remove(obj);
        this.u = null;
        this.w = ((a6g) xyf.g(qzfVar.q, qzfVar)).d;
    }
}
