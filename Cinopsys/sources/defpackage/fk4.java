package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class fk4 implements b9e, gk4 {
    public final b9e a;
    public final int b;

    public fk4(b9e b9eVar, int i) {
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
        int i2 = this.b;
        int i3 = i2 + i;
        return i3 < 0 ? new pxg(this, i) : new rdg(this.a, i2, i3);
    }

    @Override // defpackage.gk4
    public final b9e b(int i) {
        int i2 = this.b + i;
        return i2 < 0 ? new fk4(this, i) : new fk4(this.a, i2);
    }

    @Override // defpackage.b9e
    public final Iterator iterator() {
        return new ek4(this);
    }
}
