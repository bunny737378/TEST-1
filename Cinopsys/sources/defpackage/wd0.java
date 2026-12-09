package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class wd0 implements ud0, ab9, vg8 {
    public final th7 q;
    public td0 t;
    public boolean u;

    public wd0(th7 th7Var, td0 td0Var) {
        this.q = th7Var;
        this.t = td0Var;
    }

    @Override // defpackage.ab9
    public final xa9 B(int i, int i2, xs xsVar, m0 m0Var, p0 p0Var) {
        return this.q.B(i, i2, xsVar, m0Var, p0Var);
    }

    @Override // defpackage.w04
    public final float N(long j) {
        return this.q.N(j);
    }

    @Override // defpackage.w04
    public final int N0(float f) {
        return this.q.N0(f);
    }

    @Override // defpackage.w04
    public final long T0(long j) {
        return this.q.T0(j);
    }

    @Override // defpackage.w04
    public final float W0(long j) {
        return this.q.W0(j);
    }

    @Override // defpackage.ab9
    public final xa9 X(int i, int i2, Map map, p60 p60Var, gt5 gt5Var) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            j17.c("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new vd0(i, i2, map, p60Var, gt5Var, this);
    }

    @Override // defpackage.w04
    public final long Z(int i) {
        return this.q.Z(i);
    }

    @Override // defpackage.ab9
    public final xa9 a0(int i, int i2, Map map, gt5 gt5Var) {
        return this.q.X(i, i2, map, null, gt5Var);
    }

    @Override // defpackage.w04
    public final float b() {
        return this.q.b();
    }

    @Override // defpackage.w04
    public final long b0(float f) {
        return this.q.b0(f);
    }

    @Override // defpackage.vg8
    public final dh7 c(dh7 dh7Var) {
        rg8 rg8Var;
        if (dh7Var instanceof rg8) {
            return dh7Var;
        }
        if (dh7Var instanceof gca) {
            qg8 qg8VarO1 = ((gca) dh7Var).o1();
            return (qg8VarO1 == null || (rg8Var = qg8VarO1.P) == null) ? dh7Var : rg8Var;
        }
        j17.b("Unsupported LayoutCoordinates");
        qp3.j();
        return null;
    }

    @Override // defpackage.vg8
    public final dh7 d(kib kibVar) {
        ci7 ci7Var = this.q.M.A;
        if (ci7Var == null) {
            j17.b("Error: Requesting LookaheadScopeCoordinates is not permitted from outside of a LookaheadScope.");
            qp3.j();
            return null;
        }
        if (!ci7Var.z) {
            return (gca) ci7Var.Y.e;
        }
        ci7 ci7VarV = ci7Var.v();
        return ci7VarV != null ? (b27) ci7VarV.Y.d : (gca) ((ci7) ((g4a) ci7Var.o()).get(0)).Y.e;
    }

    public final boolean f() {
        return this.u;
    }

    public final td0 g() {
        return this.t;
    }

    @Override // defpackage.w67
    public final eh7 getLayoutDirection() {
        return this.q.M.S;
    }

    public final void h(boolean z) {
        this.u = z;
    }

    @Override // defpackage.w04
    public final float h0(int i) {
        return this.q.h0(i);
    }

    @Override // defpackage.od0
    public final long j() {
        rh7 rh7Var = this.q.y0;
        rh7Var.getClass();
        xa9 xa9VarL0 = rh7Var.L0();
        return (((long) xa9VarL0.b()) << 32) | (((long) xa9VarL0.a()) & 4294967295L);
    }

    public final void k(td0 td0Var) {
        this.t = td0Var;
    }

    @Override // defpackage.w04
    public final float k0(float f) {
        return this.q.k0(f);
    }

    @Override // defpackage.w04
    public final float r0() {
        return this.q.r0();
    }

    @Override // defpackage.w67
    public final boolean u0() {
        return false;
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
