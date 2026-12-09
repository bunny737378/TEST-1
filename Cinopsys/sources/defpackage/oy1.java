package defpackage;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class oy1 implements ph4 {
    public final ny1 q;
    public final ai2 t;
    public xv u;
    public xv v;

    public oy1() {
        z04 z04Var = rn3.a;
        ny1 ny1Var = new ny1();
        ny1Var.a = z04Var;
        ny1Var.b = eh7.q;
        ny1Var.c = ep4.a;
        ny1Var.d = 0L;
        this.q = ny1Var;
        this.t = new ai2(this);
    }

    public static xv a(oy1 oy1Var, long j, qh4 qh4Var, float f, int i) {
        xv xvVarD = oy1Var.d(qh4Var);
        if (f != 1.0f) {
            j = wl2.c(wl2.d(j) * f, j);
        }
        if (!ili.a(xvVarD.a(), j)) {
            xvVarD.f(j);
        }
        if (xvVarD.c != null) {
            xvVarD.j(null);
        }
        if (!e77.i(xvVarD.d, null)) {
            xvVarD.g(null);
        }
        if (xvVarD.b != i) {
            xvVarD.e(i);
        }
        if (xvVarD.a.isFilterBitmap()) {
            return xvVarD;
        }
        xvVarD.h(1);
        return xvVarD;
    }

    @Override // defpackage.ph4
    public final ai2 E0() {
        return this.t;
    }

    @Override // defpackage.ph4
    public final void G(long j, long j2, long j3, float f, qh4 qh4Var, int i) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        this.q.c.m(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j3)) + Float.intBitsToFloat(i3), a(this, j, qh4Var, f, i));
    }

    @Override // defpackage.ph4
    public final void L(long j, float f, float f2, long j2, long j3, float f3, qh4 qh4Var) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.q.c.e(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), f, f2, false, a(this, j, qh4Var, f3, 3));
    }

    @Override // defpackage.ph4
    public final void S0(xo1 xo1Var, float f, long j, qh4 qh4Var) {
        this.q.c.c(f, j, c(xo1Var, qh4Var, 1.0f, null, 3, 1));
    }

    @Override // defpackage.ph4
    public final void U(rt6 rt6Var, long j, dm2 dm2Var) {
        this.q.c.g(rt6Var, j, c(null, zb5.a, 1.0f, dm2Var, 3, 1));
    }

    @Override // defpackage.w04
    public final float b() {
        return this.q.a.b();
    }

    @Override // defpackage.ph4
    public final void b1(long j, long j2, long j3, float f, int i, fw fwVar, float f2, int i2) {
        my1 my1Var = this.q.c;
        xv xvVarC = this.v;
        if (xvVarC == null) {
            xvVarC = d26.c();
            xvVarC.n(1);
            this.v = xvVarC;
        }
        xv xvVar = xvVarC;
        Paint paint = xvVar.a;
        long jC = f2 == 1.0f ? j : wl2.c(wl2.d(j) * f2, j);
        if (!ili.a(xvVar.a(), jC)) {
            xvVar.f(jC);
        }
        if (xvVar.c != null) {
            xvVar.j(null);
        }
        if (!e77.i(xvVar.d, null)) {
            xvVar.g(null);
        }
        if (xvVar.b != i2) {
            xvVar.e(i2);
        }
        if (paint.getStrokeWidth() != f) {
            xvVar.m(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (xvVar.b() != i) {
            xvVar.k(i);
        }
        if (xvVar.c() != 0) {
            xvVar.l(0);
        }
        if (!e77.i(xvVar.e, fwVar)) {
            xvVar.i(fwVar);
        }
        if (!paint.isFilterBitmap()) {
            xvVar.h(1);
        }
        my1Var.k(j2, j3, xvVar);
    }

    public final xv c(xo1 xo1Var, qh4 qh4Var, float f, dm2 dm2Var, int i, int i2) {
        xv xvVarD = d(qh4Var);
        Paint paint = xvVarD.a;
        if (xo1Var != null) {
            xo1Var.a(f, i(), xvVarD);
        } else {
            if (xvVarD.c != null) {
                xvVarD.j(null);
            }
            if (!ili.a(xvVarD.a(), -72057594037927936L)) {
                xvVarD.f(-72057594037927936L);
            }
            if (paint.getAlpha() / 255.0f != f) {
                xvVarD.d(f);
            }
        }
        if (!e77.i(xvVarD.d, dm2Var)) {
            xvVarD.g(dm2Var);
        }
        if (xvVarD.b != i) {
            xvVarD.e(i);
        }
        if (paint.isFilterBitmap() == i2) {
            return xvVarD;
        }
        xvVarD.h(i2);
        return xvVarD;
    }

    public final xv d(qh4 qh4Var) {
        if (e77.i(qh4Var, zb5.a)) {
            xv xvVar = this.u;
            if (xvVar != null) {
                return xvVar;
            }
            xv xvVarC = d26.c();
            xvVarC.n(0);
            this.u = xvVarC;
            return xvVarC;
        }
        if (!(qh4Var instanceof gdg)) {
            qp3.c();
            return null;
        }
        xv xvVarC2 = this.v;
        if (xvVarC2 == null) {
            xvVarC2 = d26.c();
            xvVarC2.n(1);
            this.v = xvVarC2;
        }
        Paint paint = xvVarC2.a;
        float strokeWidth = paint.getStrokeWidth();
        gdg gdgVar = (gdg) qh4Var;
        fw fwVar = gdgVar.e;
        float f = gdgVar.a;
        if (strokeWidth != f) {
            xvVarC2.m(f);
        }
        int iB = xvVarC2.b();
        int i = gdgVar.c;
        if (iB != i) {
            xvVarC2.k(i);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = gdgVar.b;
        if (strokeMiter != f2) {
            paint.setStrokeMiter(f2);
        }
        int iC = xvVarC2.c();
        int i2 = gdgVar.d;
        if (iC != i2) {
            xvVarC2.l(i2);
        }
        if (!e77.i(xvVarC2.e, fwVar)) {
            xvVarC2.i(fwVar);
        }
        return xvVarC2;
    }

    @Override // defpackage.ph4
    public final void f1(xpc xpcVar, float f, long j) {
        this.q.c.e(Float.intBitsToFloat(0), Float.intBitsToFloat(0), Float.intBitsToFloat((int) (j >> 32)) + Float.intBitsToFloat(0), Float.intBitsToFloat((int) (4294967295L & j)) + Float.intBitsToFloat(0), f, 6.0f, true, c(xpcVar, zb5.a, 1.0f, null, 3, 1));
    }

    @Override // defpackage.ph4
    public final eh7 getLayoutDirection() {
        return this.q.b;
    }

    @Override // defpackage.ph4
    public final void l(ew ewVar, xo1 xo1Var, float f, qh4 qh4Var, int i) {
        this.q.c.f(ewVar, c(xo1Var, qh4Var, f, null, i, 1));
    }

    @Override // defpackage.ph4
    public final void l0(rt6 rt6Var, long j, long j2, long j3, float f, dm2 dm2Var, int i) {
        this.q.c.s(rt6Var, j, j2, j3, c(null, zb5.a, f, dm2Var, 3, i));
    }

    @Override // defpackage.ph4
    public final void n0(long j, float f, long j2, float f2, qh4 qh4Var, int i) {
        this.q.c.c(f, j2, a(this, j, qh4Var, f2, i));
    }

    @Override // defpackage.ph4
    public final void o0(xo1 xo1Var, long j, long j2, float f, qh4 qh4Var, int i) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        this.q.c.m(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (4294967295L & j2)) + Float.intBitsToFloat(i3), c(xo1Var, qh4Var, f, null, i, 1));
    }

    @Override // defpackage.ph4
    public final void q(ew ewVar, long j, float f, qh4 qh4Var, int i) {
        this.q.c.f(ewVar, a(this, j, qh4Var, f, i));
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.q.a.r0();
    }

    @Override // defpackage.ph4
    public final void t0(long j, long j2, qh4 qh4Var) {
        this.q.c.h(Float.intBitsToFloat(0), Float.intBitsToFloat(0), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(0), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(0), a(this, j, qh4Var, 1.0f, 3));
    }

    @Override // defpackage.ph4
    public final void v0(xo1 xo1Var, long j, long j2, long j3, float f, qh4 qh4Var) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        this.q.c.i(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), c(xo1Var, qh4Var, f, null, 3, 1));
    }

    @Override // defpackage.ph4
    public final void x0(long j, long j2, long j3, long j4, qh4 qh4Var, float f) {
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.q.c.i(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j3 >> 32)) + Float.intBitsToFloat(i), Float.intBitsToFloat((int) (j3 & 4294967295L)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), a(this, j, qh4Var, f, 3));
    }
}
