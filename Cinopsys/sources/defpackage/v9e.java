package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v9e implements Runnable {
    public final ss7 q;
    public final cs7 t;
    public boolean u;

    public v9e(ss7 ss7Var, cs7 cs7Var) {
        cs7Var.getClass();
        this.q = ss7Var;
        this.t = cs7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.u) {
            return;
        }
        this.q.d(this.t);
        this.u = true;
    }
}
