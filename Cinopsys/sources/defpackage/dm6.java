package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dm6 implements ssf {
    public final dq5 q;
    public boolean t;
    public final /* synthetic */ hm6 u;

    public dm6(hm6 hm6Var) {
        this.u = hm6Var;
        this.q = new dq5(((pyc) hm6Var.c.v).q.d());
    }

    @Override // defpackage.ssf
    public final void V(dp1 dp1Var, long j) {
        if (this.t) {
            ds.r("closed");
            return;
        }
        if (j == 0) {
            return;
        }
        pyc pycVar = (pyc) this.u.c.v;
        if (pycVar.u) {
            ds.r("closed");
            return;
        }
        pycVar.t.l0(j);
        pycVar.c();
        pycVar.I("\r\n");
        pycVar.V(dp1Var, j);
        pycVar.I("\r\n");
    }

    @Override // defpackage.ssf, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.t) {
            return;
        }
        this.t = true;
        ((pyc) this.u.c.v).I("0\r\n\r\n");
        ((pyc) this.u.c.v).flush();
        dq5 dq5Var = this.q;
        kbh kbhVar = dq5Var.e;
        dq5Var.e = kbh.d;
        kbhVar.a();
        kbhVar.b();
        this.u.d = (byte) 3;
    }

    @Override // defpackage.ssf
    public final kbh d() {
        return this.q;
    }

    @Override // defpackage.ssf, java.io.Flushable
    public final synchronized void flush() {
        if (this.t) {
            return;
        }
        ((pyc) this.u.c.v).flush();
    }
}
