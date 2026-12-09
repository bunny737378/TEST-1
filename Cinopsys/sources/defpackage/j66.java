package defpackage;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes3.dex */
public final class j66 implements ssf {
    public final pyc q;
    public final Deflater t;
    public final iz3 u;
    public boolean v;
    public final CRC32 w;

    public j66(ssf ssfVar) {
        pyc pycVar = new pyc(ssfVar);
        this.q = pycVar;
        Deflater deflater = new Deflater(-1, true);
        this.t = deflater;
        this.u = new iz3(pycVar, deflater);
        this.w = new CRC32();
        dp1 dp1Var = pycVar.t;
        dp1Var.n0(8075);
        dp1Var.j0(8);
        dp1Var.j0(0);
        dp1Var.m0(0);
        dp1Var.j0(0);
        dp1Var.j0(0);
    }

    @Override // defpackage.ssf
    public final void V(dp1 dp1Var, long j) throws IOException {
        if (j < 0) {
            ds.g(tb2.m("byteCount < 0: ", j));
            return;
        }
        if (j == 0) {
            return;
        }
        q5e q5eVar = dp1Var.q;
        q5eVar.getClass();
        long j2 = j;
        while (j2 > 0) {
            int iMin = (int) Math.min(j2, q5eVar.c - q5eVar.b);
            this.w.update(q5eVar.a, q5eVar.b, iMin);
            j2 -= (long) iMin;
            q5eVar = q5eVar.f;
            q5eVar.getClass();
        }
        this.u.V(dp1Var, j);
    }

    @Override // defpackage.ssf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Deflater deflater = this.t;
        pyc pycVar = this.q;
        dp1 dp1Var = pycVar.t;
        if (this.v) {
            return;
        }
        iz3 iz3Var = this.u;
        ((Deflater) iz3Var.v).finish();
        iz3Var.c(false);
        int value = (int) this.w.getValue();
        if (pycVar.u) {
            throw new IllegalStateException("closed");
        }
        dp1Var.m0(ayc.c0(value));
        pycVar.c();
        int bytesRead = (int) deflater.getBytesRead();
        if (pycVar.u) {
            throw new IllegalStateException("closed");
        }
        dp1Var.m0(ayc.c0(bytesRead));
        pycVar.c();
        th = null;
        try {
            deflater.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            pycVar.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.v = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.ssf
    public final kbh d() {
        return this.q.q.d();
    }

    @Override // defpackage.ssf, java.io.Flushable
    public final void flush() throws IOException {
        this.u.flush();
    }
}
