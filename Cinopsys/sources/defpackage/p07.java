package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class p07 implements l1g {
    public final qyc q;
    public final Inflater t;
    public int u;
    public boolean v;

    public p07(qyc qycVar, Inflater inflater) {
        this.q = qycVar;
        this.t = inflater;
    }

    @Override // defpackage.l1g
    public final long F(dp1 dp1Var, long j) throws IOException {
        long j2;
        dp1Var.getClass();
        while (j >= 0) {
            if (this.v) {
                ds.r("closed");
                return 0L;
            }
            qyc qycVar = this.q;
            Inflater inflater = this.t;
            if (j != 0) {
                try {
                    q5e q5eVarW = dp1Var.W(1);
                    int iMin = (int) Math.min(j, 8192 - q5eVarW.c);
                    if (inflater.needsInput() && !qycVar.t()) {
                        q5e q5eVar = qycVar.t.q;
                        q5eVar.getClass();
                        int i = q5eVar.c;
                        int i2 = q5eVar.b;
                        int i3 = i - i2;
                        this.u = i3;
                        inflater.setInput(q5eVar.a, i2, i3);
                    }
                    int iInflate = inflater.inflate(q5eVarW.a, q5eVarW.c, iMin);
                    int i4 = this.u;
                    if (i4 != 0) {
                        int remaining = i4 - inflater.getRemaining();
                        this.u -= remaining;
                        qycVar.B(remaining);
                    }
                    if (iInflate > 0) {
                        q5eVarW.c += iInflate;
                        j2 = iInflate;
                        dp1Var.t += j2;
                    } else {
                        if (q5eVarW.b == q5eVarW.c) {
                            dp1Var.q = q5eVarW.a();
                            t5e.a(q5eVarW);
                        }
                        j2 = 0;
                    }
                } catch (DataFormatException e) {
                    throw new IOException(e);
                }
            } else {
                j2 = 0;
            }
            if (j2 > 0) {
                return j2;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
            if (qycVar.t()) {
                throw new EOFException("source exhausted prematurely");
            }
        }
        ds.g(tb2.m("byteCount < 0: ", j));
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.v) {
            return;
        }
        this.t.end();
        this.v = true;
        this.q.close();
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return this.q.q.d();
    }
}
