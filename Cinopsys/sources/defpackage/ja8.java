package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class ja8 implements Iterator, zc7 {
    public final /* synthetic */ byte q;
    public final fg8 t;

    public /* synthetic */ ja8(fg8 fg8Var, byte b) {
        this.q = b;
        this.t = fg8Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        fg8 fg8Var = this.t;
        switch (b) {
            case 0:
                break;
        }
        return fg8Var.t;
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.q;
        fg8 fg8Var = this.t;
        switch (b) {
            case 0:
                ca8 ca8Var = ea8.Companion;
                long jNextLong = fg8Var.nextLong();
                ca8Var.getClass();
                return ca8.a(jNextLong);
            default:
                return nsh.e(dgk.Companion, fg8Var.nextLong());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }
}
