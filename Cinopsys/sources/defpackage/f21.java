package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f21 extends rr9 implements nh4, dla, b8e {
    public long G;
    public xo1 H;
    public float I;
    public fje J;
    public long K;
    public eh7 L;
    public uua M;
    public fje N;
    public uua O;

    @Override // defpackage.dla
    public final void I0() {
        this.K = 9205357640488583168L;
        this.L = null;
        this.M = null;
        this.N = null;
        leg.u0(this);
    }

    @Override // defpackage.nh4
    public final void M0(ei7 ei7Var) {
        uua uuaVar;
        uua uuaVar2;
        xo1 xo1Var;
        ew ewVar;
        oy1 oy1Var = ei7Var.q;
        if (this.J == qt.e) {
            if (!ili.a(this.G, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u))) {
                ph4.H0(ei7Var, this.G, 0L, 0L, 0.0f, null, 0, 126);
            }
            xo1 xo1Var2 = this.H;
            if (xo1Var2 != null) {
                ph4.U0(ei7Var, xo1Var2, 0L, 0L, this.I, null, 0, 118);
            }
        } else {
            if (ysf.a(oy1Var.i(), this.K) && ei7Var.getLayoutDirection() == this.L && e77.i(this.N, this.J)) {
                uuaVar = this.M;
                uuaVar.getClass();
            } else {
                ual.T(this, new tt(this, ei7Var, (byte) 3));
                uuaVar = this.O;
                this.O = null;
            }
            this.M = uuaVar;
            this.K = oy1Var.i();
            this.L = ei7Var.getLayoutDirection();
            this.N = this.J;
            uuaVar.getClass();
            if (ili.a(this.G, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u))) {
                uuaVar2 = uuaVar;
            } else {
                uuaVar2 = uuaVar;
                v76.G(ei7Var, uuaVar2, this.G, 0.0f, 60);
            }
            xo1 xo1Var3 = this.H;
            if (xo1Var3 != null) {
                float f = this.I;
                boolean z = uuaVar2 instanceof sua;
                zb5 zb5Var = zb5.a;
                if (z) {
                    b1d b1dVar = ((sua) uuaVar2).a;
                    ei7Var.o0(xo1Var3, (((long) Float.floatToRawIntBits(b1dVar.a)) << 32) | (((long) Float.floatToRawIntBits(b1dVar.b)) & 4294967295L), v76.a0(b1dVar), f, zb5Var, 3);
                } else {
                    if (uuaVar2 instanceof tua) {
                        tua tuaVar = (tua) uuaVar2;
                        xo1Var = xo1Var3;
                        ewVar = tuaVar.b;
                        if (ewVar == null) {
                            ghd ghdVar = tuaVar.a;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (ghdVar.h >> 32));
                            ei7Var.v0(xo1Var, (((long) Float.floatToRawIntBits(ghdVar.a)) << 32) | (((long) Float.floatToRawIntBits(ghdVar.b)) & 4294967295L), (((long) Float.floatToRawIntBits(ghdVar.b())) << 32) | (((long) Float.floatToRawIntBits(ghdVar.a())) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), f, zb5Var);
                        }
                    } else if (!(uuaVar2 instanceof rua)) {
                        qp3.c();
                        return;
                    } else {
                        ew ewVar2 = ((rua) uuaVar2).a;
                        xo1Var = xo1Var3;
                        ewVar = ewVar2;
                    }
                    ei7Var.l(ewVar, xo1Var, f, zb5Var, 3);
                }
            }
        }
        ei7Var.a();
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        j8e.t(l8eVar, this.J);
        e21 e21Var = new e21(this);
        k8e k8eVar = i8e.U;
        hd7 hd7Var = j8e.a[2];
        k8eVar.getClass();
        l8eVar.b(k8eVar, e21Var);
    }

    @Override // defpackage.b8e
    public final boolean o() {
        return false;
    }
}
