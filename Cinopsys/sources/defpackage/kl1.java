package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kl1 extends wr9 {
    public final float q;
    public final xo1 t;
    public final fje u;

    public kl1(float f, xo1 xo1Var, fje fjeVar) {
        this.q = f;
        this.t = xo1Var;
        this.u = fjeVar;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new jl1(this.q, this.t, this.u);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        jl1 jl1Var = (jl1) rr9Var;
        float f = jl1Var.J;
        float f2 = this.q;
        if (!cf4.c(f, f2)) {
            jl1Var.J = f2;
            leg.u0(jl1Var);
        }
        xo1 xo1Var = jl1Var.K;
        xo1 xo1Var2 = this.t;
        if (!e77.i(xo1Var, xo1Var2)) {
            jl1Var.K = xo1Var2;
            leg.u0(jl1Var);
        }
        fje fjeVar = jl1Var.L;
        fje fjeVar2 = this.u;
        if (e77.i(fjeVar, fjeVar2)) {
            return;
        }
        jl1Var.L = fjeVar2;
        leg.u0(jl1Var);
        leg.v0(jl1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kl1)) {
            return false;
        }
        kl1 kl1Var = (kl1) obj;
        return cf4.c(this.q, kl1Var.q) && e77.i(this.t, kl1Var.t) && e77.i(this.u, kl1Var.u);
    }

    public final int hashCode() {
        return this.u.hashCode() + ((this.t.hashCode() + (Float.hashCode(this.q) * 31)) * 31);
    }
}
