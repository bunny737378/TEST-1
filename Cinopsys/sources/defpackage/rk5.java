package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rk5 extends sz3 implements b8e, s13, dla {
    public c3a I;
    public final gt5 J;
    public mj5 K;
    public um7 L;
    public final lk5 M;

    public rk5(c3a c3aVar, int i, gt5 gt5Var) {
        this.I = c3aVar;
        this.J = gt5Var;
        lk5 lk5Var = new lk5(i, 10, new hi1(2, this, rk5.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 3));
        t1(lk5Var);
        this.M = lk5Var;
    }

    @Override // defpackage.dla
    public final void I0() {
        o1d o1dVar = new o1d();
        ual.T(this, new ik5(o1dVar, this, (byte) 2));
        um7 um7Var = (um7) o1dVar.q;
        if (this.M.y1().a()) {
            um7 um7Var2 = this.L;
            if (um7Var2 != null) {
                um7Var2.b();
            }
            if (um7Var != null) {
                um7Var.a();
            } else {
                um7Var = null;
            }
            this.L = um7Var;
        }
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        boolean zA = this.M.y1().a();
        hd7[] hd7VarArr = j8e.a;
        k8e k8eVar = i8e.l;
        hd7 hd7Var = j8e.a[6];
        Boolean boolValueOf = Boolean.valueOf(zA);
        k8eVar.getClass();
        l8eVar.b(k8eVar, boolValueOf);
        l8eVar.b(u7e.w, new k4(null, new bt(0, this, rk5.class, "requestFocus", "requestFocus()Z", 0, (byte) 2)));
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.rr9
    public final void n1() {
        um7 um7Var = this.L;
        if (um7Var != null) {
            um7Var.b();
        }
        this.L = null;
    }

    public final void w1(c3a c3aVar, oj5 oj5Var) {
        if (!this.F) {
            c3aVar.c(oj5Var);
            return;
        }
        u97 u97Var = (u97) ((da3) h1()).q.R(akd.H);
        i53.A(h1(), null, null, new xg3(c3aVar, oj5Var, u97Var != null ? u97Var.W(new zh1(c3aVar, oj5Var, (byte) 26)) : null, null, (byte) 14), 3);
    }

    public final void x1(c3a c3aVar) {
        mj5 mj5Var;
        if (e77.i(this.I, c3aVar)) {
            return;
        }
        c3a c3aVar2 = this.I;
        if (c3aVar2 != null && (mj5Var = this.K) != null) {
            c3aVar2.c(new nj5(mj5Var));
        }
        this.K = null;
        this.I = c3aVar;
    }

    public /* synthetic */ rk5(c3a c3aVar, c1h c1hVar, int i) {
        this(c3aVar, 1, (i & 4) != 0 ? null : c1hVar);
    }
}
