package defpackage;

import android.os.Trace;

/* JADX INFO: loaded from: classes.dex */
public final class lk5 extends rr9 implements s13, dla, ur9, opi, pz3 {
    public final boolean G;
    public final ut5 H;
    public boolean I;
    public boolean J;
    public final int K;
    public gkd L;

    public lk5(int i, int i2, ut5 ut5Var) {
        i = (i2 & 1) != 0 ? 1 : i;
        boolean z = (i2 & 2) == 0;
        ut5Var = (i2 & 4) != 0 ? null : ut5Var;
        this.G = z;
        this.H = ut5Var;
        this.K = i;
    }

    public final boolean A1(int i) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            return v1().c() ? t1(i) : sqh.m(this, i, new ss(i, (byte) 19));
        } finally {
            Trace.endSection();
        }
    }

    @Override // defpackage.dla
    public final void I0() {
        z1();
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    @Override // defpackage.rr9
    public final void m1() {
        uj5 uj5Var;
        int iOrdinal = y1().ordinal();
        if (iOrdinal == 0) {
            uj5Var = (uj5) ((gt) rn3.T(this)).getFocusOwner();
            uj5Var.c(8, true, false);
            if (this.G) {
                uj5Var.a.F();
            }
            uj5Var.e.a();
        } else if (iOrdinal == 1) {
            sj5 focusOwner = ((gt) rn3.T(this)).getFocusOwner();
            lk5 lk5VarM = gq4.M(this);
            if (lk5VarM != null && lk5VarM.G) {
                uj5 uj5Var2 = (uj5) focusOwner;
                uj5Var2.a.F();
                uj5Var2.e.a();
            }
        } else if (iOrdinal == 2) {
            uj5Var = (uj5) ((gt) rn3.T(this)).getFocusOwner();
            uj5Var.c(8, true, false);
            if (this.G) {
                uj5Var.a.F();
            }
            uj5Var.e.a();
        } else if (iOrdinal != 3) {
            qp3.c();
            return;
        }
        gkd gkdVar = this.L;
        if (gkdVar != null) {
            ((fsc) gkdVar).t();
        }
        this.L = null;
    }

    @Override // defpackage.rr9
    public final void n1() {
        if (y1().a()) {
            ((uj5) ((gt) rn3.T(this)).getFocusOwner()).c(8, true, true);
        }
    }

    public final boolean t1(int i) {
        int iOrdinal = dq4.z(this, i).ordinal();
        if (iOrdinal == 0) {
            return dq4.A(this);
        }
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal == 2) {
            return true;
        }
        if (iOrdinal == 3) {
            return false;
        }
        qp3.c();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [rr9] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [rr9] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [h4a] */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void u1(gk5 gk5Var, gk5 gk5Var2) {
        aca acaVar;
        ut5 ut5Var;
        uj5 uj5Var = (uj5) ((gt) rn3.T(this)).getFocusOwner();
        lk5 lk5VarG = uj5Var.g();
        if (!gk5Var.equals(gk5Var2) && (ut5Var = this.H) != null) {
            ut5Var.p(gk5Var, gk5Var2);
        }
        rr9 rr9Var = this.q;
        if (!rr9Var.F) {
            j17.c("visitAncestors called on an unattached node");
        }
        rr9 rr9Var2 = this.q;
        ci7 ci7VarS = rn3.S(this);
        while (ci7VarS != null) {
            if ((((rr9) ci7VarS.Y.g).v & 5120) != 0) {
                while (rr9Var2 != null) {
                    int i = rr9Var2.u;
                    if ((i & 5120) != 0) {
                        if (rr9Var2 != rr9Var && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            ?? K = rr9Var2;
                            ?? h4aVar = 0;
                            while (K != 0) {
                                if (K instanceof gj5) {
                                    gj5 gj5Var = (gj5) K;
                                    if (lk5VarG == uj5Var.g()) {
                                        gj5Var.T(gk5Var2);
                                    }
                                } else if ((K.u & 4096) != 0 && (K instanceof sz3)) {
                                    rr9 rr9Var3 = ((sz3) K).H;
                                    int i2 = 0;
                                    K = K;
                                    h4aVar = h4aVar;
                                    while (rr9Var3 != null) {
                                        if ((rr9Var3.u & 4096) != 0) {
                                            i2++;
                                            h4aVar = h4aVar;
                                            if (i2 == 1) {
                                                K = rr9Var3;
                                            } else {
                                                if (h4aVar == 0) {
                                                    h4aVar = new h4a(0, new rr9[16]);
                                                }
                                                if (K != 0) {
                                                    h4aVar.b(K);
                                                    K = 0;
                                                }
                                                h4aVar.b(rr9Var3);
                                            }
                                        }
                                        rr9Var3 = rr9Var3.x;
                                        K = K;
                                        h4aVar = h4aVar;
                                    }
                                    if (i2 != 1) {
                                    }
                                }
                                K = rn3.K(h4aVar);
                            }
                        }
                    }
                    rr9Var2 = rr9Var2.w;
                }
            }
            ci7VarS = ci7VarS.v();
            rr9Var2 = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [rr9] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [rr9] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [h4a] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [h4a] */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final xj5 v1() {
        boolean z;
        aca acaVar;
        xj5 xj5Var = new xj5();
        int i = this.K;
        if (i == 1) {
            z = true;
        } else if (i == 0) {
            z = !(((l27) ((n27) ((m27) bki.p(this, x13.i))).a.getValue()).a == 1);
        } else {
            if (i != 2) {
                ds.r("Unknown Focusability");
                return null;
            }
            z = false;
        }
        xj5Var.e(z);
        rr9 rr9Var = this.q;
        if (!rr9Var.F) {
            j17.c("visitAncestors called on an unattached node");
        }
        rr9 rr9Var2 = this.q;
        ci7 ci7VarS = rn3.S(this);
        loop0: while (ci7VarS != null) {
            if ((((rr9) ci7VarS.Y.g).v & 3072) != 0) {
                while (rr9Var2 != null) {
                    int i2 = rr9Var2.u;
                    if ((i2 & 3072) != 0) {
                        if (rr9Var2 != rr9Var && (i2 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i2 & 2048) != 0) {
                            ?? h4aVar = 0;
                            ?? K = rr9Var2;
                            while (K != 0) {
                                if (K instanceof zj5) {
                                    ((zj5) K).Q(xj5Var);
                                } else if ((K.u & 2048) != 0 && (K instanceof sz3)) {
                                    rr9 rr9Var3 = ((sz3) K).H;
                                    int i3 = 0;
                                    K = K;
                                    h4aVar = h4aVar;
                                    while (rr9Var3 != null) {
                                        if ((rr9Var3.u & 2048) != 0) {
                                            i3++;
                                            h4aVar = h4aVar;
                                            if (i3 == 1) {
                                                K = rr9Var3;
                                            } else {
                                                if (h4aVar == 0) {
                                                    h4aVar = new h4a(0, new rr9[16]);
                                                }
                                                if (K != 0) {
                                                    h4aVar.b(K);
                                                    K = 0;
                                                }
                                                h4aVar.b(rr9Var3);
                                            }
                                        }
                                        rr9Var3 = rr9Var3.x;
                                        K = K;
                                        h4aVar = h4aVar;
                                    }
                                    if (i3 != 1) {
                                    }
                                }
                                K = rn3.K(h4aVar);
                            }
                        }
                    }
                    rr9Var2 = rr9Var2.w;
                }
            }
            ci7VarS = ci7VarS.v();
            rr9Var2 = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
        }
        return xj5Var;
    }

    public final b1d w1(dh7 dh7Var) {
        b1d b1dVarI = v1().i();
        if (b1dVarI != g.I) {
            return dh7Var == null ? b1dVarI : b1dVarI.m(dh7Var.c0(rn3.R(this), 0L, (6 & 4) != 0));
        }
        return dh7Var != null ? dh7Var.W(rn3.R(this), false) : qgl.g(0L, d26.P(rn3.R(this).u));
    }

    public final yl7 x1() {
        aca acaVar;
        Object obj;
        if (!this.q.F) {
            j17.c("visitAncestors called on an unattached node");
        }
        rr9 rr9Var = this.q.w;
        ci7 ci7VarS = rn3.S(this);
        loop0: while (ci7VarS != null) {
            if ((((rr9) ci7VarS.Y.g).v & 8388640) != 0) {
                while (rr9Var != null) {
                    int i = rr9Var.u;
                    if ((i & 8388640) != 0) {
                        if ((8388608 & i) != 0) {
                            if (!(rr9Var instanceof yl7)) {
                                if (rr9Var instanceof sz3) {
                                    rr9Var = null;
                                    for (rr9 rr9Var2 = ((sz3) rr9Var).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                        if (rr9Var2 instanceof yl7) {
                                            rr9Var = rr9Var2;
                                        }
                                    }
                                } else {
                                    rr9Var = null;
                                }
                            }
                            yl7 yl7Var = (yl7) rr9Var;
                            if (yl7Var != null) {
                                return yl7Var;
                            }
                        } else if ((i & 32) == 0) {
                            continue;
                        } else {
                            if (rr9Var instanceof ur9) {
                                obj = rr9Var;
                            } else if (rr9Var instanceof sz3) {
                                obj = null;
                                for (rr9 rr9Var3 = ((sz3) rr9Var).H; rr9Var3 != null; rr9Var3 = rr9Var3.x) {
                                    if (rr9Var3 instanceof ur9) {
                                        obj = rr9Var3;
                                    }
                                }
                            } else {
                                obj = null;
                            }
                            ur9 ur9Var = (ur9) obj;
                            if (ur9Var != null) {
                                bf3 bf3VarP0 = ur9Var.p0();
                                fgc fgcVar = ihk.b;
                                if (bf3VarP0.l(fgcVar)) {
                                    return (yl7) ur9Var.p0().B(fgcVar);
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    rr9Var = rr9Var.w;
                }
            }
            ci7VarS = ci7VarS.v();
            rr9Var = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
        }
        return null;
    }

    public final gk5 y1() {
        lk5 lk5VarG;
        aca acaVar;
        boolean z = this.F;
        gk5 gk5Var = gk5.u;
        if (!z || (lk5VarG = ((uj5) ((gt) rn3.T(this)).getFocusOwner()).g()) == null) {
            return gk5Var;
        }
        if (this == lk5VarG) {
            return gk5.q;
        }
        if (lk5VarG.F) {
            if (!lk5VarG.q.F) {
                j17.c("visitAncestors called on an unattached node");
            }
            rr9 rr9Var = lk5VarG.q.w;
            ci7 ci7VarS = rn3.S(lk5VarG);
            while (ci7VarS != null) {
                if ((((rr9) ci7VarS.Y.g).v & 1024) != 0) {
                    while (rr9Var != null) {
                        if ((rr9Var.u & 1024) != 0) {
                            rr9 rr9VarK = rr9Var;
                            h4a h4aVar = null;
                            while (rr9VarK != null) {
                                if (rr9VarK instanceof lk5) {
                                    if (this == ((lk5) rr9VarK)) {
                                        return gk5.t;
                                    }
                                } else if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                    int i = 0;
                                    for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                        if ((rr9Var2.u & 1024) != 0) {
                                            i++;
                                            if (i == 1) {
                                                rr9VarK = rr9Var2;
                                            } else {
                                                if (h4aVar == null) {
                                                    h4aVar = new h4a(0, new rr9[16]);
                                                }
                                                if (rr9VarK != null) {
                                                    h4aVar.b(rr9VarK);
                                                    rr9VarK = null;
                                                }
                                                h4aVar.b(rr9Var2);
                                            }
                                        }
                                    }
                                    if (i != 1) {
                                    }
                                }
                                rr9VarK = rn3.K(h4aVar);
                            }
                        }
                        rr9Var = rr9Var.w;
                    }
                }
                ci7VarS = ci7VarS.v();
                rr9Var = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
            }
        }
        return gk5Var;
    }

    public final void z1() {
        int iOrdinal = y1().ordinal();
        byte b = 1;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    qp3.c();
                    return;
                }
                return;
            }
        }
        o1d o1dVar = new o1d();
        ual.T(this, new ik5(o1dVar, this, b));
        Object obj = o1dVar.q;
        if (obj == null) {
            e77.X("focusProperties");
            throw null;
        }
        if (((vj5) obj).c()) {
            gq4.c0(this);
        } else {
            ((uj5) ((gt) rn3.T(this)).getFocusOwner()).c(8, true, true);
        }
    }

    @Override // defpackage.opi
    public final void e1() {
    }

    @Override // defpackage.rr9
    public final void l1() {
    }
}
