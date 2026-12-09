package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class op7 extends wr9 {
    public final mv q;
    public final eq7 t;
    public final z2h u;

    public op7(mv mvVar, eq7 eq7Var, z2h z2hVar) {
        this.q = mvVar;
        this.t = eq7Var;
        this.u = z2hVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new pp7(this.q, this.t, this.u);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) throws Throwable {
        pp7 pp7Var = (pp7) rr9Var;
        if (pp7Var.F) {
            pp7Var.G.d();
            pp7Var.G.k(pp7Var);
        }
        mv mvVar = this.q;
        pp7Var.G = mvVar;
        if (pp7Var.F) {
            if (mvVar.a != null) {
                m17.c("Expected textInputModifierNode to be null");
            }
            mvVar.a = pp7Var;
        }
        pp7Var.H = this.t;
        pp7Var.I = this.u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof op7) {
            op7 op7Var = (op7) obj;
            return e77.i(this.q, op7Var.q) && this.t == op7Var.t && this.u == op7Var.u;
        }
        return false;
    }

    public final int hashCode() {
        return this.u.hashCode() + ((this.t.hashCode() + (this.q.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.q + ", legacyTextFieldState=" + this.t + ", textFieldSelectionManager=" + this.u + ")";
    }
}
