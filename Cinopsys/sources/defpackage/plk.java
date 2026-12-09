package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class plk implements Iterator {
    public final rkk q;
    public int t;
    public int u;
    public final /* synthetic */ qlk v;

    public /* synthetic */ plk(qlk qlkVar, rkk rkkVar, int i) {
        this.v = qlkVar;
        this.q = rkkVar;
        int i2 = i & 31;
        this.t = i2;
        this.u = i >>> (i2 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.t >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.t;
        qlk qlkVar = this.v;
        rn3 rn3Var = qlkVar.b;
        int iJ0 = rn3Var.j0();
        Object objCast = this.q.b.cast(i >= iJ0 ? qlkVar.c.n0(i - iJ0) : rn3Var.n0(i));
        int i2 = this.u;
        if (i2 == 0) {
            this.t = -1;
            return objCast;
        }
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i2) + 1;
        this.u >>>= iNumberOfTrailingZeros;
        this.t += iNumberOfTrailingZeros;
        return objCast;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
