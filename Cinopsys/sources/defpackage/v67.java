package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v67 extends z67 {
    public y67 G;
    public boolean H;

    @Override // defpackage.z67, defpackage.qh7
    public final int D0(og8 og8Var, sa9 sa9Var, int i) {
        return this.G == y67.q ? sa9Var.e0(i) : sa9Var.d(i);
    }

    @Override // defpackage.z67, defpackage.qh7
    public final int s0(og8 og8Var, sa9 sa9Var, int i) {
        return this.G == y67.q ? sa9Var.e0(i) : sa9Var.d(i);
    }

    @Override // defpackage.z67
    public final long t1(sa9 sa9Var, long j) {
        if (this.H && g63.e(j)) {
            return j;
        }
        int iE0 = this.G == y67.q ? sa9Var.e0(g63.h(j)) : sa9Var.d(g63.h(j));
        if (iE0 < 0) {
            iE0 = 0;
        }
        if (iE0 < 0) {
            l17.a("height(" + iE0 + ") must be >= 0");
        }
        return h63.h(0, Integer.MAX_VALUE, iE0, iE0);
    }

    @Override // defpackage.z67
    public final boolean u1() {
        return this.H;
    }
}
