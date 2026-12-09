package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class jva implements ssf {
    public final OutputStream q;
    public final kbh t;

    public jva(OutputStream outputStream, kbh kbhVar) {
        this.q = outputStream;
        this.t = kbhVar;
    }

    @Override // defpackage.ssf
    public final void V(dp1 dp1Var, long j) throws IOException {
        ayc.n(dp1Var.t, 0L, j);
        while (j > 0) {
            this.t.f();
            q5e q5eVar = dp1Var.q;
            q5eVar.getClass();
            int iMin = (int) Math.min(j, q5eVar.c - q5eVar.b);
            this.q.write(q5eVar.a, q5eVar.b, iMin);
            int i = q5eVar.b + iMin;
            q5eVar.b = i;
            long j2 = iMin;
            j -= j2;
            dp1Var.t -= j2;
            if (i == q5eVar.c) {
                dp1Var.q = q5eVar.a();
                t5e.a(q5eVar);
            }
        }
    }

    @Override // defpackage.ssf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.q.close();
    }

    @Override // defpackage.ssf
    public final kbh d() {
        return this.t;
    }

    @Override // defpackage.ssf, java.io.Flushable
    public final void flush() throws IOException {
        this.q.flush();
    }

    public final String toString() {
        return "sink(" + this.q + ')';
    }
}
