package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i0h extends sz3 implements s13, qzg {
    public wph I;
    public gt5 J;
    public gt5 K;
    public gt5 L;
    public p4g M;
    public final m14 N = gzf.a(new qie(this, (byte) 7));
    public b1d O = b1d.e;

    public i0h(wph wphVar, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3) {
        this.I = wphVar;
        this.J = gt5Var;
        this.K = gt5Var2;
        this.L = gt5Var3;
    }

    @Override // defpackage.qzg
    public final pzg i0() {
        return (pzg) this.N.getValue();
    }

    @Override // defpackage.rr9
    public final void l1() {
        wph wphVar = this.I;
        wphVar.b = vph.u;
        wphVar.a = this;
    }

    @Override // defpackage.qzg
    public final long m(dh7 dh7Var) {
        return s(dh7Var).g();
    }

    @Override // defpackage.rr9
    public final void m1() {
        wph wphVar = this.I;
        wphVar.b = vph.t;
        wphVar.a = null;
    }

    @Override // defpackage.qzg
    public final b1d s(dh7 dh7Var) {
        if (!this.F) {
            return this.O;
        }
        b1d b1dVar = (b1d) this.L.j(dh7Var);
        if (b1dVar == null) {
            return this.O;
        }
        this.O = b1dVar;
        return b1dVar;
    }
}
