package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class q27 implements l1g {
    public final InputStream q;
    public final kbh t;

    public q27(InputStream inputStream, kbh kbhVar) {
        inputStream.getClass();
        this.q = inputStream;
        this.t = kbhVar;
    }

    @Override // defpackage.l1g
    public final long F(dp1 dp1Var, long j) throws IOException {
        dp1Var.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            ds.g(tb2.m("byteCount < 0: ", j));
            return 0L;
        }
        try {
            this.t.f();
            q5e q5eVarW = dp1Var.W(1);
            int i = this.q.read(q5eVarW.a, q5eVarW.c, (int) Math.min(j, 8192 - q5eVarW.c));
            if (i != -1) {
                q5eVarW.c += i;
                long j2 = i;
                dp1Var.t += j2;
                return j2;
            }
            if (q5eVarW.b != q5eVarW.c) {
                return -1L;
            }
            dp1Var.q = q5eVarW.a();
            t5e.a(q5eVarW);
            return -1L;
        } catch (AssertionError e) {
            if (khk.b(e)) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.q.close();
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return this.t;
    }

    public final String toString() {
        return "source(" + this.q + ')';
    }
}
