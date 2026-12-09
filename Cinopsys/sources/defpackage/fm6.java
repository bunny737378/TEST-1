package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class fm6 extends cm6 {
    public long w;
    public final /* synthetic */ hm6 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm6(hm6 hm6Var, br6 br6Var, long j) {
        super(hm6Var, br6Var);
        br6Var.getClass();
        this.x = hm6Var;
        this.w = j;
        if (j == 0) {
            c(pa6.t);
        }
    }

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
        long j2 = this.w;
        if (j2 == 0) {
            return -1L;
        }
        long jF = super.F(dp1Var, Math.min(j2, j));
        if (jF == -1) {
            this.x.b.e();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            c(hm6.f);
            throw protocolException;
        }
        long j3 = this.w - jF;
        this.w = j3;
        if (j3 == 0) {
            c(pa6.t);
        }
        return jF;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zF;
        if (this.u) {
            return;
        }
        if (this.w != 0) {
            TimeZone timeZone = ohk.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zF = ohk.f(this, 100);
            } catch (IOException unused) {
                zF = false;
            }
            if (!zF) {
                this.x.b.e();
                c(hm6.f);
            }
        }
        this.u = true;
    }
}
