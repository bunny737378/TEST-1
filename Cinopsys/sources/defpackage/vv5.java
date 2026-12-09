package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class vv5 implements Iterator {
    public boolean q;
    public final vn3 t;
    public final Iterator u;

    public vv5(yv5 yv5Var, oe0 oe0Var) {
        this.t = new vn3((wn3) oe0Var.t);
        this.u = yv5Var.t.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.t.hasNext() || this.u.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.q) {
            vn3 vn3Var = this.t;
            if (vn3Var.hasNext()) {
                return (Map.Entry) vn3Var.next();
            }
            this.q = true;
        }
        return (Map.Entry) this.u.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.q) {
            this.u.remove();
        }
        this.t.remove();
    }
}
