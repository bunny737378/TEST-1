package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gc4 implements AutoCloseable {
    public final ec4 q;
    public boolean t;
    public final /* synthetic */ lc4 u;

    public gc4(lc4 lc4Var, ec4 ec4Var) {
        this.u = lc4Var;
        this.q = ec4Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.t) {
            return;
        }
        this.t = true;
        lc4 lc4Var = this.u;
        synchronized (lc4Var.z) {
            ec4 ec4Var = this.q;
            int i = ec4Var.h - 1;
            ec4Var.h = i;
            if (i == 0 && ec4Var.f) {
                lc4Var.w(ec4Var);
            }
        }
    }
}
