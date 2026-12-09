package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xtf extends rr9 implements qh7 {
    public float G;
    public float H;
    public float I;
    public float J;
    public boolean K;

    @Override // defpackage.qh7
    public final int D0(og8 og8Var, sa9 sa9Var, int i) {
        long jT1 = t1(og8Var);
        if (g63.e(jT1)) {
            return g63.g(jT1);
        }
        if (!this.K) {
            i = h63.g(i, jT1);
        }
        return h63.f(sa9Var.e0(i), jT1);
    }

    @Override // defpackage.qh7
    public final int O0(og8 og8Var, sa9 sa9Var, int i) {
        long jT1 = t1(og8Var);
        if (g63.f(jT1)) {
            return g63.h(jT1);
        }
        if (!this.K) {
            i = h63.f(i, jT1);
        }
        return h63.g(sa9Var.u(i), jT1);
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        int iJ;
        int iH;
        int i;
        int iG;
        long jA;
        long jT1 = t1(ab9Var);
        if (this.K) {
            jA = h63.e(j, jT1);
        } else {
            if (Float.isNaN(this.G)) {
                iJ = g63.j(j);
                int iH2 = g63.h(jT1);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = g63.j(jT1);
            }
            if (Float.isNaN(this.I)) {
                iH = g63.h(j);
                int iJ2 = g63.j(jT1);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = g63.h(jT1);
            }
            if (Float.isNaN(this.H)) {
                i = g63.i(j);
                int iG2 = g63.g(jT1);
                if (i > iG2) {
                    i = iG2;
                }
            } else {
                i = g63.i(jT1);
            }
            if (Float.isNaN(this.J)) {
                iG = g63.g(j);
                int i2 = g63.i(jT1);
                if (iG < i2) {
                    iG = i2;
                }
            } else {
                iG = g63.g(jT1);
            }
            jA = h63.a(iJ, iH, i, iG);
        }
        lib libVarI = sa9Var.I(jA);
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new p0(libVarI, (byte) 9));
    }

    @Override // defpackage.qh7
    public final int k(og8 og8Var, sa9 sa9Var, int i) {
        long jT1 = t1(og8Var);
        if (g63.f(jT1)) {
            return g63.h(jT1);
        }
        if (!this.K) {
            i = h63.f(i, jT1);
        }
        return h63.g(sa9Var.D(i), jT1);
    }

    @Override // defpackage.qh7
    public final int s0(og8 og8Var, sa9 sa9Var, int i) {
        long jT1 = t1(og8Var);
        if (g63.e(jT1)) {
            return g63.g(jT1);
        }
        if (!this.K) {
            i = h63.g(i, jT1);
        }
        return h63.f(sa9Var.d(i), jT1);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    public final long t1(ab9 ab9Var) {
        int iN0;
        int iN1;
        int iN2;
        int i = 0;
        if (Float.isNaN(this.I)) {
            iN0 = Integer.MAX_VALUE;
        } else {
            iN0 = ab9Var.N0(this.I);
            if (iN0 < 0) {
                iN0 = 0;
            }
        }
        if (Float.isNaN(this.J)) {
            iN1 = Integer.MAX_VALUE;
        } else {
            iN1 = ab9Var.N0(this.J);
            if (iN1 < 0) {
                iN1 = 0;
            }
        }
        if (Float.isNaN(this.G)) {
            iN2 = 0;
        } else {
            iN2 = ab9Var.N0(this.G);
            if (iN2 < 0) {
                iN2 = 0;
            }
            if (iN2 > iN0) {
                iN2 = iN0;
            }
            if (iN2 == Integer.MAX_VALUE) {
                iN2 = 0;
            }
        }
        if (!Float.isNaN(this.H)) {
            int iN3 = ab9Var.N0(this.H);
            if (iN3 < 0) {
                iN3 = 0;
            }
            if (iN3 > iN1) {
                iN3 = iN1;
            }
            if (iN3 != Integer.MAX_VALUE) {
                i = iN3;
            }
        }
        return h63.a(iN2, iN0, i, iN1);
    }
}
