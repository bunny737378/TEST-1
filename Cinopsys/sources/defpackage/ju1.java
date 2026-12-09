package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ju1 extends rr9 implements dla, yp1, nh4 {
    public final ku1 G;
    public boolean H;
    public dpd I;
    public gt5 J;

    public ju1(ku1 ku1Var, gt5 gt5Var) {
        this.G = ku1Var;
        this.J = gt5Var;
        ku1Var.q = this;
        ku1Var.v = new bf0(this, (byte) 3);
    }

    @Override // defpackage.dla
    public final void I0() {
        t1();
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        boolean z = this.H;
        ku1 ku1Var = this.G;
        if (!z) {
            ku1Var.t = null;
            ku1Var.u = ei7Var;
            ual.T(this, new tt(this, ku1Var, (byte) 4));
            if (ku1Var.t == null) {
                throw lra.g("DrawResult not defined, did you forget to call onDraw?");
            }
            this.H = true;
        }
        gk1 gk1Var = ku1Var.t;
        gk1Var.getClass();
        gk1Var.q.j(ei7Var);
    }

    @Override // defpackage.yp1
    public final w04 b() {
        return rn3.S(this).R;
    }

    @Override // defpackage.nh4
    public final void d0() {
        t1();
    }

    @Override // defpackage.pz3, defpackage.nmb
    public final void g() {
        t1();
    }

    @Override // defpackage.yp1
    public final eh7 getLayoutDirection() {
        return rn3.S(this).S;
    }

    @Override // defpackage.yp1
    public final long i() {
        return d26.P(rn3.P(this, 4).u);
    }

    @Override // defpackage.pz3
    public final void j0() {
        t1();
    }

    @Override // defpackage.rr9
    public final void m1() {
        dpd dpdVar = this.I;
        if (dpdVar != null) {
            dpdVar.d();
        }
    }

    @Override // defpackage.rr9
    public final void n1() {
        t1();
    }

    public final void t1() {
        dpd dpdVar = this.I;
        if (dpdVar != null) {
            dpdVar.d();
        }
        this.H = false;
        this.G.t = null;
        leg.u0(this);
    }
}
