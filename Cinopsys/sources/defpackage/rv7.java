package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class rv7 implements Iterator {
    public final CharSequence q;
    public final qv7 t;
    public int u = 0;
    public wv7 v = null;

    public rv7(CharSequence charSequence, qv7 qv7Var) {
        this.q = charSequence;
        this.t = qv7Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.u < this.q.length();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        wv7 wv7Var = this.v;
        if (wv7Var == null) {
            qv7 qv7Var = this.t;
            if (!qv7Var.hasNext()) {
                int length = this.q.length();
                wpc wpcVar = new wpc(this.u, length, (byte) 6);
                this.u = length;
                return wpcVar;
            }
            if (!qv7Var.hasNext()) {
                w46.b();
                return null;
            }
            wv7 wv7Var2 = qv7Var.t;
            qv7Var.t = null;
            this.v = wv7Var2;
            wv7Var = wv7Var2;
        }
        int i = this.u;
        int i2 = wv7Var.t;
        if (i < i2) {
            wpc wpcVar2 = new wpc(i, i2, (byte) 6);
            this.u = i2;
            return wpcVar2;
        }
        this.u = wv7Var.u;
        this.v = null;
        return wv7Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("remove");
    }
}
