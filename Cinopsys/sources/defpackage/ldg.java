package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ldg extends sz3 implements nmb, gj5, ek5 {
    public et5 I;
    public boolean J;
    public final vjg K;

    public ldg(et5 et5Var) {
        this.I = et5Var;
        vjg vjgVarA = rjg.a(new aa(this, (byte) 6));
        t1(vjgVarA);
        this.K = vjgVarA;
    }

    @Override // defpackage.nmb
    public final void M(bmb bmbVar, cmb cmbVar, long j) {
        this.K.M(bmbVar, cmbVar, j);
    }

    @Override // defpackage.gj5
    public final void T(gk5 gk5Var) {
        this.J = gk5Var.a();
    }

    @Override // defpackage.nmb
    public final void W() {
        this.K.W();
    }

    @Override // defpackage.nmb
    public final long w() {
        gf4 gf4Var = u6e.a;
        w04 w04Var = rn3.S(this).R;
        gf4Var.getClass();
        return rqh.D(w04Var.N0(10.0f), w04Var.N0(40.0f), w04Var.N0(10.0f), w04Var.N0(40.0f));
    }
}
