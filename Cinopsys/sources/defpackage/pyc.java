package defpackage;

import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class pyc implements vp1 {
    public final ssf q;
    public final dp1 t;
    public boolean u;

    public pyc(ssf ssfVar) {
        ssfVar.getClass();
        this.q = ssfVar;
        this.t = new dp1();
    }

    @Override // defpackage.vp1
    public final vp1 H(int i, byte[] bArr) {
        if (this.u) {
            ds.r("closed");
            return null;
        }
        this.t.write(bArr, 0, i);
        c();
        return this;
    }

    @Override // defpackage.vp1
    public final vp1 I(String str) {
        str.getClass();
        if (this.u) {
            ds.r("closed");
            return null;
        }
        this.t.p0(str);
        c();
        return this;
    }

    @Override // defpackage.ssf
    public final void V(dp1 dp1Var, long j) {
        dp1Var.getClass();
        if (this.u) {
            ds.r("closed");
        } else {
            this.t.V(dp1Var, j);
            c();
        }
    }

    @Override // defpackage.vp1
    public final vp1 X(xt1 xt1Var) {
        xt1Var.getClass();
        if (this.u) {
            ds.r("closed");
            return null;
        }
        this.t.h0(xt1Var);
        c();
        return this;
    }

    @Override // defpackage.vp1
    public final vp1 b0(long j) {
        if (this.u) {
            ds.r("closed");
            return null;
        }
        this.t.k0(j);
        c();
        return this;
    }

    public final vp1 c() {
        if (this.u) {
            ds.r("closed");
            return null;
        }
        dp1 dp1Var = this.t;
        long jG = dp1Var.g();
        if (jG > 0) {
            this.q.V(dp1Var, jG);
        }
        return this;
    }

    @Override // defpackage.ssf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ssf ssfVar = this.q;
        if (this.u) {
            return;
        }
        dp1 dp1Var = this.t;
        long j = dp1Var.t;
        if (j > 0) {
            ssfVar.V(dp1Var, j);
        }
        th = null;
        try {
            ssfVar.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.u = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.ssf
    public final kbh d() {
        return this.q.d();
    }

    @Override // defpackage.vp1
    public final OutputStream d0() {
        return new cp1(this, (byte) 1);
    }

    @Override // defpackage.ssf, java.io.Flushable
    public final void flush() {
        if (this.u) {
            ds.r("closed");
            return;
        }
        dp1 dp1Var = this.t;
        long j = dp1Var.t;
        ssf ssfVar = this.q;
        if (j > 0) {
            ssfVar.V(dp1Var, j);
        }
        ssfVar.flush();
    }

    public final vp1 g(int i) {
        if (this.u) {
            ds.r("closed");
            return null;
        }
        this.t.m0(i);
        c();
        return this;
    }

    public final vp1 i(int i, int i2, String str) {
        str.getClass();
        if (this.u) {
            ds.r("closed");
            return null;
        }
        this.t.o0(i, i2, str);
        c();
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.u;
    }

    public final vp1 l(int i) {
        if (this.u) {
            ds.r("closed");
            return null;
        }
        this.t.q0(i);
        c();
        return this;
    }

    public final String toString() {
        return "buffer(" + this.q + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.u) {
            ds.r("closed");
            return 0;
        }
        int iWrite = this.t.write(byteBuffer);
        c();
        return iWrite;
    }

    @Override // defpackage.vp1
    public final vp1 writeByte(int i) {
        if (this.u) {
            ds.r("closed");
            return null;
        }
        this.t.j0(i);
        c();
        return this;
    }
}
