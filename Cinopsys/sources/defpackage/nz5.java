package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nz5 extends rr9 implements zg7, opi, uhi {
    public lz5 G;
    public boolean H;

    @Override // defpackage.opi
    public final void e1() {
        if (!this.F || this.H) {
            return;
        }
        this.H = true;
    }

    @Override // defpackage.rr9
    public final void l1() {
        this.G.b = this;
        t1();
    }

    @Override // defpackage.rr9
    public final void m1() {
        this.H = false;
        lz5 lz5Var = this.G;
        xw2 xw2Var = lz5Var.d;
        h16 h16Var = lz5Var.c;
        if (h16Var != null && h16Var.l != 1.0f) {
            h16Var.l = 1.0f;
            h16Var.z(4096);
        }
        this.G.b = null;
    }

    public final void t1() {
        if (this.F) {
            ick.T(this, akd.F);
            xw2 xw2Var = this.G.d;
        }
    }

    @Override // defpackage.zg7
    public final void u(dh7 dh7Var) {
        this.H = false;
        t1();
    }

    @Override // defpackage.uhi
    public final Object v() {
        return pp6.D;
    }
}
