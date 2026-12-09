package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ku0 extends rr9 {
    public h8h G;
    public final /* synthetic */ lu0 H;

    public ku0(lu0 lu0Var) {
        this.H = lu0Var;
    }

    @Override // defpackage.rr9
    public final void l1() {
        lu0 lu0Var = this.H;
        lu0Var.q = this;
        if (lu0Var.t != null) {
            this.G = k2a.P(this, new ju0(this, lu0Var, (byte) 0));
        }
    }

    @Override // defpackage.rr9
    public final void m1() {
        lu0 lu0Var = this.H;
        if (lu0Var.q == this) {
            lu0Var.q = null;
        }
        h8h h8hVar = this.G;
        if (h8hVar != null) {
            h8hVar.b();
        }
        this.G = null;
    }
}
