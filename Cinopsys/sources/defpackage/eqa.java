package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class eqa extends jra {
    public static final eqa c = new eqa(0, 4, 1);

    @Override // defpackage.jra
    public final void a(hj2 hj2Var, dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        ut9 ut9Var = (ut9) hj2Var.c(2);
        ut9 ut9Var2 = (ut9) hj2Var.c(3);
        l13 l13Var = (l13) hj2Var.c(1);
        tt9 tt9VarP = (tt9) hj2Var.c(0);
        if (tt9VarP == null && (tt9VarP = l13Var.p(ut9Var)) == null) {
            throw tb2.f("Could not resolve state for movable content");
        }
        zuf zufVarA = bvf.a(tt9VarP.a);
        if (cvfVar.n > 0 || cvfVar.u(cvfVar.t + 1) != 1) {
            g13.a("Check failed");
        }
        int i = cvfVar.t;
        int i2 = cvfVar.i;
        int i3 = cvfVar.j;
        cvfVar.a(1);
        cvfVar.R();
        cvfVar.d();
        cvf cvfVarO = zufVarA.o();
        try {
            List listE = i53.E(cvfVarO, 2, cvfVar, false, true, true);
            cvfVarO.f(true);
            cvfVar.l();
            cvfVar.k();
            cvfVar.t = i;
            cvfVar.i = i2;
            cvfVar.j = i3;
            dtk.e(cvfVar, listE, ut9Var2.c);
        } catch (Throwable th) {
            cvfVarO.f(false);
            throw th;
        }
    }
}
