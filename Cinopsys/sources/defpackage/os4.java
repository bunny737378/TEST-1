package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class os4 extends rr9 implements qh7 {
    public int G;
    public s7g H;
    public yz I;

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        sa9Var.getClass();
        lib libVarI = sa9Var.I(j);
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new zh1(libVarI, this, (byte) 19));
    }

    @Override // defpackage.rr9
    public final void l1() {
        yz yzVarA = bf3.a(this.H.b ? 0.0f : 1.0f);
        this.I = yzVarA;
        if (this.H.b) {
            i53.A(h1(), null, null, new n93((byte) 15, null, yzVarA, this), 3);
        }
    }
}
