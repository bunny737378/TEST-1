package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class th7 extends gca {
    public static final xv A0;
    public qh7 w0;
    public g63 x0;
    public rh7 y0;
    public wd0 z0;

    static {
        xv xvVarC = d26.c();
        xvVarC.f(-72056498821267456L);
        xvVarC.m(1.0f);
        xvVarC.n(1);
        A0 = xvVarC;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public th7(ci7 ci7Var, qh7 qh7Var) {
        super(ci7Var);
        this.w0 = qh7Var;
        this.y0 = ci7Var.A != null ? new rh7(this) : null;
        this.z0 = (((rr9) qh7Var).q.u & 512) != 0 ? new wd0(this, (td0) qh7Var) : null;
    }

    @Override // defpackage.og8
    public final int B0(vm vmVar) {
        rh7 rh7Var = this.y0;
        if (rh7Var == null) {
            return uh7.E(this, vmVar);
        }
        l3a l3aVar = rh7Var.R;
        int iD = l3aVar.d(vmVar);
        if (iD >= 0) {
            return l3aVar.c[iD];
        }
        return Integer.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sa9
    public final int D(int i) {
        wd0 wd0Var = this.z0;
        if (wd0Var == null) {
            qh7 qh7Var = this.w0;
            gca gcaVar = this.P;
            gcaVar.getClass();
            return qh7Var.k(this, gcaVar, i);
        }
        td0 td0VarG = wd0Var.g();
        gca gcaVar2 = this.P;
        gcaVar2.getClass();
        gca gcaVar3 = ((rr9) td0VarG).q.z;
        gcaVar3.getClass();
        qg8 qg8VarO1 = gcaVar3.o1();
        qg8VarO1.getClass();
        return qg8VarO1.J0() ? wj7.O(new sd0(td0VarG), wd0Var, gcaVar2, i) : gcaVar2.D(i);
    }

    @Override // defpackage.gca
    public final void G1(my1 my1Var, j56 j56Var) throws Throwable {
        gca gcaVar;
        gca gcaVar2 = this.P;
        gcaVar2.getClass();
        gcaVar2.j1(my1Var, j56Var);
        if (!((gt) fi7.a(this.M)).getShowLayoutBounds() || (gcaVar = this.P) == null) {
            return;
        }
        if (a57.b(this.u, gcaVar.u) && r47.b(gcaVar.Z, 0L)) {
            return;
        }
        long j = this.u;
        my1Var.m(0.5f, 0.5f, ((int) (j >> 32)) - 0.5f, ((int) (j & 4294967295L)) - 0.5f, A0);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    @Override // defpackage.sa9
    public final lib I(long j) {
        xa9 xa9VarC;
        boolean z;
        g63 g63Var;
        if (this.O) {
            g63 g63Var2 = this.x0;
            if (g63Var2 == null) {
                ds.i("Lookahead constraints cannot be null in approach pass.");
                return null;
            }
            j = g63Var2.a;
        }
        w0(j);
        wd0 wd0Var = this.z0;
        if (wd0Var != null) {
            td0 td0VarG = wd0Var.g();
            wd0Var.h(td0VarG.r(wd0Var.j()) || (g63Var = this.x0) == null || j != g63Var.a);
            if (!wd0Var.f()) {
                gca gcaVar = this.P;
                gcaVar.getClass();
                gcaVar.O = true;
            }
            gca gcaVar2 = this.P;
            gcaVar2.getClass();
            xa9VarC = td0VarG.G0(wd0Var, gcaVar2, j);
            gca gcaVar3 = this.P;
            gcaVar3.getClass();
            gcaVar3.O = false;
            int iB = xa9VarC.b();
            rh7 rh7Var = this.y0;
            rh7Var.getClass();
            if (iB == rh7Var.q) {
                int iA = xa9VarC.a();
                rh7 rh7Var2 = this.y0;
                rh7Var2.getClass();
                z = iA == rh7Var2.t;
            }
            if (!wd0Var.f()) {
                gca gcaVar4 = this.P;
                gcaVar4.getClass();
                long j2 = gcaVar4.u;
                gca gcaVar5 = this.P;
                gcaVar5.getClass();
                qg8 qg8VarO1 = gcaVar5.o1();
                if (a57.a(j2, qg8VarO1 != null ? new a57(qg8VarO1.c1()) : null) && !z) {
                    xa9VarC = new sh7(xa9VarC, this);
                }
            }
        } else {
            qh7 qh7Var = this.w0;
            gca gcaVar6 = this.P;
            gcaVar6.getClass();
            xa9VarC = qh7Var.c(this, gcaVar6, j);
        }
        K1(xa9VarC);
        B1();
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    public final void T1() {
        boolean z;
        if (this.F) {
            return;
        }
        C1();
        gca gcaVar = this.P;
        gcaVar.getClass();
        wd0 wd0Var = this.z0;
        if (wd0Var != null) {
            td0 td0VarG = wd0Var.g();
            this.y0.getClass();
            if (td0VarG.w0(this.H) || wd0Var.f()) {
                z = false;
            } else {
                long j = this.u;
                rh7 rh7Var = this.y0;
                if (a57.a(j, rh7Var != null ? new a57(rh7Var.c1()) : null)) {
                    long j2 = gcaVar.u;
                    qg8 qg8VarO1 = gcaVar.o1();
                    if (a57.a(j2, qg8VarO1 != null ? new a57(qg8VarO1.c1()) : null)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
            }
            gcaVar.N = z;
        }
        boolean z2 = gcaVar.G;
        gcaVar.G = this.G;
        L0().d();
        gcaVar.G = z2;
        gcaVar.N = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U1(qh7 qh7Var) {
        if (!qh7Var.equals(this.w0)) {
            if ((((rr9) qh7Var).q.u & 512) != 0) {
                td0 td0Var = (td0) qh7Var;
                wd0 wd0Var = this.z0;
                if (wd0Var != null) {
                    wd0Var.k(td0Var);
                } else {
                    wd0Var = new wd0(this, td0Var);
                }
                this.z0 = wd0Var;
            } else {
                this.z0 = null;
            }
        }
        this.w0 = qh7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sa9
    public final int d(int i) {
        wd0 wd0Var = this.z0;
        if (wd0Var == null) {
            qh7 qh7Var = this.w0;
            gca gcaVar = this.P;
            gcaVar.getClass();
            return qh7Var.s0(this, gcaVar, i);
        }
        td0 td0VarG = wd0Var.g();
        gca gcaVar2 = this.P;
        gcaVar2.getClass();
        gca gcaVar3 = ((rr9) td0VarG).q.z;
        gcaVar3.getClass();
        qg8 qg8VarO1 = gcaVar3.o1();
        qg8VarO1.getClass();
        return qg8VarO1.J0() ? wj7.M(new rd0(td0VarG), wd0Var, gcaVar2, i) : gcaVar2.d(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sa9
    public final int e0(int i) {
        wd0 wd0Var = this.z0;
        if (wd0Var == null) {
            qh7 qh7Var = this.w0;
            gca gcaVar = this.P;
            gcaVar.getClass();
            return qh7Var.D0(this, gcaVar, i);
        }
        td0 td0VarG = wd0Var.g();
        gca gcaVar2 = this.P;
        gcaVar2.getClass();
        gca gcaVar3 = ((rr9) td0VarG).q.z;
        gcaVar3.getClass();
        qg8 qg8VarO1 = gcaVar3.o1();
        qg8VarO1.getClass();
        return qg8VarO1.J0() ? wj7.Q(new rd0(td0VarG), wd0Var, gcaVar2, i) : gcaVar2.e0(i);
    }

    @Override // defpackage.gca
    public final void l1() {
        if (this.y0 == null) {
            this.y0 = new rh7(this);
        }
    }

    @Override // defpackage.gca
    public final qg8 o1() {
        return this.y0;
    }

    @Override // defpackage.lib
    public final void p0(long j, float f, gt5 gt5Var) {
        if (this.N) {
            qg8 qg8VarO1 = o1();
            qg8VarO1.getClass();
            H1(qg8VarO1.N, f, gt5Var, null);
        } else {
            H1(j, f, gt5Var, null);
        }
        T1();
    }

    @Override // defpackage.gca, defpackage.lib
    public final void q0(long j, float f, j56 j56Var) {
        th7 th7Var;
        if (this.N) {
            qg8 qg8VarO1 = o1();
            qg8VarO1.getClass();
            th7Var = this;
            th7Var.H1(qg8VarO1.N, f, null, j56Var);
        } else {
            th7Var = this;
            th7Var.H1(j, f, null, j56Var);
        }
        th7Var.T1();
    }

    @Override // defpackage.gca
    public final rr9 q1() {
        return ((rr9) this.w0).q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sa9
    public final int u(int i) {
        wd0 wd0Var = this.z0;
        if (wd0Var == null) {
            qh7 qh7Var = this.w0;
            gca gcaVar = this.P;
            gcaVar.getClass();
            return qh7Var.O0(this, gcaVar, i);
        }
        td0 td0VarG = wd0Var.g();
        gca gcaVar2 = this.P;
        gcaVar2.getClass();
        gca gcaVar3 = ((rr9) td0VarG).q.z;
        gcaVar3.getClass();
        qg8 qg8VarO1 = gcaVar3.o1();
        qg8VarO1.getClass();
        return qg8VarO1.J0() ? wj7.S(new sd0(td0VarG), wd0Var, gcaVar2, i) : gcaVar2.u(i);
    }
}
