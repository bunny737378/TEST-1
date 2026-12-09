package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class mr5 extends cq5 {
    public static final xt1 u;
    public final dp1 t;

    static {
        xt1 xt1Var = xt1.v;
        u = pp6.j("0021F904");
    }

    public mr5(wp1 wp1Var) {
        super(wp1Var);
        this.t = new dp1();
    }

    @Override // defpackage.cq5, defpackage.l1g
    public final long F(dp1 dp1Var, long j) {
        long j2;
        long j3;
        c(j);
        dp1 dp1Var2 = this.t;
        long j4 = 0;
        if (dp1Var2.t == 0) {
            return j == 0 ? 0L : -1L;
        }
        long j5 = 0;
        loop0: while (true) {
            long jP = -1;
            while (true) {
                xt1 xt1Var = u;
                j2 = j4;
                jP = dp1Var2.p(xt1Var.q[0], jP + 1, Long.MAX_VALUE);
                if (jP == -1) {
                    break loop0;
                }
                if (!c(xt1Var.q.length) || !dp1Var2.v(jP, xt1Var, xt1Var.d())) {
                    j4 = 0;
                }
            }
            long jF = dp1Var2.F(dp1Var, jP + 4);
            if (jF < j2) {
                jF = j2;
            }
            j5 += jF;
            if (c(5L) && dp1Var2.m(4L) == 0 && (((dp1Var2.m(2L) & 255) << 8) | (dp1Var2.m(1L) & 255)) < 2) {
                dp1Var.j0(dp1Var2.m(j2));
                dp1Var.j0(10);
                dp1Var.j0(0);
                dp1Var2.R(3L);
            }
            j4 = 0;
        }
        if (j5 < j) {
            long jF2 = dp1Var2.F(dp1Var, j - j5);
            j3 = 0;
            if (jF2 < 0) {
                jF2 = 0;
            }
            j5 += jF2;
        } else {
            j3 = 0;
        }
        if (j5 == j3) {
            return -1L;
        }
        return j5;
    }

    public final boolean c(long j) {
        dp1 dp1Var = this.t;
        long j2 = dp1Var.t;
        if (j2 >= j) {
            return true;
        }
        long j3 = j - j2;
        return this.q.F(dp1Var, j3) == j3;
    }
}
