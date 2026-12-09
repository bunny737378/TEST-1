package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t1b extends rr9 implements qh7 {
    public q1b G;

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        float fB = this.G.b(ab9Var.getLayoutDirection());
        float fD = this.G.d();
        float fC = this.G.c(ab9Var.getLayoutDirection());
        float fA = this.G.a();
        if (!((cf4.b(fB, 0.0f) >= 0) & (cf4.b(fD, 0.0f) >= 0) & (cf4.b(fC, 0.0f) >= 0) & (cf4.b(fA, 0.0f) >= 0))) {
            h17.a("Padding must be non-negative");
        }
        int iN0 = ab9Var.N0(fB);
        int iN1 = ab9Var.N0(fC) + iN0;
        int iN2 = ab9Var.N0(fD);
        int iN3 = ab9Var.N0(fA) + iN2;
        lib libVarI = sa9Var.I(h63.i(-iN1, -iN3, j));
        return ab9Var.a0(h63.g(libVarI.q + iN1, j), h63.f(libVarI.t + iN3, j), np4.q, new a37(libVarI, iN0, iN2, (byte) 1));
    }
}
