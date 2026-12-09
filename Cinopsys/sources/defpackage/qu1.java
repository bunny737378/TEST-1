package defpackage;

import java.io.IOException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class qu1 implements l1g {
    public boolean q;
    public final /* synthetic */ wp1 t;
    public final /* synthetic */ vx u;
    public final /* synthetic */ pyc v;

    public qu1(wp1 wp1Var, vx vxVar, pyc pycVar) {
        this.t = wp1Var;
        this.u = vxVar;
        this.v = pycVar;
    }

    @Override // defpackage.l1g
    public final long F(dp1 dp1Var, long j) throws IOException {
        dp1Var.getClass();
        try {
            long jF = this.t.F(dp1Var, j);
            pyc pycVar = this.v;
            if (jF != -1) {
                dp1Var.l(pycVar.t, dp1Var.t - jF, jF);
                pycVar.c();
                return jF;
            }
            if (!this.q) {
                this.q = true;
                pycVar.close();
            }
            return -1L;
        } catch (IOException e) {
            if (this.q) {
                throw e;
            }
            this.q = true;
            this.u.a();
            throw e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        boolean zF;
        if (!this.q) {
            TimeZone timeZone = ohk.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zF = ohk.f(this, 100);
            } catch (IOException unused) {
                zF = false;
            }
            if (!zF) {
                this.q = true;
                this.u.a();
            }
        }
        this.t.close();
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return this.t.d();
    }
}
