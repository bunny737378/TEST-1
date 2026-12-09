package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface ph4 extends w04 {
    static void C(ph4 ph4Var, rt6 rt6Var, long j, yi1 yi1Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        if ((i & 16) != 0) {
            yi1Var = null;
        }
        ph4Var.U(rt6Var, j, yi1Var);
    }

    static void C0(ph4 ph4Var, xo1 xo1Var, float f, long j, gdg gdgVar, int i) {
        if ((i & 4) != 0) {
            j = ph4Var.Q0();
        }
        long j2 = j;
        qh4 qh4Var = gdgVar;
        if ((i & 16) != 0) {
            qh4Var = zb5.a;
        }
        ph4Var.S0(xo1Var, f, j2, qh4Var);
    }

    static void H(ph4 ph4Var, long j, long j2, long j3, long j4, qh4 qh4Var, float f, int i) {
        long j5 = (i & 2) != 0 ? 0L : j2;
        ph4Var.x0(j, j5, (i & 4) != 0 ? m0(ph4Var.i(), j5) : j3, j4, (i & 16) != 0 ? zb5.a : qh4Var, (i & 32) != 0 ? 1.0f : f);
    }

    static void H0(ph4 ph4Var, long j, long j2, long j3, float f, gdg gdgVar, int i, int i2) {
        long j4 = (i2 & 2) != 0 ? 0L : j2;
        ph4Var.G(j, j4, (i2 & 4) != 0 ? m0(ph4Var.i(), j4) : j3, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? zb5.a : gdgVar, (i2 & 64) != 0 ? 3 : i);
    }

    static void U0(ph4 ph4Var, xo1 xo1Var, long j, long j2, float f, qh4 qh4Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        ph4Var.o0(xo1Var, j3, (i2 & 4) != 0 ? m0(ph4Var.i(), j3) : j2, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? zb5.a : qh4Var, (i2 & 64) != 0 ? 3 : i);
    }

    static void V(ph4 ph4Var, long j, float f, float f2, long j2, long j3, float f3, qh4 qh4Var, int i) {
        long j4 = (i & 16) != 0 ? 0L : j2;
        ph4Var.L(j, f, f2, j4, (i & 32) != 0 ? m0(ph4Var.i(), j4) : j3, (i & 64) != 0 ? 1.0f : f3, qh4Var);
    }

    static void X0(ph4 ph4Var, long j, float f, long j2, float f2, qh4 qh4Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            f = ysf.b(ph4Var.i()) / 2.0f;
        }
        float f3 = f;
        if ((i2 & 4) != 0) {
            j2 = ph4Var.Q0();
        }
        ph4Var.n0(j, f3, j2, (i2 & 8) != 0 ? 1.0f : f2, (i2 & 16) != 0 ? zb5.a : qh4Var, (i2 & 64) != 0 ? 3 : i);
    }

    static void d1(ph4 ph4Var, ew ewVar, long j, float f, qh4 qh4Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            qh4Var = zb5.a;
        }
        ph4Var.q(ewVar, j, f2, qh4Var, (i & 32) != 0 ? 3 : 8);
    }

    static void g1(ph4 ph4Var, xo1 xo1Var, long j, long j2, long j3, qh4 qh4Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j4 = j;
        ph4Var.v0(xo1Var, j4, (i & 4) != 0 ? m0(ph4Var.i(), j4) : j2, j3, 1.0f, (i & 32) != 0 ? zb5.a : qh4Var);
    }

    static long m0(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static void t(ph4 ph4Var, rt6 rt6Var, long j, long j2, float f, dm2 dm2Var, int i, int i2) {
        long height;
        if ((i2 & 4) != 0) {
            height = (((long) ((hv) rt6Var).a.getHeight()) & 4294967295L) | (((long) ((hv) rt6Var).a.getWidth()) << 32);
        } else {
            height = j;
        }
        ph4Var.l0(rt6Var, 0L, height, (i2 & 16) != 0 ? height : j2, (i2 & 32) != 0 ? 1.0f : f, (i2 & 128) != 0 ? null : dm2Var, (i2 & 512) != 0 ? 1 : i);
    }

    static void x(ph4 ph4Var, long j, long j2, long j3, float f, int i, fw fwVar, float f2, int i2) {
        ph4Var.b1(j, j2, j3, f, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? null : fwVar, (i2 & 64) != 0 ? 1.0f : f2, 3);
    }

    static void z0(ph4 ph4Var, ew ewVar, xo1 xo1Var, float f, qh4 qh4Var, int i, int i2) {
        if ((i2 & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i2 & 8) != 0) {
            qh4Var = zb5.a;
        }
        qh4 qh4Var2 = qh4Var;
        if ((i2 & 32) != 0) {
            i = 3;
        }
        ph4Var.l(ewVar, xo1Var, f2, qh4Var2, i);
    }

    default void A(long j, gt5 gt5Var, j56 j56Var) {
        j56Var.f(this, getLayoutDirection(), j, new oh4(this, gt5Var, (byte) 0));
    }

    ai2 E0();

    void G(long j, long j2, long j3, float f, qh4 qh4Var, int i);

    void L(long j, float f, float f2, long j2, long j3, float f3, qh4 qh4Var);

    default long Q0() {
        return qt.w(E0().O());
    }

    void S0(xo1 xo1Var, float f, long j, qh4 qh4Var);

    void U(rt6 rt6Var, long j, dm2 dm2Var);

    void b1(long j, long j2, long j3, float f, int i, fw fwVar, float f2, int i2);

    void f1(xpc xpcVar, float f, long j);

    eh7 getLayoutDirection();

    default long i() {
        return E0().O();
    }

    void l(ew ewVar, xo1 xo1Var, float f, qh4 qh4Var, int i);

    void l0(rt6 rt6Var, long j, long j2, long j3, float f, dm2 dm2Var, int i);

    void n0(long j, float f, long j2, float f2, qh4 qh4Var, int i);

    void o0(xo1 xo1Var, long j, long j2, float f, qh4 qh4Var, int i);

    void q(ew ewVar, long j, float f, qh4 qh4Var, int i);

    void t0(long j, long j2, qh4 qh4Var);

    void v0(xo1 xo1Var, long j, long j2, long j3, float f, qh4 qh4Var);

    void x0(long j, long j2, long j3, long j4, qh4 qh4Var, float f);
}
