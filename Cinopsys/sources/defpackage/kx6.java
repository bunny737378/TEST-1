package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class kx6 extends j2 {
    public final w2 q;
    public final int t;
    public final int u;

    public kx6(w2 w2Var, int i, int i2) {
        this.q = w2Var;
        this.t = i;
        bf3.j(i, i2, w2Var.b());
        this.u = i2 - i;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.u;
    }

    @Override // java.util.List
    public final Object get(int i) {
        bf3.h(i, this.u);
        return this.q.get(this.t + i);
    }

    @Override // defpackage.j2, java.util.List
    public final List subList(int i, int i2) {
        bf3.j(i, i2, this.u);
        int i3 = this.t;
        return new kx6(this.q, i + i3, i3 + i2);
    }
}
