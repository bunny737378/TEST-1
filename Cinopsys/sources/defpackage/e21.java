package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e21 implements wm2 {
    public final /* synthetic */ f21 q;

    public e21(f21 f21Var) {
        this.q = f21Var;
    }

    @Override // defpackage.wm2
    public final long a() {
        long jE;
        f21 f21Var = this.q;
        xo1 xo1Var = f21Var.H;
        h1g h1gVar = xo1Var instanceof h1g ? (h1g) xo1Var : null;
        if (h1gVar != null) {
            jE = h1gVar.a;
        } else {
            jE = xo1Var != null ? rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u) : f21Var.G;
        }
        return jE != 16 ? wl2.c(wl2.d(jE) * f21Var.I, jE) : jE;
    }
}
