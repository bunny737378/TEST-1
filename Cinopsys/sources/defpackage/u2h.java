package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u2h implements o0h {
    public final /* synthetic */ z2h a;

    public u2h(z2h z2hVar) {
        this.a = z2hVar;
    }

    @Override // defpackage.o0h
    public final void a(long j, vm4 vm4Var) {
        v4h v4hVarE;
        z2h z2hVar = this.a;
        long jA = l7e.a(z2hVar.j(true));
        eq7 eq7Var = z2hVar.d;
        if (eq7Var == null || (v4hVarE = eq7Var.e()) == null) {
            return;
        }
        long jE = v4hVarE.e(jA);
        z2hVar.n = jE;
        z2hVar.p(new rma(jE));
        z2hVar.p = 0L;
        z2hVar.q(y66.q);
        z2hVar.u(false);
    }

    @Override // defpackage.o0h
    public final void b() {
        z2h z2hVar = this.a;
        z2hVar.q(null);
        z2hVar.p(null);
    }

    @Override // defpackage.o0h
    public final void c() {
        z2h z2hVar = this.a;
        z2hVar.q(null);
        z2hVar.p(null);
    }

    @Override // defpackage.o0h
    public final void e(long j) {
        v4h v4hVarE;
        l76 l76Var;
        z2h z2hVar = this.a;
        z2hVar.p = rma.i(z2hVar.p, j);
        eq7 eq7Var = z2hVar.d;
        if (eq7Var == null || (v4hVarE = eq7Var.e()) == null) {
            return;
        }
        z2hVar.p(new rma(rma.i(z2hVar.n, z2hVar.p)));
        ana anaVar = z2hVar.b;
        rma rmaVarG = z2hVar.g();
        rmaVarG.getClass();
        int iA = anaVar.a(v4hVarE.b(rmaVarG.a, true));
        long jC = ual.c(iA, iA);
        if (h5h.c(jC, z2hVar.l().b)) {
            return;
        }
        eq7 eq7Var2 = z2hVar.d;
        if ((eq7Var2 == null || ((Boolean) eq7Var2.q.getValue()).booleanValue()) && (l76Var = z2hVar.j) != null) {
            l76Var.a(9);
        }
        z2hVar.c.j(z2h.b(z2hVar.l().a, jC));
        z2hVar.v = new h5h(jC);
    }

    @Override // defpackage.o0h
    public final void d() {
    }

    @Override // defpackage.o0h
    public final void onCancel() {
    }
}
