package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c9e implements Iterator, ja3, zc7 {
    public byte q;
    public Object t;
    public ja3 u;

    public final RuntimeException b() {
        byte b = this.q;
        if (b == 4) {
            return new NoSuchElementException();
        }
        if (b == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + ((int) this.q));
    }

    public final void d(ja3 ja3Var, Object obj) {
        this.t = obj;
        this.q = (byte) 3;
        this.u = ja3Var;
        ja3Var.getClass();
    }

    @Override // defpackage.ja3
    public final void f(Object obj) {
        d26.N(obj);
        this.q = (byte) 4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b;
        while (true) {
            b = this.q;
            if (b != 0) {
                break;
            }
            this.q = (byte) 5;
            ja3 ja3Var = this.u;
            ja3Var.getClass();
            this.u = null;
            ja3Var.f(woi.a);
        }
        if (b == 1) {
            throw null;
        }
        if (b == 2 || b == 3) {
            return true;
        }
        if (b == 4) {
            return false;
        }
        throw b();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.q;
        if (b == 0 || b == 1) {
            if (hasNext()) {
                return next();
            }
            w46.b();
            return null;
        }
        if (b == 2) {
            this.q = (byte) 1;
            throw null;
        }
        if (b != 3) {
            throw b();
        }
        this.q = (byte) 0;
        Object obj = this.t;
        this.t = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.ja3
    public final yb3 s() {
        return ip4.q;
    }
}
