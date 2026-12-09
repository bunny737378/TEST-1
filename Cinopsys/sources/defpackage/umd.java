package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class umd implements ls7, AutoCloseable {
    public final String q;
    public final tmd t;
    public boolean u;

    public umd(String str, tmd tmdVar) {
        this.q = str;
        this.t = tmdVar;
    }

    @Override // defpackage.ls7
    public final void c(ns7 ns7Var, cs7 cs7Var) {
        if (cs7Var == cs7.ON_DESTROY) {
            this.u = false;
            ns7Var.h().f(this);
        }
    }

    public final void g(pq6 pq6Var, ss7 ss7Var) {
        pq6Var.getClass();
        ss7Var.getClass();
        if (this.u) {
            ds.r("Already attached to lifecycleOwner");
            return;
        }
        this.u = true;
        ss7Var.a(this);
        pq6Var.H(this.q, (iw2) this.t.b.x);
    }

    public final tmd i() {
        return this.t;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
