package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class um6 implements l1g {
    public final long q;
    public boolean t;
    public final dp1 u = new dp1();
    public final dp1 v = new dp1();
    public boolean w;
    public final /* synthetic */ wm6 x;

    public um6(wm6 wm6Var, long j, boolean z) {
        this.x = wm6Var;
        this.q = j;
        this.t = z;
    }

    @Override // defpackage.l1g
    public final long F(dp1 dp1Var, long j) throws Throwable {
        boolean z;
        Throwable sbgVar;
        long j2;
        long jF;
        dp1Var.getClass();
        long j3 = 0;
        if (j < 0) {
            ds.g(tb2.m("byteCount < 0: ", j));
            return 0L;
        }
        while (true) {
            wm6 wm6Var = this.x;
            synchronized (wm6Var) {
                wm6Var.t.getClass();
                tm6 tm6Var = wm6Var.A;
                z = true;
                boolean z2 = tm6Var.u || tm6Var.q;
                if (z2) {
                    wm6Var.B.h();
                }
                try {
                    if (wm6Var.g() == null || this.t) {
                        sbgVar = null;
                    } else {
                        sbgVar = wm6Var.E;
                        if (sbgVar == null) {
                            zx4 zx4VarG = wm6Var.g();
                            zx4VarG.getClass();
                            sbgVar = new sbg(zx4VarG);
                        }
                    }
                    if (this.w) {
                        throw new IOException("stream closed");
                    }
                    dp1 dp1Var2 = this.v;
                    long j4 = dp1Var2.t;
                    if (j4 > j3) {
                        jF = dp1Var2.F(dp1Var, Math.min(j, j4));
                        y8k.b(wm6Var.u, jF, 0L, 2);
                        long jA = wm6Var.u.a();
                        if (sbgVar == null) {
                            j2 = j3;
                            if (jA >= wm6Var.t.I.a() / 2) {
                                wm6Var.t.v(wm6Var.q, jA);
                                y8k.b(wm6Var.u, 0L, jA, 1);
                            }
                        } else {
                            j2 = j3;
                        }
                        z = false;
                    } else {
                        j2 = j3;
                        if (this.t || sbgVar != null) {
                            z = false;
                        } else {
                            try {
                                wm6Var.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        }
                        jF = -1;
                    }
                    if (z2) {
                        wm6Var.B.k();
                    }
                } catch (Throwable th) {
                    if (z2) {
                        wm6Var.B.k();
                    }
                    throw th;
                }
            }
            this.x.t.H.getClass();
            if (!z) {
                if (jF != -1) {
                    return jF;
                }
                if (sbgVar == null) {
                    return -1L;
                }
                throw sbgVar;
            }
            j3 = j2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        wm6 wm6Var = this.x;
        synchronized (wm6Var) {
            this.w = true;
            dp1 dp1Var = this.v;
            j = dp1Var.t;
            dp1Var.c();
            wm6Var.notifyAll();
        }
        if (j > 0) {
            wm6 wm6Var2 = this.x;
            TimeZone timeZone = ohk.a;
            wm6Var2.t.m(j);
        }
        this.x.a();
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return this.x.B;
    }
}
