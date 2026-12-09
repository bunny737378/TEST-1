package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x2h implements o0h {
    public h5h b;
    public final /* synthetic */ z2h d;
    public boolean a = true;
    public vm4 c = bgd.w;

    public x2h(z2h z2hVar) {
        this.d = z2hVar;
    }

    @Override // defpackage.o0h
    public final void a(long j, vm4 vm4Var) {
        long j2;
        v4h v4hVarE;
        v4h v4hVarE2;
        z2h z2hVar = this.d;
        if (z2hVar.i() && ((y66) z2hVar.q.getValue()) == null) {
            z2hVar.q(y66.u);
            z2hVar.s = -1;
            this.a = true;
            this.c = vm4Var;
            z2hVar.m();
            eq7 eq7Var = z2hVar.d;
            if (eq7Var == null || (v4hVarE2 = eq7Var.e()) == null || !v4hVarE2.c(j)) {
                j2 = j;
                eq7 eq7Var2 = z2hVar.d;
                if (eq7Var2 != null && (v4hVarE = eq7Var2.e()) != null) {
                    int iA = z2hVar.b.a(v4hVarE.b(j2, true));
                    c4h c4hVarB = z2h.b(z2hVar.l().a, ual.c(iA, iA));
                    z2hVar.e(false);
                    l76 l76Var = z2hVar.j;
                    if (l76Var != null) {
                        l76Var.a(0);
                    }
                    z2hVar.c.j(c4hVarB);
                    z2hVar.v = new h5h(c4hVarB.b);
                }
                this.a = false;
            } else {
                if (z2hVar.l().a.t.length() == 0) {
                    return;
                }
                z2hVar.e(false);
                long jV = z2hVar.v(c4h.a(z2hVar.l(), null, h5h.b, 5), j, true, false, this.c, true, new m76(0));
                j2 = j;
                z2hVar.o = new h5h(jV);
                this.b = new h5h(jV);
            }
            z2hVar.r(c76.q);
            z2hVar.n = j2;
            z2hVar.p(new rma(j2));
            z2hVar.p = 0L;
        }
    }

    @Override // defpackage.o0h
    public final void b() {
        f();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    /* JADX WARN: Code duplicated, block: B:22:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x009d  */
    @Override // defpackage.o0h
    public final void e(long j) {
        v4h v4hVarE;
        h5h h5hVar;
        int iB;
        long jV;
        z2h z2hVar = this.d;
        if (!z2hVar.i() || z2hVar.l().a.t.length() == 0) {
            return;
        }
        z2hVar.p = rma.i(z2hVar.p, j);
        eq7 eq7Var = z2hVar.d;
        if (eq7Var != null && (v4hVarE = eq7Var.e()) != null) {
            z2hVar.p(new rma(rma.i(z2hVar.n, z2hVar.p)));
            if (z2hVar.o == null) {
                rma rmaVarG = z2hVar.g();
                rmaVarG.getClass();
                if (v4hVarE.c(rmaVarG.a)) {
                    h5hVar = z2hVar.o;
                    if (h5hVar != null) {
                        iB = (int) (h5hVar.a >> 32);
                    } else {
                        iB = v4hVarE.b(z2hVar.n, false);
                    }
                    rma rmaVarG2 = z2hVar.g();
                    rmaVarG2.getClass();
                    int iB2 = v4hVarE.b(rmaVarG2.a, false);
                    if (z2hVar.o != null && iB == iB2) {
                        return;
                    }
                    c4h c4hVarL = z2hVar.l();
                    rma rmaVarG3 = z2hVar.g();
                    rmaVarG3.getClass();
                    jV = z2hVar.v(c4hVarL, rmaVarG3.a, false, false, this.c, true, new m76(9));
                } else {
                    int iA = z2hVar.b.a(v4hVarE.b(z2hVar.n, true));
                    ana anaVar = z2hVar.b;
                    rma rmaVarG4 = z2hVar.g();
                    rmaVarG4.getClass();
                    vm4 vm4Var = iA == anaVar.a(v4hVarE.b(rmaVarG4.a, true)) ? bgd.w : bgd.y;
                    c4h c4hVarL2 = z2hVar.l();
                    rma rmaVarG5 = z2hVar.g();
                    rmaVarG5.getClass();
                    jV = z2hVar.v(c4hVarL2, rmaVarG5.a, false, false, vm4Var, true, new m76(9));
                }
            } else {
                h5hVar = z2hVar.o;
                if (h5hVar != null) {
                    iB = (int) (h5hVar.a >> 32);
                } else {
                    iB = v4hVarE.b(z2hVar.n, false);
                }
                rma rmaVarG6 = z2hVar.g();
                rmaVarG6.getClass();
                int iB3 = v4hVarE.b(rmaVarG6.a, false);
                if (z2hVar.o != null) {
                }
                c4h c4hVarL3 = z2hVar.l();
                rma rmaVarG7 = z2hVar.g();
                rmaVarG7.getClass();
                jV = z2hVar.v(c4hVarL3, rmaVarG7.a, false, false, this.c, true, new m76(9));
            }
            this.b = new h5h(jV);
            if (!h5h.b(jV, z2hVar.o)) {
                this.a = false;
            }
        }
        z2hVar.u(false);
    }

    public final void f() {
        z2h z2hVar = this.d;
        z2hVar.q(null);
        z2hVar.p(null);
        this.c = bgd.w;
        z2hVar.u(true);
        h5h h5hVar = this.b;
        boolean zD = h5h.d(h5hVar != null ? h5hVar.a : z2hVar.l().b);
        z2hVar.r(zD ? c76.u : c76.t);
        eq7 eq7Var = z2hVar.d;
        if (eq7Var != null) {
            eq7Var.m.setValue(Boolean.valueOf(!zD && z6e.a0(z2hVar, true)));
        }
        eq7 eq7Var2 = z2hVar.d;
        if (eq7Var2 != null) {
            eq7Var2.n.setValue(Boolean.valueOf(!zD && z6e.a0(z2hVar, false)));
        }
        eq7 eq7Var3 = z2hVar.d;
        if (eq7Var3 != null) {
            eq7Var3.o.setValue(Boolean.valueOf(zD && z6e.a0(z2hVar, true)));
        }
        if (this.a) {
            z2hVar.n(z2hVar.o);
        }
        z2hVar.o = null;
    }

    @Override // defpackage.o0h
    public final void onCancel() {
        f();
    }

    @Override // defpackage.o0h
    public final void c() {
    }

    @Override // defpackage.o0h
    public final void d() {
    }
}
