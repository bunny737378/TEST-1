package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class sz3 extends rr9 {
    public final int G = hca.e(this);
    public rr9 H;

    @Override // defpackage.rr9
    public final void j1() {
        super.j1();
        for (rr9 rr9Var = this.H; rr9Var != null; rr9Var = rr9Var.x) {
            rr9Var.s1(this.z);
            if (!rr9Var.F) {
                rr9Var.j1();
            }
        }
    }

    @Override // defpackage.rr9
    public final void k1() {
        for (rr9 rr9Var = this.H; rr9Var != null; rr9Var = rr9Var.x) {
            rr9Var.k1();
        }
        super.k1();
    }

    @Override // defpackage.rr9
    public final void o1() {
        super.o1();
        for (rr9 rr9Var = this.H; rr9Var != null; rr9Var = rr9Var.x) {
            rr9Var.o1();
        }
    }

    @Override // defpackage.rr9
    public final void p1() {
        for (rr9 rr9Var = this.H; rr9Var != null; rr9Var = rr9Var.x) {
            rr9Var.p1();
        }
        super.p1();
    }

    @Override // defpackage.rr9
    public final void q1() {
        super.q1();
        for (rr9 rr9Var = this.H; rr9Var != null; rr9Var = rr9Var.x) {
            rr9Var.q1();
        }
    }

    @Override // defpackage.rr9
    public final void r1(rr9 rr9Var) {
        this.q = rr9Var;
        for (rr9 rr9Var2 = this.H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
            rr9Var2.r1(rr9Var);
        }
    }

    @Override // defpackage.rr9
    public final void s1(gca gcaVar) {
        this.z = gcaVar;
        for (rr9 rr9Var = this.H; rr9Var != null; rr9Var = rr9Var.x) {
            rr9Var.s1(gcaVar);
        }
    }

    public final pz3 t1(pz3 pz3Var) {
        rr9 rr9Var = ((rr9) pz3Var).q;
        if (rr9Var != pz3Var) {
            rr9 rr9Var2 = pz3Var instanceof rr9 ? (rr9) pz3Var : null;
            rr9 rr9Var3 = rr9Var2 != null ? rr9Var2.w : null;
            if (rr9Var != this.q || !e77.i(rr9Var3, this)) {
                ds.r("Cannot delegate to an already delegated node");
                return null;
            }
        } else {
            if (rr9Var.F) {
                j17.c("Cannot delegate to an already attached node");
            }
            rr9Var.r1(this.q);
            int i = this.u;
            int iF = hca.f(rr9Var);
            rr9Var.u = iF;
            int i2 = this.u;
            int i3 = iF & 2;
            if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof qh7)) {
                j17.c("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + rr9Var);
            }
            rr9Var.x = this.H;
            this.H = rr9Var;
            rr9Var.w = this;
            v1(this.u | iF, false);
            if (this.F) {
                if (i3 == 0 || (i & 2) != 0) {
                    s1(this.z);
                } else {
                    aca acaVar = rn3.S(this).Y;
                    this.q.s1(null);
                    acaVar.l();
                }
                rr9Var.j1();
                rr9Var.p1();
                if (!rr9Var.F) {
                    j17.c("autoInvalidateInsertedNode called on unattached node");
                }
                hca.a(rr9Var, -1, 1);
            }
        }
        return pz3Var;
    }

    public final void u1(pz3 pz3Var) {
        rr9 rr9Var = null;
        for (rr9 rr9Var2 = this.H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
            if (rr9Var2 == pz3Var) {
                boolean z = rr9Var2.F;
                if (z) {
                    l3a l3aVar = hca.a;
                    if (!z) {
                        j17.c("autoInvalidateRemovedNode called on unattached node");
                    }
                    hca.a(rr9Var2, -1, 2);
                    rr9Var2.q1();
                    rr9Var2.k1();
                }
                rr9Var2.r1(rr9Var2);
                rr9Var2.v = 0;
                rr9 rr9Var3 = rr9Var2.x;
                if (rr9Var == null) {
                    this.H = rr9Var3;
                } else {
                    rr9Var.x = rr9Var3;
                }
                rr9Var2.x = null;
                rr9Var2.w = null;
                int i = this.u;
                int iF = hca.f(this);
                v1(iF, true);
                if (this.F && (i & 2) != 0 && (iF & 2) == 0) {
                    aca acaVar = rn3.S(this).Y;
                    this.q.s1(null);
                    acaVar.l();
                    return;
                }
                return;
            }
            rr9Var = rr9Var2;
        }
        qp3.i("Could not find delegate: ", pz3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r2v2, types: [rr9] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void v1(int i, boolean z) {
        rr9 rr9Var;
        int i2 = this.u;
        this.u = i;
        if (i2 != i) {
            rr9 rr9Var2 = this.q;
            if (rr9Var2 == this) {
                this.v = i;
            }
            boolean z2 = this.F;
            ?? r2 = this;
            if (z2) {
                while (r2 != 0) {
                    i |= r2.u;
                    r2.u = i;
                    if (r2 == rr9Var2) {
                        break;
                    } else {
                        r2 = r2.w;
                    }
                }
                if (z && r2 == rr9Var2) {
                    i = hca.f(rr9Var2);
                    rr9Var2.u = i;
                }
                int i3 = i | ((r2 == 0 || (rr9Var = r2.x) == null) ? 0 : rr9Var.v);
                for (?? r3 = r2; r3 != 0; r3 = r3.w) {
                    i3 |= r3.u;
                    r3.v = i3;
                }
            }
        }
    }
}
