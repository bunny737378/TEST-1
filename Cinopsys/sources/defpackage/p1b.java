package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p1b extends rr9 implements qh7 {
    public float G;
    public float H;
    public float I;
    public float J;
    public boolean K;

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        int iN0 = ab9Var.N0(this.I) + ab9Var.N0(this.G);
        int iN1 = ab9Var.N0(this.J) + ab9Var.N0(this.H);
        lib libVarI = sa9Var.I(h63.i(-iN0, -iN1, j));
        return ab9Var.a0(h63.g(libVarI.q + iN0, j), h63.f(libVarI.t + iN1, j), np4.q, new ju0((Object) this, (Object) libVarI, (byte) 29));
    }
}
