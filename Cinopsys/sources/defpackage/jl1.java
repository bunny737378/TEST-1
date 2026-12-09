package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jl1 extends rr9 implements nh4, b8e {
    public final il1 G = new il1();
    public j56 H;
    public qi I;
    public float J;
    public xo1 K;
    public fje L;

    public jl1(float f, xo1 xo1Var, fje fjeVar) {
        this.J = f;
        this.K = xo1Var;
        this.L = fjeVar;
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        ei7Var.a();
        uua uuaVarA = this.L.a(ei7Var.q.i(), ei7Var.getLayoutDirection(), ei7Var);
        float f = this.J;
        xo1 xo1Var = this.K;
        qi qiVar = this.I;
        if (qiVar == null) {
            qiVar = new qi(this, (byte) 15);
            this.I = qiVar;
        }
        this.G.a(ei7Var, f, xo1Var, qiVar, uuaVarA);
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        j8e.t(l8eVar, this.L);
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.rr9
    public final void m1() {
        j56 j56Var = this.H;
        if (j56Var != null) {
            rn3.Q(this).a(j56Var);
            this.H = null;
        }
        this.I = null;
    }

    @Override // defpackage.b8e
    public final boolean o() {
        return false;
    }
}
