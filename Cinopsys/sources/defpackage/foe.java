package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class foe extends rr9 implements td0, nh4, ur9, dla, s13 {
    public b1d G;
    public i30 H;
    public b1d I;
    public ipe J;
    public boolean K;
    public moe L;
    public final esf M;

    public foe(moe moeVar) {
        this.L = moeVar;
        fgc fgcVar = hoe.q;
        esf esfVar = new esf(fgcVar);
        esfVar.d0(fgcVar, moeVar);
        this.M = esfVar;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0109  */
    @Override // defpackage.td0
    public final xa9 G0(ud0 ud0Var, sa9 sa9Var, long j) {
        int i;
        long j2;
        char c;
        int i2;
        long jH;
        long jA;
        b1d b1dVarC;
        dh7 dh7Var;
        float f;
        if (this.L.h().c.a().e() == null || (b1dVarC = this.L.h().c.a().c()) == null) {
            i = 1;
            j2 = 4294967295L;
            c = ' ';
            i2 = 0;
        } else {
            float f2 = b1dVarC.b;
            float f3 = b1dVarC.d;
            float f4 = b1dVarC.a;
            float f5 = b1dVarC.c;
            ipe ipeVarC = this.L.c();
            if (ipeVarC == null || !ipeVarC.b()) {
                i = 1;
                j2 = 4294967295L;
                c = ' ';
                i2 = 0;
                this.L.D = false;
            } else {
                if (this.L.D || (dh7Var = ipeVarC.e) == null || !dh7Var.w() || !u1().w()) {
                    i = 1;
                    j2 = 4294967295L;
                    c = ' ';
                } else {
                    float f6 = ipeVarC.k;
                    j2 = 4294967295L;
                    c = ' ';
                    long jZ = hoe.z(dh7Var, u1(), ipeVarC.i);
                    long jA0 = hoe.a0(b1dVarC.g(), jZ, f6);
                    foe foeVar = this.L.G;
                    boolean z = !this.L.j() && ((foeVar != null ? foeVar.t1() : null) == ipeVarC);
                    if (z) {
                        f6 = 1.0f;
                    }
                    int i3 = (int) (jA0 >> 32);
                    int i4 = (int) (jA0 & 4294967295L);
                    this.G = new b1d(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), lra.c(f5, f4, f6, Float.intBitsToFloat(i3)), lra.c(f3, f2, f6, Float.intBitsToFloat(i4)));
                    if (z) {
                        this.H = null;
                    } else {
                        f30 f30Var = ipeVarC.A;
                        float f7 = 0.0f;
                        float f8 = f30Var != null ? f30Var.a : 0.0f;
                        g30 g30Var = ipeVarC.B;
                        if (g30Var != null) {
                            float f9 = g30Var.a;
                            float f10 = g30Var.b;
                            f = f9;
                            f7 = f10;
                        } else {
                            f = 0.0f;
                        }
                        int i5 = (int) (jZ >> 32);
                        int i6 = (int) (jZ & 4294967295L);
                        this.H = new i30(((f4 - Float.intBitsToFloat(i5)) * f8) + f, ((f2 - Float.intBitsToFloat(i6)) * f8) + f7, ((f5 - Float.intBitsToFloat(i5)) * f8) + f, ((f3 - Float.intBitsToFloat(i6)) * f8) + f7);
                    }
                    i = 1;
                    this.L.D = true;
                }
                i2 = 0;
            }
        }
        b1d b1dVarC2 = this.G;
        if (b1dVarC2 == null && (b1dVarC2 = this.L.f().c()) == null) {
            lqe lqeVar = this.L.h().c;
            lqeVar.c();
            b1dVarC2 = lqeVar.a().f(lqeVar.a);
        }
        if (b1dVarC2 != null) {
            long jL = d26.L(b1dVarC2.f());
            int i7 = (int) (jL >> c);
            int i8 = (int) (jL & j2);
            if (i7 == Integer.MAX_VALUE || i8 == Integer.MAX_VALUE) {
                vm4.m("Error: Infinite width/height is invalid. animated bounds: ", this.L.f().c(), ", current bounds: ", this.L.h().c.a().c());
                return null;
            }
            if (i7 < 0) {
                i7 = i2;
            }
            if (i8 < 0) {
                i8 = i2;
            }
            if (((i7 >= 0 ? i : i2) & (i8 >= 0 ? i : i2)) == 0) {
                l17.a("width(" + i7 + ") and height(" + i8 + ") must be >= 0");
            }
            jH = h63.h(i7, i7, i8, i8);
        } else {
            jH = j;
        }
        lib libVarI = sa9Var.I(jH);
        if (this.L.h().c.a().d()) {
            aqe aqeVar = (aqe) this.L.y.getValue();
            jA = this.L.h().b.q.c(rn3.R(this)).a();
            int i9 = libVarI.q;
            int i10 = libVarI.t;
            aqeVar.getClass();
        } else {
            jA = (((long) libVarI.q) << c) | (((long) libVarI.t) & j2);
        }
        return ud0Var.a0((int) (jA >> c), (int) (jA & j2), np4.q, new eoe(this, libVarI));
    }

    @Override // defpackage.dla
    public final void I0() {
        this.L.h().d();
        ual.T(this, this.L.I);
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        b1d b1dVarC = this.L.h().c.a().c();
        boolean zJ = this.L.j();
        moe moeVar = this.L;
        if (!zJ) {
            moeVar.E = null;
            v1(null);
            moe moeVar2 = this.L;
            if (!moeVar2.h().c.a().d() || (!moeVar2.j() && moeVar2.i())) {
                ei7Var.a();
                return;
            }
            return;
        }
        moeVar.E = b1dVarC != null ? ((ype) moeVar.A.getValue()).a(this.L.l(), b1dVarC, ei7Var.getLayoutDirection(), rn3.S(this).R) : null;
        if (((j56) this.L.H.getValue()) == null) {
            v1(rn3.Q(this).b());
        }
        j56 j56Var = (j56) this.L.H.getValue();
        if (j56Var == null) {
            ds.r("Error: shared element does not have a layer for rendering in the overlay.");
            return;
        }
        ei7Var.A(d26.O(ei7Var.i()), new x86(ei7Var, b1dVarC, this), j56Var);
        moe moeVar3 = this.L;
        if (!moeVar3.h().c.a().d() || (!moeVar3.j() && moeVar3.i())) {
            qt.t(ei7Var, j56Var);
        }
    }

    @Override // defpackage.td0, defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        lib libVarI = sa9Var.I(j);
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new eoe(libVarI, this));
    }

    @Override // defpackage.rr9
    public final void l1() {
        w1();
        this.L.q.setValue(Boolean.TRUE);
        I0();
    }

    @Override // defpackage.rr9
    public final void m1() {
        this.J = null;
        dh7 dh7Var = this.L.h().b.w;
        if (dh7Var != null) {
            this.I = (dh7Var.w() && this.K) ? qgl.g(rma.h(rn3.R(this).Y(0L), dh7Var.Y(0L)), d26.P(rn3.R(this).u)) : null;
        }
        v1(null);
        moe moeVar = this.L;
        if (!e77.i(moeVar.F, null)) {
            moeVar.F = null;
            c4b c4bVar = moeVar.h().b.y;
            c4bVar.i(c4bVar.h() + 1);
        }
        moe moeVar2 = this.L;
        moeVar2.G = null;
        moeVar2.q.setValue(Boolean.FALSE);
        this.K = false;
    }

    @Override // defpackage.rr9
    public final void n1() {
        this.I = null;
        v1(null);
    }

    @Override // defpackage.ur9
    public final bf3 p0() {
        return this.M;
    }

    @Override // defpackage.td0
    public final boolean r(long j) {
        return this.L.n() && this.L.h().a() && this.L.h().b.b();
    }

    public final ipe t1() {
        if (!this.F) {
            return null;
        }
        ipe ipeVar = this.J;
        if (ipeVar != null) {
            return ipeVar;
        }
        ipe ipeVar2 = (ipe) R(i53.e);
        this.J = ipeVar2;
        return ipeVar2;
    }

    public final dh7 u1() {
        dh7 dh7Var = this.L.h().b.w;
        if (dh7Var != null) {
            return dh7Var;
        }
        ds.i("Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead.");
        return null;
    }

    public final void v1(j56 j56Var) {
        j56 j56Var2 = (j56) this.L.H.getValue();
        if (e77.i(j56Var, j56Var2)) {
            return;
        }
        if (j56Var2 != null) {
            rn3.Q(this).a(j56Var2);
        }
        this.L.H.setValue(j56Var);
    }

    public final void w1() {
        fgc fgcVar = hoe.q;
        F0(fgcVar, this.L);
        moe moeVar = this.L;
        moe moeVar2 = (moe) R(fgcVar);
        if (!e77.i(moeVar.F, moeVar2)) {
            moeVar.F = moeVar2;
            c4b c4bVar = moeVar.h().b.y;
            c4bVar.i(c4bVar.h() + 1);
        }
        v1(null);
        this.K = false;
        this.L.G = this;
    }
}
