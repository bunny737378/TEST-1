package defpackage;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class ei7 implements ph4 {
    public final oy1 q = new oy1();
    public nh4 t;

    @Override // defpackage.ph4
    public final void A(long j, gt5 gt5Var, j56 j56Var) {
        j56Var.f(this, getLayoutDirection(), j, new yh1((byte) 7, gt5Var, (Object) this, (Object) this.t));
    }

    @Override // defpackage.ph4
    public final ai2 E0() {
        return this.q.t;
    }

    @Override // defpackage.ph4
    public final void G(long j, long j2, long j3, float f, qh4 qh4Var, int i) {
        this.q.G(j, j2, j3, f, qh4Var, i);
    }

    @Override // defpackage.ph4
    public final void L(long j, float f, float f2, long j2, long j3, float f3, qh4 qh4Var) {
        this.q.L(j, f, f2, j2, j3, f3, qh4Var);
    }

    @Override // defpackage.w04
    public final float N(long j) {
        return this.q.N(j);
    }

    @Override // defpackage.w04
    public final int N0(float f) {
        return this.q.N0(f);
    }

    @Override // defpackage.ph4
    public final long Q0() {
        return this.q.Q0();
    }

    @Override // defpackage.ph4
    public final void S0(xo1 xo1Var, float f, long j, qh4 qh4Var) {
        this.q.S0(xo1Var, f, j, qh4Var);
    }

    @Override // defpackage.w04
    public final long T0(long j) {
        return this.q.T0(j);
    }

    @Override // defpackage.ph4
    public final void U(rt6 rt6Var, long j, dm2 dm2Var) {
        this.q.U(rt6Var, j, dm2Var);
    }

    @Override // defpackage.w04
    public final float W0(long j) {
        return this.q.W0(j);
    }

    @Override // defpackage.w04
    public final long Z(int i) {
        return this.q.Z(i);
    }

    public final void a() {
        oy1 oy1Var = this.q;
        ai2 ai2Var = oy1Var.t;
        my1 my1VarH = oy1Var.t.H();
        pz3 pz3Var = this.t;
        if (pz3Var == null) {
            throw lra.g("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        rr9 rr9Var = (rr9) pz3Var;
        rr9 rr9VarK = rr9Var.q.x;
        if (rr9VarK != null && (rr9VarK.v & 4) != 0) {
            while (true) {
                if (rr9VarK != null) {
                    int i = rr9VarK.u;
                    if ((i & 2) == 0) {
                        if ((i & 4) != 0) {
                            break;
                        } else {
                            rr9VarK = rr9VarK.x;
                        }
                    }
                }
                rr9VarK = null;
                break;
            }
        } else {
            rr9VarK = null;
            break;
        }
        if (rr9VarK == null) {
            gca gcaVarP = rn3.P(pz3Var, 4);
            if (gcaVarP.q1() == rr9Var.q) {
                gcaVarP = gcaVarP.P;
                gcaVarP.getClass();
            }
            gcaVarP.G1(my1VarH, (j56) ai2Var.u);
            return;
        }
        h4a h4aVar = null;
        while (rr9VarK != null) {
            if (rr9VarK instanceof nh4) {
                nh4 nh4Var = (nh4) rr9VarK;
                j56 j56Var = (j56) ai2Var.u;
                gca gcaVarP2 = rn3.P(nh4Var, 4);
                long jP = d26.P(gcaVarP2.u);
                ci7 ci7Var = gcaVarP2.M;
                ci7Var.getClass();
                ((gt) fi7.a(ci7Var)).getSharedDrawScope().c(my1VarH, jP, gcaVarP2, nh4Var, j56Var);
            } else if ((rr9VarK.u & 4) != 0 && (rr9VarK instanceof sz3)) {
                int i2 = 0;
                for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                    if ((rr9Var2.u & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            rr9VarK = rr9Var2;
                        } else {
                            if (h4aVar == null) {
                                h4aVar = new h4a(0, new rr9[16]);
                            }
                            if (rr9VarK != null) {
                                h4aVar.b(rr9VarK);
                                rr9VarK = null;
                            }
                            h4aVar.b(rr9Var2);
                        }
                    }
                }
                if (i2 != 1) {
                }
            }
            rr9VarK = rn3.K(h4aVar);
        }
    }

    @Override // defpackage.w04
    public final float b() {
        return this.q.b();
    }

    @Override // defpackage.w04
    public final long b0(float f) {
        return this.q.b0(f);
    }

    @Override // defpackage.ph4
    public final void b1(long j, long j2, long j3, float f, int i, fw fwVar, float f2, int i2) {
        this.q.b1(j, j2, j3, f, i, fwVar, f2, i2);
    }

    public final void c(my1 my1Var, long j, gca gcaVar, nh4 nh4Var, j56 j56Var) {
        nh4 nh4Var2 = this.t;
        this.t = nh4Var;
        eh7 eh7Var = gcaVar.M.S;
        ai2 ai2Var = this.q.t;
        w04 w04VarB = ai2Var.b();
        eh7 eh7VarJ = ai2Var.J();
        my1 my1VarH = ai2Var.H();
        long jO = ai2Var.O();
        j56 j56Var2 = (j56) ai2Var.u;
        ai2Var.h0(gcaVar);
        ai2Var.i0(eh7Var);
        ai2Var.g0(my1Var);
        ai2Var.j0(j);
        ai2Var.u = j56Var;
        my1Var.j();
        try {
            nh4Var.M0(this);
            my1Var.q();
            ai2Var.h0(w04VarB);
            ai2Var.i0(eh7VarJ);
            ai2Var.g0(my1VarH);
            ai2Var.j0(jO);
            ai2Var.u = j56Var2;
            this.t = nh4Var2;
        } catch (Throwable th) {
            my1Var.q();
            ai2Var.h0(w04VarB);
            ai2Var.i0(eh7VarJ);
            ai2Var.g0(my1VarH);
            ai2Var.j0(jO);
            ai2Var.u = j56Var2;
            throw th;
        }
    }

    public final void d(xo1 xo1Var, long j, long j2, float f, float f2) {
        oy1 oy1Var = this.q;
        my1 my1Var = oy1Var.q.c;
        xv xvVarC = oy1Var.v;
        if (xvVarC == null) {
            xvVarC = d26.c();
            xvVarC.n(1);
            oy1Var.v = xvVarC;
        }
        Paint paint = xvVarC.a;
        if (xo1Var != null) {
            xo1Var.a(f2, oy1Var.i(), xvVarC);
        } else if (paint.getAlpha() / 255.0f != f2) {
            xvVarC.d(f2);
        }
        if (!e77.i(xvVarC.d, null)) {
            xvVarC.g(null);
        }
        if (xvVarC.b != 3) {
            xvVarC.e(3);
        }
        if (paint.getStrokeWidth() != f) {
            xvVarC.m(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (xvVarC.b() != 0) {
            xvVarC.k(0);
        }
        if (xvVarC.c() != 0) {
            xvVarC.l(0);
        }
        if (!e77.i(xvVarC.e, null)) {
            xvVarC.i(null);
        }
        if (!paint.isFilterBitmap()) {
            xvVarC.h(1);
        }
        my1Var.k(j, j2, xvVarC);
    }

    @Override // defpackage.ph4
    public final void f1(xpc xpcVar, float f, long j) {
        this.q.f1(xpcVar, f, j);
    }

    @Override // defpackage.ph4
    public final eh7 getLayoutDirection() {
        return this.q.q.b;
    }

    @Override // defpackage.w04
    public final float h0(int i) {
        return this.q.h0(i);
    }

    @Override // defpackage.ph4
    public final long i() {
        return this.q.i();
    }

    @Override // defpackage.w04
    public final float k0(float f) {
        return this.q.k0(f);
    }

    @Override // defpackage.ph4
    public final void l(ew ewVar, xo1 xo1Var, float f, qh4 qh4Var, int i) {
        this.q.l(ewVar, xo1Var, f, qh4Var, i);
    }

    @Override // defpackage.ph4
    public final void l0(rt6 rt6Var, long j, long j2, long j3, float f, dm2 dm2Var, int i) {
        this.q.l0(rt6Var, j, j2, j3, f, dm2Var, i);
    }

    @Override // defpackage.ph4
    public final void n0(long j, float f, long j2, float f2, qh4 qh4Var, int i) {
        this.q.n0(j, f, j2, f2, qh4Var, i);
    }

    @Override // defpackage.ph4
    public final void o0(xo1 xo1Var, long j, long j2, float f, qh4 qh4Var, int i) {
        this.q.o0(xo1Var, j, j2, f, qh4Var, i);
    }

    @Override // defpackage.ph4
    public final void q(ew ewVar, long j, float f, qh4 qh4Var, int i) {
        this.q.q(ewVar, j, f, qh4Var, i);
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.q.r0();
    }

    @Override // defpackage.ph4
    public final void t0(long j, long j2, qh4 qh4Var) {
        this.q.t0(j, j2, qh4Var);
    }

    @Override // defpackage.ph4
    public final void v0(xo1 xo1Var, long j, long j2, long j3, float f, qh4 qh4Var) {
        this.q.v0(xo1Var, j, j2, j3, f, qh4Var);
    }

    @Override // defpackage.ph4
    public final void x0(long j, long j2, long j3, long j4, qh4 qh4Var, float f) {
        this.q.x0(j, j2, j3, j4, qh4Var, f);
    }

    @Override // defpackage.w04
    public final long y(float f) {
        return this.q.y(f);
    }

    @Override // defpackage.w04
    public final float y0(float f) {
        return this.q.b() * f;
    }

    @Override // defpackage.w04
    public final long z(long j) {
        return this.q.z(j);
    }
}
