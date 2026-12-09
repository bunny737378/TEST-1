package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes2.dex */
public final class zz4 extends bq5 {
    public final long t;
    public final boolean u;
    public boolean v;
    public long w;
    public boolean x;
    public boolean y;
    public final /* synthetic */ b05 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz4(b05 b05Var, ssf ssfVar, long j, boolean z) {
        super(ssfVar);
        ssfVar.getClass();
        this.z = b05Var;
        this.t = j;
        this.u = z;
        this.x = z;
    }

    @Override // defpackage.bq5, defpackage.ssf
    public final void V(dp1 dp1Var, long j) throws IOException {
        if (this.y) {
            ds.r("closed");
            return;
        }
        long j2 = this.t;
        if (j2 != -1 && this.w + j > j2) {
            throw new ProtocolException("expected " + this.t + " bytes but received " + (this.w + j));
        }
        try {
            if (this.x) {
                this.x = false;
                ((uyc) this.z.c).w.getClass();
            }
            this.q.V(dp1Var, j);
            this.w += j;
        } catch (IOException e) {
            IOException iOExceptionC = c(e);
            iOExceptionC.getClass();
            throw iOExceptionC;
        }
    }

    public final IOException c(IOException iOException) {
        if (this.v) {
            return iOException;
        }
        this.v = true;
        return b05.a(this.z, this.u, iOException, 4);
    }

    @Override // defpackage.bq5, defpackage.ssf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.y) {
            return;
        }
        this.y = true;
        long j = this.t;
        if (j != -1 && this.w != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            c(null);
        } catch (IOException e) {
            IOException iOExceptionC = c(e);
            iOExceptionC.getClass();
            throw iOExceptionC;
        }
    }

    @Override // defpackage.bq5, defpackage.ssf, java.io.Flushable
    public final void flush() throws IOException {
        try {
            super.flush();
        } catch (IOException e) {
            IOException iOExceptionC = c(e);
            iOExceptionC.getClass();
            throw iOExceptionC;
        }
    }
}
