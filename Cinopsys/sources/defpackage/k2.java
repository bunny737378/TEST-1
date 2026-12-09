package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class k2 implements ListIterator, zc7 {
    public final /* synthetic */ byte q;
    public int t;
    public int u;

    public /* synthetic */ k2(int i, int i2, byte b) {
        this.q = b;
        this.t = i;
        this.u = i2;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.q) {
            case 0:
                return this.t < this.u;
            default:
                return this.t < this.u;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.q) {
            case 0:
                return this.t > 0;
            default:
                return this.t > 0;
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.q) {
            case 0:
                break;
        }
        return this.t;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.q) {
            case 0:
                i = this.t;
                break;
            default:
                i = this.t;
                break;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
