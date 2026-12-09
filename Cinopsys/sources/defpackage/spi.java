package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class spi extends sbd implements l1g {
    public final xh9 t;
    public final long u;

    public spi(xh9 xh9Var, long j) {
        this.t = xh9Var;
        this.u = j;
    }

    @Override // defpackage.l1g
    public final long F(dp1 dp1Var, long j) {
        dp1Var.getClass();
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }

    @Override // defpackage.sbd
    public final wp1 Y() {
        return new qyc(this);
    }

    @Override // defpackage.sbd
    public final long c() {
        return this.u;
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return kbh.d;
    }

    @Override // defpackage.sbd
    public final xh9 g() {
        return this.t;
    }

    @Override // defpackage.sbd, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
