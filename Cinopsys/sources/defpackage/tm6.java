package defpackage;

import java.io.InterruptedIOException;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class tm6 implements ssf {
    public final boolean q;
    public final dp1 t = new dp1();
    public boolean u;
    public final /* synthetic */ wm6 v;

    public tm6(wm6 wm6Var, boolean z) {
        this.v = wm6Var;
        this.q = z;
    }

    @Override // defpackage.ssf
    public final void V(dp1 dp1Var, long j) {
        TimeZone timeZone = ohk.a;
        dp1 dp1Var2 = this.t;
        dp1Var2.V(dp1Var, j);
        while (dp1Var2.t >= 16384) {
            c(false);
        }
    }

    public final void c(boolean z) {
        long jMin;
        boolean z2;
        wm6 wm6Var = this.v;
        synchronized (wm6Var) {
            wm6Var.C.h();
            while (wm6Var.v >= wm6Var.w && !this.q && !this.u && wm6Var.g() == null) {
                try {
                    try {
                        wm6Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    wm6Var.C.k();
                    throw th;
                }
            }
            wm6Var.C.k();
            wm6Var.b();
            jMin = Math.min(wm6Var.w - wm6Var.v, this.t.t);
            wm6Var.v += jMin;
            z2 = z && jMin == this.t.t;
        }
        this.v.C.h();
        try {
            wm6 wm6Var2 = this.v;
            wm6Var2.t.p(wm6Var2.q, z2, this.t, jMin);
        } finally {
            this.v.C.k();
        }
    }

    @Override // defpackage.ssf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        wm6 wm6Var = this.v;
        TimeZone timeZone = ohk.a;
        synchronized (wm6Var) {
            if (this.u) {
                return;
            }
            boolean z = wm6Var.g() == null;
            wm6 wm6Var2 = this.v;
            if (!wm6Var2.A.q) {
                if (this.t.t > 0) {
                    while (this.t.t > 0) {
                        c(true);
                    }
                } else if (z) {
                    wm6Var2.t.p(wm6Var2.q, true, null, 0L);
                }
            }
            wm6 wm6Var3 = this.v;
            synchronized (wm6Var3) {
                this.u = true;
                wm6Var3.notifyAll();
            }
            this.v.t.O.flush();
            this.v.a();
        }
    }

    @Override // defpackage.ssf
    public final kbh d() {
        return this.v.C;
    }

    @Override // defpackage.ssf, java.io.Flushable
    public final void flush() {
        wm6 wm6Var = this.v;
        TimeZone timeZone = ohk.a;
        synchronized (wm6Var) {
            wm6Var.b();
        }
        while (this.t.t > 0) {
            c(false);
            this.v.t.O.flush();
        }
    }
}
