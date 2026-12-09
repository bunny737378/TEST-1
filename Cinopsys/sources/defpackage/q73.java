package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q73 extends rr9 implements nh4, qh7, b8e {
    public rg1 G;
    public u73 H;
    public float I = 1.0f;
    public boolean J;
    public String K;
    public j63 L;
    public final jj0 M;

    public q73(jj0 jj0Var, rg1 rg1Var, u73 u73Var, boolean z, String str, j63 j63Var) {
        this.G = rg1Var;
        this.H = u73Var;
        this.J = z;
        this.K = str;
        this.L = j63Var;
        this.M = jj0Var;
    }

    @Override // defpackage.qh7
    public final int D0(og8 og8Var, sa9 sa9Var, int i) {
        long jB = h63.b(0, i, 0, 0, 13);
        j63 j63Var = this.L;
        if (j63Var != null) {
            j63Var.g(jB);
        }
        if (this.M.h() == 9205357640488583168L) {
            return sa9Var.e0(i);
        }
        long jU1 = u1(jB);
        return Math.max(g63.i(jU1), sa9Var.e0(i));
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        oy1 oy1Var = ei7Var.q;
        long jT1 = t1(oy1Var.i());
        long jA = this.G.a(awi.d(jT1), awi.d(oy1Var.i()), ei7Var.getLayoutDirection());
        int i = (int) (jA >> 32);
        int i2 = (int) (jA & 4294967295L);
        ai2 ai2Var = oy1Var.t;
        long jO = ai2Var.O();
        ai2Var.H().j();
        try {
            p26 p26Var = (p26) ai2Var.t;
            if (this.J) {
                p26.k(p26Var, 0.0f, 0.0f, 31);
            }
            p26Var.E(i, i2);
            this.M.g(ei7Var, jT1, this.I, null);
            ai2Var.H().q();
            ai2Var.j0(jO);
            ei7Var.a();
        } catch (Throwable th) {
            lra.v(ai2Var, jO);
            throw th;
        }
    }

    @Override // defpackage.qh7
    public final int O0(og8 og8Var, sa9 sa9Var, int i) {
        long jB = h63.b(0, 0, 0, i, 7);
        j63 j63Var = this.L;
        if (j63Var != null) {
            j63Var.g(jB);
        }
        if (this.M.h() == 9205357640488583168L) {
            return sa9Var.u(i);
        }
        long jU1 = u1(jB);
        return Math.max(g63.j(jU1), sa9Var.u(i));
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        String str = this.K;
        if (str != null) {
            j8e.j(l8eVar, str);
            j8e.r(l8eVar, 5);
        }
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        j63 j63Var = this.L;
        if (j63Var != null) {
            j63Var.g(j);
        }
        lib libVarI = sa9Var.I(u1(j));
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new p0(libVarI, (byte) 0));
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    @Override // defpackage.qh7
    public final int k(og8 og8Var, sa9 sa9Var, int i) {
        long jB = h63.b(0, 0, 0, i, 7);
        j63 j63Var = this.L;
        if (j63Var != null) {
            j63Var.g(jB);
        }
        if (this.M.h() == 9205357640488583168L) {
            return sa9Var.D(i);
        }
        long jU1 = u1(jB);
        return Math.max(g63.j(jU1), sa9Var.D(i));
    }

    @Override // defpackage.rr9
    public final void l1() {
        hc3 hc3VarH1 = h1();
        jj0 jj0Var = this.M;
        jj0Var.D = hc3VarH1;
        jj0Var.e();
    }

    @Override // defpackage.rr9
    public final void m1() {
        this.M.d();
    }

    @Override // defpackage.rr9
    public final void n1() {
        this.M.l(null);
    }

    @Override // defpackage.qh7
    public final int s0(og8 og8Var, sa9 sa9Var, int i) {
        long jB = h63.b(0, i, 0, 0, 13);
        j63 j63Var = this.L;
        if (j63Var != null) {
            j63Var.g(jB);
        }
        if (this.M.h() == 9205357640488583168L) {
            return sa9Var.d(i);
        }
        long jU1 = u1(jB);
        return Math.max(g63.i(jU1), sa9Var.d(i));
    }

    public final long t1(long j) {
        if (ysf.c(j)) {
            return 0L;
        }
        long jH = this.M.h();
        if (jH != 9205357640488583168L) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jH >> 32));
            if (Math.abs(fIntBitsToFloat) > Float.MAX_VALUE) {
                fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
            }
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jH & 4294967295L));
            if (Math.abs(fIntBitsToFloat2) > Float.MAX_VALUE) {
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
            long jB = this.H.b(jFloatToRawIntBits, j);
            if (Math.abs(Float.intBitsToFloat((int) (jB >> 32))) <= Float.MAX_VALUE && Math.abs(Float.intBitsToFloat((int) (4294967295L & jB))) <= Float.MAX_VALUE) {
                return rn3.X(jFloatToRawIntBits, jB);
            }
        }
        return j;
    }

    public final long u1(long j) {
        float fJ;
        int i;
        float f;
        boolean zF = g63.f(j);
        boolean zE = g63.e(j);
        if (!zF || !zE) {
            boolean z = g63.d(j) && g63.c(j);
            jj0 jj0Var = this.M;
            long jH = jj0Var.h();
            if (jH != 9205357640488583168L) {
                if (!z || (!zF && !zE)) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jH >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jH & 4294967295L));
                    if (Math.abs(fIntBitsToFloat) <= Float.MAX_VALUE) {
                        int i2 = awi.b;
                        float fJ2 = g63.j(j);
                        float fH = g63.h(j);
                        if (fIntBitsToFloat < fJ2) {
                            fIntBitsToFloat = fJ2;
                        }
                        if (fIntBitsToFloat <= fH) {
                            fH = fIntBitsToFloat;
                        }
                        fJ = fH;
                    } else {
                        fJ = g63.j(j);
                    }
                    if (Math.abs(fIntBitsToFloat2) <= Float.MAX_VALUE) {
                        int i3 = awi.b;
                        float fI = g63.i(j);
                        float fG = g63.g(j);
                        if (fIntBitsToFloat2 < fI) {
                            fIntBitsToFloat2 = fI;
                        }
                        if (fIntBitsToFloat2 <= fG) {
                            fG = fIntBitsToFloat2;
                        }
                        f = fG;
                    } else {
                        i = g63.i(j);
                    }
                    long jT1 = t1((((long) Float.floatToRawIntBits(fJ)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
                    return g63.a(j, h63.g(ul8.R(Float.intBitsToFloat((int) (jT1 >> 32))), j), 0, h63.f(ul8.R(Float.intBitsToFloat((int) (jT1 & 4294967295L))), j), 0, 10);
                }
                fJ = g63.h(j);
                i = g63.g(j);
                f = i;
                long jT2 = t1((((long) Float.floatToRawIntBits(fJ)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
                return g63.a(j, h63.g(ul8.R(Float.intBitsToFloat((int) (jT2 >> 32))), j), 0, h63.f(ul8.R(Float.intBitsToFloat((int) (jT2 & 4294967295L))), j), 0, 10);
            }
            if (z && ((hj0) jj0Var.L.q.getValue()).a() != null) {
                return g63.a(j, g63.h(j), 0, g63.g(j), 0, 10);
            }
        }
        return j;
    }
}
