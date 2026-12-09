package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hh1 implements gxi {
    public int q;
    public int t;
    public Object u;

    public hh1(int i, int i2, ml4 ml4Var) {
        this.q = i;
        this.t = i2;
        this.u = new gy0(new pg5(i, i2, ml4Var));
    }

    public final ih1 a() {
        ih1 ih1Var = new ih1();
        ih1Var.a = this.q;
        ih1Var.b = this.t;
        ih1Var.c = (String) this.u;
        return ih1Var;
    }

    @Override // defpackage.dxi
    public final j30 h(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        return ((gy0) this.u).h(j, j30Var, j30Var2, j30Var3);
    }

    @Override // defpackage.gxi
    public final int i() {
        return this.t;
    }

    @Override // defpackage.gxi
    public final int j() {
        return this.q;
    }

    @Override // defpackage.dxi
    public final j30 k(long j, j30 j30Var, j30 j30Var2, j30 j30Var3) {
        return ((gy0) this.u).k(j, j30Var, j30Var2, j30Var3);
    }

    public hh1() {
        this.u = new hh1[256];
        this.q = 0;
        this.t = 0;
    }
}
