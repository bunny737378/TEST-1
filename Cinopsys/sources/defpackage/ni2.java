package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ni2 extends sz3 implements nmb, s13, zg7 {
    public go I;
    public boolean J;
    public int K;
    public id5 L;
    public float M;
    public float N;
    public final f4b O = tl8.B(new r47(0));
    public final vjg P;
    public final vjg Q;

    public ni2(go goVar, boolean z, int i, id5 id5Var) {
        this.I = goVar;
        this.J = z;
        this.K = i;
        this.L = id5Var;
        vjg vjgVarA = rjg.a(new li2(this, (byte) 1));
        t1(vjgVarA);
        this.P = vjgVarA;
        vjg vjgVarA2 = rjg.a(new li2(this, (byte) 0));
        t1(vjgVarA2);
        this.Q = vjgVarA2;
    }

    @Override // defpackage.nmb
    public final void M(bmb bmbVar, cmb cmbVar, long j) {
        this.P.M(bmbVar, cmbVar, j);
        this.Q.M(bmbVar, cmbVar, j);
    }

    @Override // defpackage.nmb
    public final void W() {
        this.P.W();
        this.Q.W();
    }

    @Override // defpackage.zg7, defpackage.cb9
    public final void d(long j) {
        this.O.setValue(new r47(d26.y(j)));
        this.I.u.setValue(new cf4(rn3.S(this).R.h0((int) (j >> 32))));
    }

    public final float w1() {
        w04 w04Var = rn3.S(this).R;
        z2a z2aVar = oah.a;
        return (w04Var.y0(74.0f) * w04Var.N0(this.I.j())) / w04Var.N0(256.0f);
    }
}
