package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class h2 extends g2 implements ListIterator {
    public final /* synthetic */ j2 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(j2 j2Var, int i) {
        super(j2Var);
        this.v = j2Var;
        int iB = j2Var.b();
        if (i < 0 || i > iB) {
            ds.l(bjb.i(i, iB, "index: ", ", size: "));
            throw null;
        }
        this.t = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.t > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.t;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            w46.b();
            return null;
        }
        int i = this.t - 1;
        this.t = i;
        return this.v.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.t - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
