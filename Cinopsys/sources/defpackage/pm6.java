package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class pm6 implements Closeable {
    public static final lce R;
    public final nyg A;
    public final nyg B;
    public final ya6 C;
    public long D;
    public long E;
    public long F;
    public long G;
    public final tg5 H;
    public final lce I;
    public lce J;
    public final y8k K;
    public long L;
    public long M;
    public final ai2 N;
    public final xm6 O;
    public final gi1 P;
    public final LinkedHashSet Q;
    public final om6 q;
    public final LinkedHashMap t = new LinkedHashMap();
    public final String u;
    public int v;
    public int w;
    public boolean x;
    public final oyg y;
    public final nyg z;

    static {
        lce lceVar = new lce();
        lceVar.b(4, 65535);
        lceVar.b(5, 16384);
        R = lceVar;
    }

    public pm6(bm2 bm2Var) {
        this.q = (om6) bm2Var.w;
        String str = (String) bm2Var.v;
        if (str == null) {
            e77.X("connectionName");
            throw null;
        }
        this.u = str;
        this.w = 3;
        oyg oygVar = (oyg) bm2Var.t;
        this.y = oygVar;
        this.z = oygVar.d();
        this.A = oygVar.d();
        this.B = oygVar.d();
        this.C = ya6.H;
        this.H = (tg5) bm2Var.x;
        lce lceVar = new lce();
        lceVar.b(4, 16777216);
        this.I = lceVar;
        lce lceVar2 = R;
        this.J = lceVar2;
        this.K = new y8k(0);
        this.M = lceVar2.a();
        ai2 ai2Var = (ai2) bm2Var.u;
        if (ai2Var == null) {
            e77.X("socket");
            throw null;
        }
        this.N = ai2Var;
        this.O = new xm6((pyc) ai2Var.v);
        this.P = new gi1(this, new sm6((qyc) ai2Var.u));
        this.Q = new LinkedHashSet();
    }

    public final void c(zx4 zx4Var, zx4 zx4Var2, IOException iOException) {
        int i;
        Object[] array;
        TimeZone timeZone = ohk.a;
        try {
            l(zx4Var);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.t.isEmpty()) {
                array = null;
            } else {
                array = this.t.values().toArray(new wm6[0]);
                this.t.clear();
            }
        }
        wm6[] wm6VarArr = (wm6[]) array;
        if (wm6VarArr != null) {
            for (wm6 wm6Var : wm6VarArr) {
                try {
                    wm6Var.d(zx4Var2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.O.close();
        } catch (IOException unused3) {
        }
        try {
            this.N.cancel();
        } catch (IOException unused4) {
        }
        this.z.g();
        this.A.g();
        this.B.g();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c(zx4.u, zx4.z, null);
    }

    public final wm6 g(int i) {
        wm6 wm6Var;
        synchronized (this) {
            wm6Var = (wm6) this.t.get(Integer.valueOf(i));
        }
        return wm6Var;
    }

    public final wm6 i(int i) {
        wm6 wm6Var;
        synchronized (this) {
            wm6Var = (wm6) this.t.remove(Integer.valueOf(i));
            notifyAll();
        }
        return wm6Var;
    }

    public final void l(zx4 zx4Var) {
        synchronized (this.O) {
            synchronized (this) {
                if (!this.x) {
                    this.x = true;
                    this.O.l(this.v, zx4Var, mhk.a);
                }
            }
        }
    }

    public final void m(long j) {
        synchronized (this) {
            y8k.b(this.K, j, 0L, 2);
            long jA = this.K.a();
            if (jA >= this.I.a() / 2) {
                v(0, jA);
                y8k.b(this.K, 0L, jA, 1);
            }
            tg5 tg5Var = this.H;
            y8k y8kVar = this.K;
            tg5Var.getClass();
            y8kVar.getClass();
        }
    }

    public final void p(int i, boolean z, dp1 dp1Var, long j) {
        long j2;
        long j3;
        int iMin;
        long j4;
        if (j == 0) {
            this.O.g(z, i, dp1Var, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        j2 = this.L;
                        j3 = this.M;
                        if (j2 >= j3) {
                            if (!this.t.containsKey(Integer.valueOf(i))) {
                                throw new IOException("stream closed");
                            }
                            wait();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                iMin = Math.min((int) Math.min(j, j3 - j2), this.O.u);
                j4 = iMin;
                this.L += j4;
            }
            j -= j4;
            this.O.g(z && j == 0, i, dp1Var, iMin);
        }
    }

    public final void r(int i, zx4 zx4Var) {
        nyg.c(this.z, this.u + '[' + i + "] writeSynReset", 0L, new mm6((Object) this, i, (Object) zx4Var, (byte) 0), 6);
    }

    public final void v(final int i, final long j) {
        nyg.c(this.z, this.u + '[' + i + "] windowUpdate", 0L, new et5() { // from class: lm6
            @Override // defpackage.et5
            public final Object b() {
                pm6 pm6Var = this.q;
                try {
                    pm6Var.O.v(i, j);
                } catch (IOException e) {
                    zx4 zx4Var = zx4.v;
                    pm6Var.c(zx4Var, zx4Var, e);
                }
                return woi.a;
            }
        }, 6);
    }
}
