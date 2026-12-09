package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class pxg implements b9e, gk4 {
    public final b9e a;
    public final int b;

    public pxg(b9e b9eVar, int i) {
        this.a = b9eVar;
        this.b = i;
        if (i >= 0) {
            return;
        }
        qp3.e(i, 46, "count must be non-negative, but was ");
        throw null;
    }

    @Override // defpackage.gk4
    public final b9e a(int i) {
        return i >= this.b ? this : new pxg(this.a, i);
    }

    @Override // defpackage.gk4
    public final b9e b(int i) {
        int i2 = this.b;
        return i >= i2 ? sp4.a : new rdg(this.a, i, i2);
    }

    @Override // defpackage.b9e
    public final Iterator iterator() {
        return new oz6(this);
    }
}
