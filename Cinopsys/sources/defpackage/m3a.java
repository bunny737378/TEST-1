package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class m3a implements ListIterator, zc7 {
    public final /* synthetic */ byte q;
    public final List t;
    public int u;

    public m3a(List list, int i, byte b) {
        this.q = b;
        switch (b) {
            case 1:
                this.t = list;
                this.u = i;
                break;
            default:
                this.t = list;
                this.u = i - 1;
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        byte b = this.q;
        List list = this.t;
        switch (b) {
            case 0:
                int i = this.u + 1;
                this.u = i;
                list.add(i, obj);
                break;
            default:
                list.add(this.u, obj);
                this.u++;
                break;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        List list = this.t;
        switch (b) {
            case 0:
                return this.u < list.size() - 1;
            default:
                return this.u < list.size();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.q) {
            case 0:
                return this.u >= 0;
            default:
                return this.u > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.q;
        List list = this.t;
        switch (b) {
            case 0:
                int i = this.u + 1;
                this.u = i;
                return list.get(i);
            default:
                int i2 = this.u;
                this.u = i2 + 1;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.q) {
            case 0:
                return this.u + 1;
            default:
                return this.u;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.q;
        List list = this.t;
        switch (b) {
            case 0:
                int i = this.u;
                this.u = i - 1;
                return list.get(i);
            default:
                int i2 = this.u - 1;
                this.u = i2;
                return list.get(i2);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.q) {
            case 0:
                return this.u;
            default:
                return this.u - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        byte b = this.q;
        List list = this.t;
        switch (b) {
            case 0:
                list.remove(this.u);
                this.u--;
                break;
            default:
                int i = this.u - 1;
                this.u = i;
                list.remove(i);
                break;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        byte b = this.q;
        List list = this.t;
        switch (b) {
            case 0:
                list.set(this.u, obj);
                break;
            default:
                list.set(this.u, obj);
                break;
        }
    }
}
