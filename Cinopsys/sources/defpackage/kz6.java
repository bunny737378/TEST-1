package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class kz6 implements Iterator, zc7 {
    public int q;
    public int t;
    public boolean u;

    public kz6(int i) {
        this.q = i;
    }

    public abstract Object a(int i);

    public abstract void b(int i);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.t < this.q;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        Object objA = a(this.t);
        this.t++;
        this.u = true;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.u) {
            p7b.o0("Call next() before removing an element.");
            throw null;
        }
        int i = this.t - 1;
        this.t = i;
        b(i);
        this.q--;
        this.u = false;
    }
}
