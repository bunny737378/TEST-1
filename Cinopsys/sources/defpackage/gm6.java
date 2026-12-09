package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class gm6 extends cm6 {
    public boolean w;

    @Override // defpackage.cm6, defpackage.l1g
    public final long F(dp1 dp1Var, long j) throws IOException {
        dp1Var.getClass();
        if (j < 0) {
            ds.g(tb2.m("byteCount < 0: ", j));
            return 0L;
        }
        if (this.u) {
            ds.r("closed");
            return 0L;
        }
        if (this.w) {
            return -1L;
        }
        long jF = super.F(dp1Var, j);
        if (jF != -1) {
            return jF;
        }
        this.w = true;
        c(pa6.t);
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.u) {
            return;
        }
        if (!this.w) {
            c(hm6.f);
        }
        this.u = true;
    }
}
