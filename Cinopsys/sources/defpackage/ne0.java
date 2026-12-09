package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class ne0 implements Iterator {
    public boolean q;
    public int t;
    public final /* synthetic */ ue0 u;

    public ne0(ue0 ue0Var) {
        this.u = ue0Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.t < this.u.q;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.t;
        ue0 ue0Var = this.u;
        if (i == ue0Var.q) {
            w46.b();
            return null;
        }
        this.t = i + 1;
        this.q = false;
        return new me0(ue0Var, i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i = this.t - 1;
        if (this.q || i < 0) {
            vbd.q();
            return;
        }
        this.u.d(i << 1);
        this.t--;
        this.q = true;
    }
}
