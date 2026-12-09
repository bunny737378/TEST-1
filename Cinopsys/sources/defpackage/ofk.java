package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ofk extends rr9 implements qh7 {
    public b84 G;
    public boolean H;
    public ut5 I;

    public ofk(b84 b84Var, boolean z, ut5 ut5Var) {
        this.G = b84Var;
        this.H = z;
        this.I = ut5Var;
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        b84 b84Var = this.G;
        b84 b84Var2 = b84.q;
        int iJ = b84Var != b84Var2 ? 0 : g63.j(j);
        b84 b84Var3 = this.G;
        b84 b84Var4 = b84.t;
        lib libVarI = sa9Var.I(h63.a(iJ, (this.G == b84Var2 || !this.H) ? g63.h(j) : Integer.MAX_VALUE, b84Var3 == b84Var4 ? g63.i(j) : 0, (this.G == b84Var4 || !this.H) ? g63.g(j) : Integer.MAX_VALUE));
        int iU = zsk.u(libVarI.q, g63.j(j), g63.h(j));
        int iU2 = zsk.u(libVarI.t, g63.i(j), g63.g(j));
        return ab9Var.a0(iU, iU2, np4.q, new if2(this, iU, libVarI, iU2, ab9Var));
    }

    public final void t1(ut5 ut5Var) {
        this.I = ut5Var;
    }

    public final void u1(b84 b84Var) {
        this.G = b84Var;
    }

    public final void v1(boolean z) {
        this.H = z;
    }
}
