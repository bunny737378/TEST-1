package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class z11 extends wr9 {
    public final long q;
    public final xo1 t;
    public final fje u;

    public z11(long j, xo1 xo1Var, fje fjeVar, int i) {
        j = (i & 1) != 0 ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : j;
        xo1Var = (i & 2) != 0 ? null : xo1Var;
        this.q = j;
        this.t = xo1Var;
        this.u = fjeVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        f21 f21Var = new f21();
        f21Var.G = this.q;
        f21Var.H = this.t;
        f21Var.I = 1.0f;
        f21Var.J = this.u;
        f21Var.K = 9205357640488583168L;
        return f21Var;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        f21 f21Var = (f21) rr9Var;
        f21Var.G = this.q;
        f21Var.H = this.t;
        f21Var.I = 1.0f;
        fje fjeVar = f21Var.J;
        fje fjeVar2 = this.u;
        if (!e77.i(fjeVar, fjeVar2)) {
            f21Var.J = fjeVar2;
            leg.v0(f21Var);
        }
        leg.u0(f21Var);
    }

    public final boolean equals(Object obj) {
        z11 z11Var = obj instanceof z11 ? (z11) obj : null;
        return z11Var != null && ili.a(this.q, z11Var.q) && e77.i(this.t, z11Var.t) && e77.i(this.u, z11Var.u);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.q) * 31;
        xo1 xo1Var = this.t;
        return this.u.hashCode() + ((((iHashCode + (xo1Var != null ? xo1Var.hashCode() : 0)) * 31) + 1065353216) * 31);
    }
}
