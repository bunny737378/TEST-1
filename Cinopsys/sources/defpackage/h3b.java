package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class h3b {
    public xv q;
    public boolean t;
    public dm2 u;
    public float v = 1.0f;
    public eh7 w = eh7.q;

    public boolean b(float f) {
        return false;
    }

    public boolean c(dm2 dm2Var) {
        return false;
    }

    public final void g(ei7 ei7Var, long j, float f, dm2 dm2Var) {
        oy1 oy1Var = ei7Var.q;
        if (this.v != f) {
            if (!b(f)) {
                xv xvVarC = this.q;
                if (f == 1.0f) {
                    if (xvVarC != null) {
                        xvVarC.d(f);
                    }
                    this.t = false;
                } else {
                    if (xvVarC == null) {
                        xvVarC = d26.c();
                        this.q = xvVarC;
                    }
                    xvVarC.d(f);
                    this.t = true;
                }
            }
            this.v = f;
        }
        if (!e77.i(this.u, dm2Var)) {
            if (!c(dm2Var)) {
                xv xvVarC2 = this.q;
                if (dm2Var == null) {
                    if (xvVarC2 != null) {
                        xvVarC2.g(null);
                    }
                    this.t = false;
                } else {
                    if (xvVarC2 == null) {
                        xvVarC2 = d26.c();
                        this.q = xvVarC2;
                    }
                    xvVarC2.g(dm2Var);
                    this.t = true;
                }
            }
            this.u = dm2Var;
        }
        eh7 layoutDirection = ei7Var.getLayoutDirection();
        if (this.w != layoutDirection) {
            f(layoutDirection);
            this.w = layoutDirection;
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (oy1Var.i() >> 32)) - Float.intBitsToFloat(i);
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (oy1Var.i() & 4294967295L)) - Float.intBitsToFloat(i2);
        ((p26) oy1Var.t.t).r(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f > 0.0f) {
            try {
                if (Float.intBitsToFloat(i) > 0.0f && Float.intBitsToFloat(i2) > 0.0f) {
                    if (this.t) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i);
                        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
                        b1d b1dVarG = qgl.g(0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L));
                        my1 my1VarH = oy1Var.t.H();
                        xv xvVarC3 = this.q;
                        if (xvVarC3 == null) {
                            xvVarC3 = d26.c();
                            this.q = xvVarC3;
                        }
                        try {
                            my1VarH.t(b1dVarG, xvVarC3);
                            i(ei7Var);
                            my1VarH.q();
                        } catch (Throwable th) {
                            my1VarH.q();
                            throw th;
                        }
                    } else {
                        i(ei7Var);
                    }
                }
            } catch (Throwable th2) {
                ((p26) oy1Var.t.t).r(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
                throw th2;
            }
        }
        ((p26) oy1Var.t.t).r(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
    }

    public abstract long h();

    public abstract void i(ei7 ei7Var);

    public void f(eh7 eh7Var) {
    }
}
