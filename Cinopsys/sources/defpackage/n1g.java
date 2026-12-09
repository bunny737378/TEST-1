package defpackage;

import java.io.IOException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class n1g implements zs1 {
    public final ep1 b;
    private volatile pi2 closed;

    public n1g(ep1 ep1Var) {
        this.b = ep1Var;
    }

    @Override // defpackage.zs1
    public final void a(Throwable th) {
        String message;
        if (this.closed != null) {
            return;
        }
        if (th == null || (message = th.getMessage()) == null) {
            message = "Channel was cancelled";
        }
        this.closed = new pi2(new IOException(message, th));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zs1
    public final Throwable b() {
        Throwable th;
        pi2 pi2Var = this.closed;
        if (pi2Var == null || (th = pi2Var.a) == 0) {
            return null;
        }
        if (th instanceof ta3) {
            return ((ta3) th).a();
        }
        return th instanceof CancellationException ? v76.b(((CancellationException) th).getMessage(), pi2Var.a) : new si2(th);
    }

    @Override // defpackage.zs1
    public final Object d(int i, la3 la3Var) throws Throwable {
        Throwable thB = b();
        if (thB == null) {
            return Boolean.valueOf(this.b.request(i));
        }
        throw thB;
    }

    @Override // defpackage.zs1
    public final ep1 h() throws Throwable {
        Throwable thB = b();
        if (thB == null) {
            return this.b;
        }
        throw thB;
    }

    @Override // defpackage.zs1
    public final boolean i() {
        return this.b.t();
    }
}
