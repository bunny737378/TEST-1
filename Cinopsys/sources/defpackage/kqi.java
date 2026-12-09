package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kqi extends rr9 implements qh7 {
    public float G;
    public float H;

    @Override // defpackage.qh7
    public final int D0(og8 og8Var, sa9 sa9Var, int i) {
        int iE0 = sa9Var.e0(i);
        int iN0 = !Float.isNaN(this.H) ? og8Var.N0(this.H) : 0;
        return iE0 < iN0 ? iN0 : iE0;
    }

    @Override // defpackage.qh7
    public final int O0(og8 og8Var, sa9 sa9Var, int i) {
        int iU = sa9Var.u(i);
        int iN0 = !Float.isNaN(this.G) ? og8Var.N0(this.G) : 0;
        return iU < iN0 ? iN0 : iU;
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        int iJ;
        int i;
        if (Float.isNaN(this.G) || g63.j(j) != 0) {
            iJ = g63.j(j);
        } else {
            int iN0 = ab9Var.N0(this.G);
            iJ = g63.h(j);
            if (iN0 < 0) {
                iN0 = 0;
            }
            if (iN0 <= iJ) {
                iJ = iN0;
            }
        }
        int iH = g63.h(j);
        if (Float.isNaN(this.H) || g63.i(j) != 0) {
            i = g63.i(j);
        } else {
            int iN1 = ab9Var.N0(this.H);
            i = g63.g(j);
            int i2 = iN1 >= 0 ? iN1 : 0;
            if (i2 <= i) {
                i = i2;
            }
        }
        lib libVarI = sa9Var.I(h63.a(iJ, iH, i, g63.g(j)));
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new r20(libVarI, (byte) 16));
    }

    @Override // defpackage.qh7
    public final int k(og8 og8Var, sa9 sa9Var, int i) {
        int iD = sa9Var.D(i);
        int iN0 = !Float.isNaN(this.G) ? og8Var.N0(this.G) : 0;
        return iD < iN0 ? iN0 : iD;
    }

    @Override // defpackage.qh7
    public final int s0(og8 og8Var, sa9 sa9Var, int i) {
        int iD = sa9Var.d(i);
        int iN0 = !Float.isNaN(this.H) ? og8Var.N0(this.H) : 0;
        return iD < iN0 ? iN0 : iD;
    }
}
