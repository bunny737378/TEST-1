package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class u35 implements ssf {
    public final ssf q;
    public final d2 t;
    public boolean u;

    public u35(ssf ssfVar, d2 d2Var) {
        this.q = ssfVar;
        this.t = d2Var;
    }

    @Override // defpackage.ssf
    public final void V(dp1 dp1Var, long j) {
        if (this.u) {
            dp1Var.R(j);
            return;
        }
        try {
            this.q.V(dp1Var, j);
        } catch (IOException e) {
            this.u = true;
            this.t.j(e);
        }
    }

    @Override // defpackage.ssf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.q.close();
        } catch (IOException e) {
            this.u = true;
            this.t.j(e);
        }
    }

    @Override // defpackage.ssf
    public final kbh d() {
        return this.q.d();
    }

    @Override // defpackage.ssf, java.io.Flushable
    public final void flush() {
        try {
            this.q.flush();
        } catch (IOException e) {
            this.u = true;
            this.t.j(e);
        }
    }
}
