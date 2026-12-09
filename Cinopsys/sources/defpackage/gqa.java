package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gqa extends jra {
    public static final gqa c = new gqa(0, 2, 1);

    @Override // defpackage.jra
    public final void a(hj2 hj2Var, dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        int i;
        x47 x47Var = (x47) hj2Var.c(0);
        int iC = cvfVar.c((nu5) hj2Var.c(1));
        if (cvfVar.t >= iC) {
            g13.a("Check failed");
        }
        rn3.L(cvfVar, dd0Var, iC);
        int i2 = cvfVar.t;
        int iG = cvfVar.v;
        while (iG >= 0 && !cvfVar.y(iG)) {
            iG = cvfVar.G(cvfVar.b, iG);
        }
        int iU = iG + 1;
        int iN = 0;
        while (iU < i2) {
            if (cvfVar.v(i2, iU)) {
                if (cvfVar.y(iU)) {
                    iN = 0;
                }
                iU++;
            } else {
                iN += cvfVar.y(iU) ? 1 : cvfVar.F(iU);
                iU += cvfVar.u(iU);
            }
        }
        while (true) {
            i = cvfVar.t;
            if (i >= iC) {
                break;
            }
            if (cvfVar.v(iC, i)) {
                int i3 = cvfVar.t;
                if (i3 < cvfVar.u && (cvfVar.b[(cvfVar.r(i3) * 5) + 1] & 1073741824) != 0) {
                    dd0Var.b(cvfVar.E(cvfVar.t));
                    iN = 0;
                }
                cvfVar.R();
            } else {
                iN += cvfVar.N();
            }
        }
        if (i != iC) {
            g13.a("Check failed");
        }
        x47Var.a = iN;
    }
}
