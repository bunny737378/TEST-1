package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes.dex */
public final class a05 extends cq5 {
    public final long t;
    public final boolean u;
    public long v;
    public boolean w;
    public boolean x;
    public boolean y;
    public final /* synthetic */ b05 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a05(b05 b05Var, l1g l1gVar, long j, boolean z) {
        super(l1gVar);
        l1gVar.getClass();
        this.z = b05Var;
        this.t = j;
        this.u = z;
        this.w = true;
        if (j == 0) {
            c(null);
        }
    }

    @Override // defpackage.cq5, defpackage.l1g
    public final long F(dp1 dp1Var, long j) throws IOException {
        dp1Var.getClass();
        if (this.y) {
            ds.r("closed");
            return 0L;
        }
        try {
            long jF = this.q.F(dp1Var, j);
            if (this.w) {
                this.w = false;
                ((uyc) this.z.c).w.getClass();
            }
            if (jF == -1) {
                c(null);
                return -1L;
            }
            long j2 = this.v + jF;
            long j3 = this.t;
            if (j3 == -1 || j2 <= j3) {
                this.v = j2;
                if (((d05) this.z.e).c()) {
                    c(null);
                }
                return jF;
            }
            throw new ProtocolException("expected " + this.t + " bytes but received " + j2);
        } catch (IOException e) {
            IOException iOExceptionC = c(e);
            iOExceptionC.getClass();
            throw iOExceptionC;
        }
    }

    public final IOException c(IOException iOException) {
        if (this.x) {
            return iOException;
        }
        this.x = true;
        if (iOException == null && this.w) {
            this.w = false;
            ((uyc) this.z.c).w.getClass();
        }
        return b05.a(this.z, this.u, iOException, 8);
    }

    @Override // defpackage.cq5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.y) {
            return;
        }
        this.y = true;
        try {
            super.close();
            c(null);
        } catch (IOException e) {
            IOException iOExceptionC = c(e);
            iOExceptionC.getClass();
            throw iOExceptionC;
        }
    }
}
