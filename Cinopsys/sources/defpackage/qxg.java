package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class qxg implements Iterator, zc7 {
    public final Iterator q;
    public int t = -1;
    public Object u;
    public final /* synthetic */ td4 v;

    public qxg(td4 td4Var) {
        this.v = td4Var;
        this.q = td4Var.b.iterator();
    }

    public final void a() {
        Iterator it = this.q;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) this.v.c.j(next)).booleanValue()) {
                this.t = 1;
                this.u = next;
                return;
            }
        }
        this.t = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.t == -1) {
            a();
        }
        return this.t == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.t == -1) {
            a();
        }
        if (this.t == 0) {
            w46.b();
            return null;
        }
        Object obj = this.u;
        this.u = null;
        this.t = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
