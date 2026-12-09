package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class en7 extends wr9 {
    public final fd7 q;
    public final bn7 t;
    public final dsa u;
    public final boolean v;

    public en7(fd7 fd7Var, bn7 bn7Var, dsa dsaVar, boolean z) {
        this.q = fd7Var;
        this.t = bn7Var;
        this.u = dsaVar;
        this.v = z;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new hn7(this.q, this.t, this.u, this.v);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        hn7 hn7Var = (hn7) rr9Var;
        hn7Var.G = this.q;
        hn7Var.H = this.t;
        dsa dsaVar = hn7Var.I;
        dsa dsaVar2 = this.u;
        if (dsaVar != dsaVar2) {
            hn7Var.I = dsaVar2;
            leg.v0(hn7Var);
        }
        boolean z = hn7Var.J;
        boolean z2 = this.v;
        if (z == z2) {
            return;
        }
        hn7Var.J = z2;
        hn7Var.t1();
        leg.v0(hn7Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof en7)) {
            return false;
        }
        en7 en7Var = (en7) obj;
        return this.q == en7Var.q && e77.i(this.t, en7Var.t) && this.u == en7Var.u && this.v == en7Var.v;
    }

    public final int hashCode() {
        return ((Boolean.hashCode(this.v) + ((this.u.hashCode() + ((this.t.hashCode() + (this.q.hashCode() * 31)) * 31)) * 31)) * 31) + 1237;
    }
}
