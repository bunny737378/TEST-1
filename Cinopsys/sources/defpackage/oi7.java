package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oi7 implements vdg {
    public final b3a a;
    public final /* synthetic */ pi7 b;
    public final /* synthetic */ Object c;

    public oi7(pi7 pi7Var, Object obj) {
        this.b = pi7Var;
        this.c = obj;
        int[] iArr = z47.a;
        this.a = new b3a();
    }

    @Override // defpackage.vdg
    public final void a() {
        this.b.g(this.c);
    }

    @Override // defpackage.vdg
    public final long b(int i) {
        ci7 ci7Var = (ci7) this.b.B.g(this.c);
        if (ci7Var == null || !ci7Var.J()) {
            return 0L;
        }
        int i2 = ((g4a) ci7Var.o()).q.u;
        if (i < 0 || i >= i2) {
            j17.e("Index (" + i + ") is out of bound of [0, " + i2 + ")");
        }
        if (!this.a.c(i)) {
            return 0L;
        }
        return (((long) ((ci7) ((g4a) ci7Var.o()).get(i)).Z.p.q) << 32) | (((long) ((ci7) ((g4a) ci7Var.o()).get(i)).Z.p.t) & 4294967295L);
    }

    @Override // defpackage.vdg
    public final int c() {
        ci7 ci7Var = (ci7) this.b.B.g(this.c);
        if (ci7Var != null) {
            return ((g4a) ci7Var.o()).q.u;
        }
        return 0;
    }

    @Override // defpackage.vdg
    public final void d(os osVar) {
        aca acaVar;
        ci7 ci7Var = (ci7) this.b.B.g(this.c);
        rr9 rr9Var = (ci7Var == null || (acaVar = ci7Var.Y) == null) ? null : (rr9) acaVar.g;
        if (rr9Var == null || !rr9Var.F) {
            return;
        }
        ick.J0(rr9Var, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", osVar);
    }

    @Override // defpackage.vdg
    public final void e(int i, long j) {
        pi7 pi7Var = this.b;
        ci7 ci7Var = (ci7) pi7Var.B.g(this.c);
        if (ci7Var == null || !ci7Var.J()) {
            return;
        }
        int i2 = ((g4a) ci7Var.o()).q.u;
        if (i < 0 || i >= i2) {
            j17.e("Index (" + i + ") is out of bound of [0, " + i2 + ")");
        }
        if (ci7Var.K()) {
            j17.a("Pre-measure called on node that is not placed");
        }
        ci7 ci7Var2 = pi7Var.q;
        ci7Var2.J = true;
        ((gt) fi7.a(ci7Var)).v((ci7) ((g4a) ci7Var.o()).get(i), j);
        ci7Var2.J = false;
        this.a.a(i);
    }
}
