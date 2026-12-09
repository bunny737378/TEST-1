package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class xm6 implements Closeable {
    public static final Logger x = Logger.getLogger(im6.class.getName());
    public final pyc q;
    public final dp1 t;
    public int u;
    public boolean v;
    public final rl6 w;

    public xm6(pyc pycVar) {
        this.q = pycVar;
        dp1 dp1Var = new dp1();
        this.t = dp1Var;
        this.u = 16384;
        this.w = new rl6(dp1Var);
    }

    public final void c(lce lceVar) {
        lceVar.getClass();
        synchronized (this) {
            if (this.v) {
                throw new IOException("closed");
            }
            int i = this.u;
            int i2 = lceVar.a;
            if ((i2 & 32) != 0) {
                i = lceVar.b[5];
            }
            this.u = i;
            if (((i2 & 2) != 0 ? lceVar.b[1] : -1) != -1) {
                rl6 rl6Var = this.w;
                int iMin = Math.min((i2 & 2) != 0 ? lceVar.b[1] : -1, 16384);
                int i3 = rl6Var.d;
                if (i3 != iMin) {
                    if (iMin < i3) {
                        rl6Var.b = Math.min(rl6Var.b, iMin);
                    }
                    rl6Var.c = true;
                    rl6Var.d = iMin;
                    int i4 = rl6Var.h;
                    if (iMin < i4) {
                        if (iMin == 0) {
                            ga6[] ga6VarArr = rl6Var.e;
                            ze0.H0(0, ga6VarArr.length, null, ga6VarArr);
                            rl6Var.f = rl6Var.e.length - 1;
                            rl6Var.g = 0;
                            rl6Var.h = 0;
                        } else {
                            rl6Var.a(i4 - iMin);
                        }
                    }
                }
            }
            i(0, 0, 4, 1);
            this.q.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            this.v = true;
            this.q.close();
        }
    }

    public final void flush() {
        synchronized (this) {
            if (this.v) {
                throw new IOException("closed");
            }
            this.q.flush();
        }
    }

    public final void g(boolean z, int i, dp1 dp1Var, int i2) {
        synchronized (this) {
            if (this.v) {
                throw new IOException("closed");
            }
            i(i, i2, 0, z ? 1 : 0);
            if (i2 > 0) {
                pyc pycVar = this.q;
                dp1Var.getClass();
                pycVar.V(dp1Var, i2);
            }
        }
    }

    public final void i(int i, int i2, int i3, int i4) {
        if (i3 != 8) {
            Level level = Level.FINE;
            Logger logger = x;
            if (logger.isLoggable(level)) {
                logger.fine(im6.b(false, i, i2, i3, i4));
            }
        }
        if (i2 > this.u) {
            w46.d(this.u, i2, ": ", "FRAME_SIZE_ERROR length > ");
            return;
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            ds.g(bjb.C(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = mhk.a;
        pyc pycVar = this.q;
        pycVar.writeByte((i2 >>> 16) & 255);
        pycVar.writeByte((i2 >>> 8) & 255);
        pycVar.writeByte(i2 & 255);
        pycVar.writeByte(i3 & 255);
        pycVar.writeByte(i4 & 255);
        pycVar.g(i & Integer.MAX_VALUE);
    }

    public final void l(int i, zx4 zx4Var, byte[] bArr) {
        synchronized (this) {
            if (this.v) {
                throw new IOException("closed");
            }
            if (zx4Var.q == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            i(0, bArr.length + 8, 7, 0);
            this.q.g(i);
            this.q.g(zx4Var.q);
            if (bArr.length != 0) {
                pyc pycVar = this.q;
                if (pycVar.u) {
                    throw new IllegalStateException("closed");
                }
                pycVar.t.write(bArr, 0, bArr.length);
                pycVar.c();
            }
            this.q.flush();
        }
    }

    public final void m(boolean z, int i, ArrayList arrayList) {
        synchronized (this) {
            if (this.v) {
                throw new IOException("closed");
            }
            this.w.d(arrayList);
            long j = this.t.t;
            long jMin = Math.min(this.u, j);
            int i2 = j == jMin ? 4 : 0;
            if (z) {
                i2 |= 1;
            }
            i(i, (int) jMin, 1, i2);
            this.q.V(this.t, jMin);
            if (j > jMin) {
                long j2 = j - jMin;
                while (j2 > 0) {
                    long jMin2 = Math.min(this.u, j2);
                    j2 -= jMin2;
                    i(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                    this.q.V(this.t, jMin2);
                }
            }
        }
    }

    public final void p(int i, int i2, boolean z) {
        synchronized (this) {
            if (this.v) {
                throw new IOException("closed");
            }
            i(0, 8, 6, z ? 1 : 0);
            this.q.g(i);
            this.q.g(i2);
            this.q.flush();
        }
    }

    public final void r(int i, zx4 zx4Var) {
        synchronized (this) {
            if (this.v) {
                throw new IOException("closed");
            }
            if (zx4Var.q == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            i(i, 4, 3, 0);
            this.q.g(zx4Var.q);
            this.q.flush();
        }
    }

    public final void v(int i, long j) {
        synchronized (this) {
            if (this.v) {
                throw new IOException("closed");
            }
            if (j == 0 || j > 2147483647L) {
                throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
            }
            Logger logger = x;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(im6.c(i, 4, j, false));
            }
            i(i, 4, 8, 0);
            this.q.g((int) j);
            this.q.flush();
        }
    }
}
