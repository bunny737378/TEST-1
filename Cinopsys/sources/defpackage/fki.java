package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class fki<Style> extends wr9 {
    public final q86 q;
    public final j96 t;
    public final Object u;
    public final u96 v;

    public fki(q86 q86Var, j96 j96Var, Object obj, u96 u96Var) {
        this.q = q86Var;
        this.t = j96Var;
        this.u = obj;
        this.v = u96Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        c96 c96Var = new c96();
        c96Var.V1(this.t);
        if (true != c96Var.L0) {
            c96Var.I |= 128;
            c96Var.L0 = true;
        }
        c96Var.g2(this.q, this.u, this.v);
        return c96Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        c96 c96Var = (c96) rr9Var;
        c96Var.getClass();
        c96Var.V1(this.t);
        if (true != c96Var.L0) {
            c96Var.I |= 128;
            c96Var.L0 = true;
        }
        c96Var.g2(this.q, this.u, this.v);
        if (c96Var.F) {
            c96Var.I0();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fki)) {
            return false;
        }
        fki fkiVar = (fki) obj;
        return this.q == fkiVar.q && this.t.equals(fkiVar.t) && this.u.equals(fkiVar.u) && this.v.equals(fkiVar.v);
    }

    public final int hashCode() {
        return ((((this.u.hashCode() + (this.t.hashCode() * 31)) * 31) + 598155678) * 31) + 1231;
    }
}
