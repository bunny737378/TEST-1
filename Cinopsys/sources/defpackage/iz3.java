package defpackage;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes3.dex */
public final class iz3 implements ssf {
    public final /* synthetic */ byte q = 1;
    public boolean t;
    public final Object u;
    public final Object v;

    public iz3(hm6 hm6Var) {
        this.v = hm6Var;
        this.u = new dq5(((pyc) hm6Var.c.v).q.d());
    }

    @Override // defpackage.ssf
    public final void V(dp1 dp1Var, long j) throws IOException {
        byte b = this.q;
        Object obj = this.v;
        switch (b) {
            case 0:
                Deflater deflater = (Deflater) obj;
                dp1Var.getClass();
                ayc.n(dp1Var.t, 0L, j);
                long j2 = j;
                while (j2 > 0) {
                    q5e q5eVar = dp1Var.q;
                    q5eVar.getClass();
                    int iMin = (int) Math.min(j2, q5eVar.c - q5eVar.b);
                    deflater.setInput(q5eVar.a, q5eVar.b, iMin);
                    c(false);
                    long j3 = iMin;
                    dp1Var.t -= j3;
                    int i = q5eVar.b + iMin;
                    q5eVar.b = i;
                    if (i == q5eVar.c) {
                        dp1Var.q = q5eVar.a();
                        t5e.a(q5eVar);
                    }
                    j2 -= j3;
                }
                deflater.setInput(k2g.c, 0, 0);
                break;
            default:
                if (!this.t) {
                    mhk.a(dp1Var.t, 0L, j);
                    ((pyc) ((hm6) obj).c.v).V(dp1Var, j);
                } else {
                    ds.r("closed");
                }
                break;
        }
    }

    public final void c(boolean z) throws IOException {
        q5e q5eVarW;
        Deflater deflater = (Deflater) this.v;
        pyc pycVar = (pyc) this.u;
        dp1 dp1Var = pycVar.t;
        while (true) {
            q5eVarW = dp1Var.W(1);
            byte[] bArr = q5eVarW.a;
            try {
                int i = q5eVarW.c;
                int i2 = 8192 - i;
                int iDeflate = z ? deflater.deflate(bArr, i, i2, 2) : deflater.deflate(bArr, i, i2);
                if (iDeflate > 0) {
                    q5eVarW.c += iDeflate;
                    dp1Var.t += (long) iDeflate;
                    pycVar.c();
                } else if (deflater.needsInput()) {
                    break;
                }
            } catch (IllegalStateException e) {
                throw new IOException("Deflater already closed", e);
            } catch (NullPointerException e2) {
                throw new IOException("Deflater already closed", e2);
            }
        }
        if (q5eVarW.b == q5eVarW.c) {
            dp1Var.q = q5eVarW.a();
            t5e.a(q5eVarW);
        }
    }

    @Override // defpackage.ssf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        byte b = this.q;
        Object obj = this.u;
        Object obj2 = this.v;
        switch (b) {
            case 0:
                Deflater deflater = (Deflater) obj2;
                if (this.t) {
                    return;
                }
                deflater.finish();
                c(false);
                th = null;
                try {
                    deflater.end();
                    break;
                } catch (Throwable th) {
                    if (th == null) {
                        th = th;
                    }
                }
                try {
                    ((pyc) obj).close();
                    break;
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    }
                }
                this.t = true;
                if (th != null) {
                    throw th;
                }
                return;
            default:
                hm6 hm6Var = (hm6) obj2;
                if (this.t) {
                    return;
                }
                this.t = true;
                ((pyc) hm6Var.c.v).flush();
                dq5 dq5Var = (dq5) obj;
                kbh kbhVar = dq5Var.e;
                dq5Var.e = kbh.d;
                kbhVar.a();
                kbhVar.b();
                hm6Var.d = (byte) 3;
                return;
        }
    }

    @Override // defpackage.ssf
    public final kbh d() {
        byte b = this.q;
        Object obj = this.u;
        switch (b) {
            case 0:
                return ((pyc) obj).q.d();
            default:
                return (dq5) obj;
        }
    }

    @Override // defpackage.ssf, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.q) {
            case 0:
                c(true);
                ((pyc) this.u).flush();
                break;
            default:
                if (!this.t) {
                    ((pyc) ((hm6) this.v).c.v).flush();
                }
                break;
        }
    }

    public final String toString() {
        switch (this.q) {
            case 0:
                return "DeflaterSink(" + ((pyc) this.u) + ')';
            default:
                return super.toString();
        }
    }

    public iz3(pyc pycVar, Deflater deflater) {
        this.u = pycVar;
        this.v = deflater;
    }
}
