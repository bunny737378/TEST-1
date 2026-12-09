package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ow3 extends rr9 implements nh4 {
    public final u57 G;
    public boolean H;
    public boolean I;
    public boolean J;

    public ow3(u57 u57Var) {
        this.G = u57Var;
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        ei7Var.a();
        oy1 oy1Var = ei7Var.q;
        if (this.H) {
            ph4.H0(ei7Var, wl2.c(0.3f, -72057594037927936L), 0L, oy1Var.i(), 0.0f, null, 0, 122);
        } else if (this.I || this.J) {
            ph4.H0(ei7Var, wl2.c(0.1f, -72057594037927936L), 0L, oy1Var.i(), 0.0f, null, 0, 122);
        }
    }

    @Override // defpackage.rr9
    public final void l1() {
        i53.A(h1(), null, null, new k6((Object) this, (ja3) null, (byte) 19), 3);
    }
}
