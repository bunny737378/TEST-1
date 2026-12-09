package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public class b37 extends w27 implements qh7 {
    public e9k I;

    public b37(e9k e9kVar) {
        this.I = e9kVar;
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        int iD = this.H.d(ab9Var, ab9Var.getLayoutDirection()) - this.G.d(ab9Var, ab9Var.getLayoutDirection());
        int iA = this.H.a(ab9Var) - this.G.a(ab9Var);
        int iB = (this.H.b(ab9Var, ab9Var.getLayoutDirection()) - this.G.b(ab9Var, ab9Var.getLayoutDirection())) + iD;
        int iC = (this.H.c(ab9Var) - this.G.c(ab9Var)) + iA;
        lib libVarI = sa9Var.I(h63.i(-iB, -iC, j));
        return ab9Var.a0(h63.g(libVarI.q + iB, j), h63.f(libVarI.t + iC, j), np4.q, new a37(libVarI, iD, iA, (byte) 0));
    }

    @Override // defpackage.w27
    public final e9k t1(e9k e9kVar) {
        return new toi(e9kVar, this.I);
    }

    @Override // defpackage.w27
    public final void u1() {
        if (this.F) {
            super.u1();
            bf3.L(this);
        }
    }
}
