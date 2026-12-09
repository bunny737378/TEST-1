package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nf4 extends rr9 implements uhi, of4, zg7 {
    public final gt5 G;
    public nf4 H;
    public of4 I;
    public long J;

    public nf4(zh1 zh1Var, int i) {
        this.G = (i & 2) != 0 ? null : zh1Var;
        this.J = 0L;
    }

    @Override // defpackage.of4
    public final void A0(hf4 hf4Var) {
        of4 of4Var = this.I;
        if (of4Var != null) {
            of4Var.A0(hf4Var);
        }
        nf4 nf4Var = this.H;
        if (nf4Var != null) {
            nf4Var.A0(hf4Var);
        }
        this.H = null;
    }

    @Override // defpackage.of4
    public final void D(hf4 hf4Var) {
        of4 of4Var = this.I;
        if (of4Var != null) {
            of4Var.D(hf4Var);
            return;
        }
        nf4 nf4Var = this.H;
        if (nf4Var != null) {
            nf4Var.D(hf4Var);
        }
    }

    @Override // defpackage.of4
    public final void J0(hf4 hf4Var) {
        of4 of4Var = this.I;
        if (of4Var != null) {
            of4Var.J0(hf4Var);
            return;
        }
        nf4 nf4Var = this.H;
        if (nf4Var != null) {
            nf4Var.J0(hf4Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    @Override // defpackage.of4
    public final void L0(hf4 hf4Var) {
        uhi uhiVar;
        nf4 nf4Var;
        of4 of4Var;
        nf4 nf4Var2 = this.H;
        byte b = 1;
        if (nf4Var2 == null || !jz1.u(nf4Var2, ry1.w(hf4Var))) {
            if (this.q.F) {
                o1d o1dVar = new o1d();
                ick.K0(this, new zf1(o1dVar, this, hf4Var, b));
                uhiVar = (uhi) o1dVar.q;
            } else {
                uhiVar = null;
            }
            nf4Var = (nf4) uhiVar;
        } else {
            nf4Var = nf4Var2;
        }
        if (nf4Var != null) {
            if (nf4Var2 == null) {
                jz1.n(nf4Var, hf4Var);
                of4 of4Var2 = this.I;
                if (of4Var2 != null) {
                    of4Var2.A0(hf4Var);
                }
            } else if (!e77.i(nf4Var, nf4Var2)) {
                if (nf4Var != null) {
                    jz1.n(nf4Var, hf4Var);
                }
                if (nf4Var2 != null) {
                    nf4Var2.A0(hf4Var);
                }
            } else if (nf4Var != null) {
                nf4Var.L0(hf4Var);
            } else {
                of4Var = this.I;
                if (of4Var != null) {
                    of4Var.L0(hf4Var);
                }
            }
        } else if (nf4Var2 != null) {
            of4 of4Var3 = this.I;
            if (of4Var3 != null) {
                jz1.n(of4Var3, hf4Var);
            }
            nf4Var2.A0(hf4Var);
        } else if (!e77.i(nf4Var, nf4Var2)) {
            if (nf4Var != null) {
                jz1.n(nf4Var, hf4Var);
            }
            if (nf4Var2 != null) {
                nf4Var2.A0(hf4Var);
            }
        } else if (nf4Var != null) {
            nf4Var.L0(hf4Var);
        } else {
            of4Var = this.I;
            if (of4Var != null) {
                of4Var.L0(hf4Var);
            }
        }
        this.H = nf4Var;
    }

    @Override // defpackage.of4
    public final void P(hf4 hf4Var) {
        jz1.o(this, new j0((Object) hf4Var, (byte) 25));
    }

    @Override // defpackage.of4
    public final boolean c1(hf4 hf4Var) {
        nf4 nf4Var = this.H;
        if (nf4Var != null) {
            return nf4Var.c1(hf4Var);
        }
        of4 of4Var = this.I;
        if (of4Var != null) {
            return of4Var.c1(hf4Var);
        }
        return false;
    }

    @Override // defpackage.zg7, defpackage.cb9
    public final void d(long j) {
        this.J = j;
    }

    @Override // defpackage.rr9
    public final void m1() {
        this.I = null;
        this.H = null;
    }

    @Override // defpackage.uhi
    public final Object v() {
        return ya6.x;
    }
}
