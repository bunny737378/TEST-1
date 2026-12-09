package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c77 extends z67 {
    public y67 G;
    public boolean H;

    @Override // defpackage.z67, defpackage.qh7
    public final int O0(og8 og8Var, sa9 sa9Var, int i) {
        return this.G == y67.q ? sa9Var.u(i) : sa9Var.D(i);
    }

    @Override // defpackage.z67, defpackage.qh7
    public final int k(og8 og8Var, sa9 sa9Var, int i) {
        return this.G == y67.q ? sa9Var.u(i) : sa9Var.D(i);
    }

    @Override // defpackage.z67
    public final long t1(sa9 sa9Var, long j) {
        if (this.H && g63.f(j)) {
            return j;
        }
        int iU = this.G == y67.q ? sa9Var.u(g63.g(j)) : sa9Var.D(g63.g(j));
        if (iU < 0) {
            iU = 0;
        }
        if (iU < 0) {
            l17.a("width(" + iU + ") must be >= 0");
        }
        return h63.h(iU, iU, 0, Integer.MAX_VALUE);
    }

    @Override // defpackage.z67
    public final boolean u1() {
        return this.H;
    }
}
