package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bc5 extends rr9 implements qh7, h4b {
    public b84 G;
    public float H;

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        int iJ;
        int iH;
        int iG;
        int i;
        if (!g63.d(j) || this.G == b84.q) {
            iJ = g63.j(j);
            iH = g63.h(j);
        } else {
            int iRound = Math.round(g63.h(j) * this.H);
            int iJ2 = g63.j(j);
            iJ = g63.h(j);
            if (iRound < iJ2) {
                iRound = iJ2;
            }
            if (iRound <= iJ) {
                iJ = iRound;
            }
            iH = iJ;
        }
        if (!g63.c(j) || this.G == b84.t) {
            int i2 = g63.i(j);
            int iG2 = g63.g(j);
            iG = i2;
            i = iG2;
        } else {
            int iRound2 = Math.round(g63.g(j) * this.H);
            int i3 = g63.i(j);
            iG = g63.g(j);
            if (iRound2 < i3) {
                iRound2 = i3;
            }
            if (iRound2 <= iG) {
                iG = iRound2;
            }
            i = iG;
        }
        lib libVarI = sa9Var.I(h63.a(iJ, iH, iG, i));
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new p0(libVarI, (byte) 5));
    }

    @Override // defpackage.h4b
    public final Object e(w04 w04Var, Object obj) {
        cc5 cc5Var = obj instanceof cc5 ? (cc5) obj : null;
        if (cc5Var == null) {
            return obj == null ? new cc5() : obj;
        }
        return cc5Var;
    }
}
