package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class vl7 extends wr9 {
    public final zl7 q;
    public final p26 t;
    public final dsa u;

    public vl7(zl7 zl7Var, p26 p26Var, dsa dsaVar) {
        this.q = zl7Var;
        this.t = p26Var;
        this.u = dsaVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        yl7 yl7Var = new yl7();
        yl7Var.G = this.q;
        yl7Var.H = this.t;
        yl7Var.I = this.u;
        return yl7Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        yl7 yl7Var = (yl7) rr9Var;
        yl7Var.G = this.q;
        yl7Var.H = this.t;
        yl7Var.I = this.u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vl7)) {
            return false;
        }
        vl7 vl7Var = (vl7) obj;
        return e77.i(this.q, vl7Var.q) && e77.i(this.t, vl7Var.t) && this.u == vl7Var.u;
    }

    public final int hashCode() {
        return this.u.hashCode() + ((((this.t.hashCode() + (this.q.hashCode() * 31)) * 31) + 1237) * 31);
    }
}
