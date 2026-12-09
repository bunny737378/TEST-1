package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w2h implements o0h {
    public final /* synthetic */ z2h a;
    public final /* synthetic */ boolean b;

    public w2h(z2h z2hVar, boolean z) {
        this.a = z2hVar;
        this.b = z;
    }

    @Override // defpackage.o0h
    public final void b() {
        z2h z2hVar = this.a;
        z2hVar.q(null);
        z2hVar.p(null);
        z2hVar.u(true);
    }

    @Override // defpackage.o0h
    public final void c() {
        z2h z2hVar = this.a;
        z2hVar.q(null);
        z2hVar.p(null);
        z2hVar.u(true);
    }

    @Override // defpackage.o0h
    public final void d() {
        v4h v4hVarE;
        boolean z = this.b;
        y66 y66Var = z ? y66.t : y66.u;
        z2h z2hVar = this.a;
        z2hVar.q(y66Var);
        long jA = l7e.a(z2hVar.j(z));
        eq7 eq7Var = z2hVar.d;
        if (eq7Var == null || (v4hVarE = eq7Var.e()) == null) {
            return;
        }
        long jE = v4hVarE.e(jA);
        z2hVar.n = jE;
        z2hVar.p(new rma(jE));
        z2hVar.p = 0L;
        z2hVar.s = -1;
        eq7 eq7Var2 = z2hVar.d;
        if (eq7Var2 != null) {
            eq7Var2.q.setValue(Boolean.TRUE);
        }
        z2hVar.u(false);
    }

    @Override // defpackage.o0h
    public final void e(long j) {
        z2h z2hVar = this.a;
        long jI = rma.i(z2hVar.p, j);
        z2hVar.p = jI;
        z2hVar.p(new rma(rma.i(z2hVar.n, jI)));
        c4h c4hVarL = z2hVar.l();
        rma rmaVarG = z2hVar.g();
        rmaVarG.getClass();
        z2hVar.v(c4hVarL, rmaVarG.a, false, this.b, bgd.A, true, new m76(9));
        z2hVar.u(false);
    }

    @Override // defpackage.o0h
    public final void onCancel() {
    }

    @Override // defpackage.o0h
    public final void a(long j, vm4 vm4Var) {
    }
}
