package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y0 implements Runnable {
    public final i1 q;
    public final h78 t;

    public y0(i1 i1Var, h78 h78Var) {
        this.q = i1Var;
        this.t = h78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.q.q == this) {
            Object objK = i1.k(this.t);
            if (t1.y.j(this.q, this, objK)) {
                i1.h(this.q, false);
            }
        }
    }
}
