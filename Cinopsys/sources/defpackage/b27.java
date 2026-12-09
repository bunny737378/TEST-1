package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b27 extends gca {
    public static final xv y0;
    public final oxg w0;
    public a27 x0;

    static {
        xv xvVarC = d26.c();
        xvVarC.f(-281474976710656L);
        xvVarC.m(1.0f);
        xvVarC.n(1);
        y0 = xvVarC;
    }

    public b27(ci7 ci7Var) {
        super(ci7Var);
        oxg oxgVar = new oxg();
        oxgVar.v = 0;
        this.w0 = oxgVar;
        oxgVar.z = this;
        this.x0 = ci7Var.A != null ? new a27(this) : null;
    }

    @Override // defpackage.og8
    public final int B0(vm vmVar) {
        a27 a27Var = this.x0;
        if (a27Var != null) {
            return a27Var.B0(vmVar);
        }
        va9 va9Var = this.M.Z.p;
        di7 di7Var = va9Var.Q;
        if (!va9Var.E) {
            if (va9Var.x.d == yh7.q) {
                di7Var.f = true;
                if (di7Var.b) {
                    va9Var.O = true;
                    va9Var.P = true;
                }
            } else {
                di7Var.g = true;
            }
        }
        b27 b27VarK = va9Var.k();
        boolean z = b27VarK.G;
        b27VarK.G = true;
        va9Var.R();
        b27VarK.G = z;
        Integer num = (Integer) di7Var.i.get(vmVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.sa9
    public final int D(int i) {
        return this.M.u().u0(i);
    }

    @Override // defpackage.sa9
    public final lib I(long j) {
        if (this.O) {
            a27 a27Var = this.x0;
            a27Var.getClass();
            j = a27Var.v;
        }
        w0(j);
        ci7 ci7Var = this.M;
        h4a h4aVarA = ci7Var.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ((ci7) objArr[i2]).Z.p.D = ai7.u;
        }
        K1(ci7Var.P.b(this, ci7Var.n(), j));
        B1();
        return this;
    }

    @Override // defpackage.sa9
    public final int d(int i) {
        return this.M.u().t0(i);
    }

    @Override // defpackage.sa9
    public final int e0(int i) {
        return this.M.u().y0(i);
    }

    @Override // defpackage.gca
    public final void l1() {
        if (this.x0 == null) {
            this.x0 = new a27(this);
        }
    }

    @Override // defpackage.gca
    public final qg8 o1() {
        return this.x0;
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
        if (this.F) {
            return;
        }
        this.M.Z.p.G0();
    }

    @Override // defpackage.gca, defpackage.lib
    public final void q0(long j, float f, j56 j56Var) {
        b27 b27Var;
        if (this.N) {
            qg8 qg8VarO1 = o1();
            qg8VarO1.getClass();
            b27Var = this;
            b27Var.H1(qg8VarO1.N, f, null, j56Var);
        } else {
            b27Var = this;
            b27Var.H1(j, f, null, j56Var);
        }
        if (b27Var.F) {
            return;
        }
        b27Var.M.Z.p.G0();
    }

    @Override // defpackage.gca
    public final rr9 q1() {
        return this.w0;
    }

    @Override // defpackage.sa9
    public final int u(int i) {
        return this.M.u().z0(i);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.gca
    public final void x1(fca fcaVar, long j, jf6 jf6Var, int i, boolean z) {
        int i2;
        boolean z2;
        Object[] objArr;
        int i3;
        ci7 ci7Var;
        long jB;
        ci7 ci7Var2 = this.M;
        boolean z3 = false;
        if (fcaVar.k(ci7Var2)) {
            i2 = i;
            if (!S1(j)) {
                if (smb.b(i2, 1) && (Float.floatToRawIntBits(i1(j, p1())) & Integer.MAX_VALUE) < 2139095040) {
                    z2 = false;
                }
                if (z3) {
                    int i4 = jf6Var.u;
                    h4a h4aVarZ = ci7Var2.z();
                    objArr = h4aVarZ.q;
                    i3 = h4aVarZ.u - 1;
                    while (i3 >= 0) {
                        ci7Var = (ci7) objArr[i3];
                        if (ci7Var.K()) {
                            fcaVar.f(ci7Var, j, jf6Var, i2, z2);
                            jB = jf6Var.b();
                            if (hz1.d0(jB) >= 0.0f && hz1.l0(jB) && !hz1.k0(jB) && !fcaVar.j(jf6Var, ci7Var)) {
                                break;
                            }
                        }
                        i3--;
                        i2 = i;
                    }
                    jf6Var.u = i4;
                }
            }
            z2 = z;
            z3 = true;
            if (z3) {
                int i5 = jf6Var.u;
                h4a h4aVarZ2 = ci7Var2.z();
                objArr = h4aVarZ2.q;
                i3 = h4aVarZ2.u - 1;
                while (i3 >= 0) {
                    ci7Var = (ci7) objArr[i3];
                    if (ci7Var.K()) {
                        fcaVar.f(ci7Var, j, jf6Var, i2, z2);
                        jB = jf6Var.b();
                        if (hz1.d0(jB) >= 0.0f) {
                            continue;
                        }
                    }
                    i3--;
                    i2 = i;
                }
                jf6Var.u = i5;
            }
        }
        i2 = i;
        z2 = z;
        if (z3) {
            int i6 = jf6Var.u;
            h4a h4aVarZ3 = ci7Var2.z();
            objArr = h4aVarZ3.q;
            i3 = h4aVarZ3.u - 1;
            while (i3 >= 0) {
                ci7Var = (ci7) objArr[i3];
                if (ci7Var.K()) {
                    fcaVar.f(ci7Var, j, jf6Var, i2, z2);
                    jB = jf6Var.b();
                    if (hz1.d0(jB) >= 0.0f) {
                        continue;
                    }
                }
                i3--;
                i2 = i;
            }
            jf6Var.u = i6;
        }
    }
}
