package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class hf6 implements ListIterator, zc7 {
    public final /* synthetic */ byte q;
    public int t;
    public int u;
    public int v;
    public final Object w;

    public hf6(nw7 nw7Var, int i) {
        this.q = (byte) 1;
        this.w = nw7Var;
        this.t = i;
        this.u = -1;
        this.v = ((AbstractList) nw7Var).modCount;
    }

    public final void a() {
        if (((AbstractList) ((nw7) this.w).w).modCount == this.v) {
            return;
        }
        ds.f();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                a();
                nw7 nw7Var = (nw7) this.w;
                int i = this.t;
                this.t = i + 1;
                nw7Var.add(i, obj);
                this.u = -1;
                this.v = ((AbstractList) nw7Var).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.q) {
            case 0:
                return this.t < this.v;
            default:
                return this.t < ((nw7) this.w).u;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.q) {
            case 0:
                return this.t > this.u;
            default:
                return this.t > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.q;
        Object obj = this.w;
        switch (b) {
            case 0:
                p3a p3aVar = ((jf6) obj).q;
                int i = this.t;
                this.t = i + 1;
                Object objH = p3aVar.h(i);
                objH.getClass();
                return (rr9) objH;
            default:
                a();
                int i2 = this.t;
                nw7 nw7Var = (nw7) obj;
                if (i2 >= nw7Var.u) {
                    w46.b();
                    return null;
                }
                this.t = i2 + 1;
                this.u = i2;
                return nw7Var.q[nw7Var.t + i2];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.q) {
            case 0:
                return this.t - this.u;
            default:
                return this.t;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.q;
        Object obj = this.w;
        switch (b) {
            case 0:
                p3a p3aVar = ((jf6) obj).q;
                int i = this.t - 1;
                this.t = i;
                Object objH = p3aVar.h(i);
                objH.getClass();
                return (rr9) objH;
            default:
                a();
                int i2 = this.t;
                if (i2 <= 0) {
                    w46.b();
                    return null;
                }
                int i3 = i2 - 1;
                this.t = i3;
                this.u = i3;
                nw7 nw7Var = (nw7) obj;
                return nw7Var.q[nw7Var.t + i3];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.q) {
            case 0:
                return (this.t - this.u) - 1;
            default:
                return this.t - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                nw7 nw7Var = (nw7) this.w;
                a();
                int i = this.u;
                if (i == -1) {
                    ds.r("Call next() or previous() before removing element from the iterator.");
                    return;
                }
                nw7Var.d(i);
                this.t = this.u;
                this.u = -1;
                this.v = ((AbstractList) nw7Var).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                a();
                int i = this.u;
                if (i != -1) {
                    ((nw7) this.w).set(i, obj);
                    return;
                } else {
                    ds.r("Call next() or previous() before replacing element from the iterator.");
                    return;
                }
        }
    }

    public hf6(jf6 jf6Var, int i, int i2, int i3) {
        this.q = (byte) 0;
        this.w = jf6Var;
        this.t = i;
        this.u = i2;
        this.v = i3;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hf6(jf6 jf6Var, int i, int i2) {
        this(jf6Var, (i2 & 1) != 0 ? 0 : i, 0, jf6Var.q.b);
        this.q = (byte) 0;
    }
}
