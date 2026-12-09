package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class era extends jra {
    public static final era c = new era(1, 0, 2);

    @Override // defpackage.jra
    public final void a(hj2 hj2Var, dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        int iB = hj2Var.b(0);
        int i = cvfVar.v;
        int iP = cvfVar.P(cvfVar.b, cvfVar.r(i));
        int iH = cvfVar.h(cvfVar.b, cvfVar.r(i + 1));
        for (int iMax = Math.max(iP, iH - iB); iMax < iH; iMax++) {
            Object obj = cvfVar.c[cvfVar.i(iMax)];
            if (obj instanceof x2d) {
                htaVar.f((x2d) obj);
            } else if (obj instanceof f0d) {
                ((f0d) obj).d();
            }
        }
        if (iB <= 0) {
            g13.a("Check failed");
        }
        int i2 = cvfVar.v;
        int iP2 = cvfVar.P(cvfVar.b, cvfVar.r(i2));
        int iH2 = cvfVar.h(cvfVar.b, cvfVar.r(i2 + 1)) - iB;
        if (iH2 < iP2) {
            g13.a("Check failed");
        }
        cvfVar.L(iH2, iB, i2);
        int i3 = cvfVar.i;
        if (i3 >= iP2) {
            cvfVar.i = i3 - iB;
        }
    }
}
