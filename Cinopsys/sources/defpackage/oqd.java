package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class oqd extends sz3 implements s13, dla {
    public yqd I;
    public dsa J;
    public boolean K;
    public bg5 L;
    public c3a M;
    public po1 N;
    public boolean O;
    public vu P;
    public xqd Q;
    public pz3 R;
    public wu S;
    public vu T;
    public boolean U;

    @Override // defpackage.dla
    public final void I0() {
        wu wuVar = (wu) bki.p(this, dwa.a);
        if (e77.i(wuVar, this.S)) {
            return;
        }
        this.S = wuVar;
        this.T = null;
        pz3 pz3Var = this.R;
        if (pz3Var != null) {
            u1(pz3Var);
        }
        this.R = null;
        w1();
        xqd xqdVar = this.Q;
        if (xqdVar != null) {
            yqd yqdVar = this.I;
            dsa dsaVar = this.J;
            vu vuVar = this.O ? this.T : this.P;
            xqdVar.O1(vuVar, this.N, this.L, this.M, dsaVar, yqdVar, this.K, this.U);
        }
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.pz3
    public final void j0() {
        boolean zX1 = x1();
        if (this.U != zX1) {
            this.U = zX1;
            yqd yqdVar = this.I;
            dsa dsaVar = this.J;
            boolean z = this.O;
            vu vuVar = z ? this.T : this.P;
            y1(vuVar, this.N, this.L, this.M, dsaVar, yqdVar, z, this.K);
        }
    }

    @Override // defpackage.rr9
    public final void l1() {
        this.U = x1();
        w1();
        if (this.Q == null) {
            yqd yqdVar = this.I;
            vu vuVar = this.O ? this.T : this.P;
            xqd xqdVar = new xqd(vuVar, this.N, this.L, this.M, this.J, yqdVar, this.K, this.U);
            t1(xqdVar);
            this.Q = xqdVar;
        }
    }

    @Override // defpackage.rr9
    public final void m1() {
        pz3 pz3Var = this.R;
        if (pz3Var != null) {
            u1(pz3Var);
        }
    }

    public final void w1() {
        pz3 pz3Var = this.R;
        if (pz3Var != null) {
            if (((rr9) pz3Var).q.F) {
                return;
            }
            t1(pz3Var);
            return;
        }
        if (this.O) {
            ual.T(this, new qs7(this, (byte) 22));
        }
        vu vuVar = this.O ? this.T : this.P;
        if (vuVar != null) {
            sz3 sz3Var = vuVar.i;
            if (sz3Var.q.F) {
                return;
            }
            t1(sz3Var);
            this.R = sz3Var;
        }
    }

    public final boolean x1() {
        return (this.F ? rn3.S(this).S : eh7.q) != eh7.t || this.J == dsa.q;
    }

    public final void y1(vu vuVar, po1 po1Var, bg5 bg5Var, c3a c3aVar, dsa dsaVar, yqd yqdVar, boolean z, boolean z2) {
        boolean z3;
        this.I = yqdVar;
        this.J = dsaVar;
        boolean z4 = true;
        if (this.O != z) {
            this.O = z;
            z3 = true;
        } else {
            z3 = false;
        }
        if (e77.i(this.P, vuVar)) {
            z4 = false;
        } else {
            this.P = vuVar;
        }
        if (z3 || (z4 && !z)) {
            pz3 pz3Var = this.R;
            if (pz3Var != null) {
                u1(pz3Var);
            }
            this.R = null;
            w1();
        }
        this.K = z2;
        this.L = bg5Var;
        this.M = c3aVar;
        this.N = po1Var;
        boolean zX1 = x1();
        this.U = zX1;
        xqd xqdVar = this.Q;
        if (xqdVar != null) {
            xqdVar.O1(this.O ? this.T : this.P, po1Var, bg5Var, c3aVar, dsaVar, yqdVar, z2, zX1);
        }
    }
}
