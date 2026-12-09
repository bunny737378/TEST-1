package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class t35 extends bq5 {
    public final gt5 t;
    public boolean u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t35(ssf ssfVar, gt5 gt5Var) {
        super(ssfVar);
        ssfVar.getClass();
        this.t = gt5Var;
    }

    @Override // defpackage.bq5, defpackage.ssf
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

    @Override // defpackage.bq5, defpackage.ssf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            super.close();
        } catch (IOException e) {
            this.u = true;
            this.t.j(e);
        }
    }

    @Override // defpackage.bq5, defpackage.ssf, java.io.Flushable
    public final void flush() {
        if (this.u) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.u = true;
            this.t.j(e);
        }
    }
}
