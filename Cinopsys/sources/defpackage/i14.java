package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i14 extends w27 implements qh7 {
    public rz I;
    public vbd J;
    public e9k K;

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        vbd vbdVar = this.J;
        e9k e9kVar = this.K;
        vbdVar.getClass();
        int iA = e9kVar.a(ab9Var);
        np4 np4Var = np4.q;
        if (iA == 0) {
            return ab9Var.a0(0, 0, np4Var, new as3((byte) 26));
        }
        lib libVarI = sa9Var.I(g63.a(j, 0, 0, iA, iA, 3));
        return ab9Var.a0(libVarI.q, iA, np4Var, new r20(libVarI, (byte) 6));
    }

    @Override // defpackage.w27
    public final void u1() {
        this.K = new f05(this.I, this.G);
        super.u1();
        bf3.L(this);
    }
}
