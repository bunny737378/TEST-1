package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class tf5 implements Iterator, zc7 {
    public final Iterator q;
    public Iterator t;
    public byte u;
    public final /* synthetic */ uf5 v;

    public tf5(uf5 uf5Var) {
        this.v = uf5Var;
        this.q = uf5Var.a.iterator();
    }

    public final boolean a() {
        Iterator it;
        Iterator it2 = this.t;
        if (it2 != null && it2.hasNext()) {
            this.u = (byte) 1;
            return true;
        }
        do {
            Iterator it3 = this.q;
            if (!it3.hasNext()) {
                this.u = (byte) 2;
                this.t = null;
                return false;
            }
            Object next = it3.next();
            uf5 uf5Var = this.v;
            it = (Iterator) uf5Var.c.j(uf5Var.b.j(next));
        } while (!it.hasNext());
        this.t = it;
        this.u = (byte) 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.u;
        if (b == 1) {
            return true;
        }
        if (b == 2) {
            return false;
        }
        return a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.u;
        if (b == 2) {
            w46.b();
            return null;
        }
        if (b == 0 && !a()) {
            w46.b();
            return null;
        }
        this.u = (byte) 0;
        Iterator it = this.t;
        it.getClass();
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
