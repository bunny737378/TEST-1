package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ed5 implements Iterator, zc7 {
    public final Iterator q;
    public int t = -1;
    public Object u;
    public final /* synthetic */ fd5 v;

    public ed5(fd5 fd5Var) {
        this.v = fd5Var;
        this.q = fd5Var.a.iterator();
    }

    public final void a() {
        Object next;
        fd5 fd5Var;
        do {
            Iterator it = this.q;
            if (!it.hasNext()) {
                this.t = 0;
                return;
            } else {
                next = it.next();
                fd5Var = this.v;
            }
        } while (((Boolean) fd5Var.c.j(next)).booleanValue() != fd5Var.b);
        this.u = next;
        this.t = 1;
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
