package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jp5 extends rr9 implements nh4 {
    public c96 G;

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        c96 c96Var = this.G;
        if (c96Var != null) {
            c96Var.e0.getClass();
            if (!c96Var.W) {
                c96Var.W = true;
                if (!c96Var.c0) {
                    leg.u0(c96Var);
                }
            }
        }
        ei7Var.a();
    }

    @Override // defpackage.rr9
    public final void l1() {
        uhi uhiVarT = ick.T(this, fa6.q);
        this.G = uhiVarT instanceof c96 ? (c96) uhiVarT : null;
    }

    @Override // defpackage.rr9
    public final void m1() {
        this.G = null;
    }
}
