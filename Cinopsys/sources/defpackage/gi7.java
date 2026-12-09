package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gi7 {
    public final ci7 a;
    public boolean b;
    public boolean c;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public ug8 q;
    public yh7 d = yh7.w;
    public final va9 p = new va9(this);

    public gi7(ci7 ci7Var) {
        this.a = ci7Var;
    }

    public final gca a() {
        return (gca) this.a.Y.e;
    }

    public final void b() {
        yh7 yh7Var = this.a.Z.d;
        yh7 yh7Var2 = yh7.u;
        yh7 yh7Var3 = yh7.v;
        if (yh7Var == yh7Var2 || yh7Var == yh7Var3) {
            if (this.p.T) {
                g(true);
            } else {
                f(true);
            }
        }
        if (yh7Var == yh7Var3) {
            ug8 ug8Var = this.q;
            if (ug8Var == null || !ug8Var.N) {
                h(true);
            } else {
                i(true);
            }
        }
    }

    public final void c(long j) {
        ug8 ug8Var = this.q;
        if (ug8Var != null) {
            gi7 gi7Var = ug8Var.x;
            gi7Var.d = yh7.t;
            ci7 ci7Var = gi7Var.a;
            gi7Var.e = false;
            ug8Var.R = j;
            v0b snapshotObserver = ((gt) fi7.a(ci7Var)).getSnapshotObserver();
            sg8 sg8Var = ug8Var.S;
            snapshotObserver.a.d(ci7Var, snapshotObserver.b, sg8Var);
            gi7Var.f = true;
            gi7Var.g = true;
            boolean zE = rn3.E(ci7Var);
            va9 va9Var = gi7Var.p;
            if (zE) {
                va9Var.O = true;
                va9Var.P = true;
            } else {
                va9Var.N = true;
            }
            gi7Var.d = yh7.w;
        }
    }

    public final void d(int i) {
        int i2 = this.l;
        this.l = i;
        if ((i2 == 0) != (i == 0)) {
            ci7 ci7VarV = this.a.v();
            gi7 gi7Var = ci7VarV != null ? ci7VarV.Z : null;
            if (gi7Var != null) {
                int i3 = gi7Var.l;
                if (i == 0) {
                    gi7Var.d(i3 - 1);
                } else {
                    gi7Var.d(i3 + 1);
                }
            }
        }
    }

    public final void e(int i) {
        int i2 = this.o;
        this.o = i;
        if ((i2 == 0) != (i == 0)) {
            ci7 ci7VarV = this.a.v();
            gi7 gi7Var = ci7VarV != null ? ci7VarV.Z : null;
            if (gi7Var != null) {
                int i3 = gi7Var.o;
                if (i == 0) {
                    gi7Var.e(i3 - 1);
                } else {
                    gi7Var.e(i3 + 1);
                }
            }
        }
    }

    public final void f(boolean z) {
        if (this.k != z) {
            this.k = z;
            boolean z2 = this.j;
            if (z) {
                if (z2) {
                    return;
                }
                d(this.l + 1);
            } else {
                if (z2) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void g(boolean z) {
        if (this.j != z) {
            this.j = z;
            boolean z2 = this.k;
            if (z) {
                if (z2) {
                    return;
                }
                d(this.l + 1);
            } else {
                if (z2) {
                    return;
                }
                d(this.l - 1);
            }
        }
    }

    public final void h(boolean z) {
        if (this.n != z) {
            this.n = z;
            boolean z2 = this.m;
            if (z) {
                if (z2) {
                    return;
                }
                e(this.o + 1);
            } else {
                if (z2) {
                    return;
                }
                e(this.o - 1);
            }
        }
    }

    public final void i(boolean z) {
        if (this.m != z) {
            this.m = z;
            boolean z2 = this.n;
            if (z) {
                if (z2) {
                    return;
                }
                e(this.o + 1);
            } else {
                if (z2) {
                    return;
                }
                e(this.o - 1);
            }
        }
    }

    public final void j() {
        va9 va9Var = this.p;
        gi7 gi7Var = va9Var.x;
        Object obj = va9Var.K;
        ci7 ci7Var = this.a;
        if ((obj != null || gi7Var.a().O() != null) && va9Var.J) {
            va9Var.J = false;
            va9Var.K = gi7Var.a().O();
            ci7 ci7VarV = ci7Var.v();
            if (ci7VarV != null) {
                ci7.Z(ci7VarV, false, 7);
            }
        }
        ug8 ug8Var = this.q;
        if (ug8Var != null) {
            gi7 gi7Var2 = ug8Var.x;
            if (ug8Var.Q == null) {
                qg8 qg8VarO1 = gi7Var2.a().o1();
                qg8VarO1.getClass();
                if (qg8VarO1.M.O() == null) {
                    return;
                }
            }
            if (ug8Var.P) {
                ug8Var.P = false;
                qg8 qg8VarO2 = gi7Var2.a().o1();
                qg8VarO2.getClass();
                ug8Var.Q = qg8VarO2.M.O();
                if (rn3.E(ci7Var)) {
                    ci7 ci7VarV2 = ci7Var.v();
                    if (ci7VarV2 != null) {
                        ci7.Z(ci7VarV2, false, 7);
                        return;
                    }
                    return;
                }
                ci7 ci7VarV3 = ci7Var.v();
                if (ci7VarV3 != null) {
                    ci7.X(ci7VarV3, false, 7);
                }
            }
        }
    }
}
