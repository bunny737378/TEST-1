package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bqa extends jra {
    public static final bqa c = new bqa(0, 2, 1);

    @Override // defpackage.jra
    public final void a(hj2 hj2Var, dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        nu5 nu5Var = (nu5) hj2Var.c(0);
        Object objC = hj2Var.c(1);
        if (objC instanceof x2d) {
            htaVar.j((x2d) objC);
        }
        if (cvfVar.n != 0) {
            g13.a("Can only append a slot if not current inserting");
        }
        int i = cvfVar.i;
        int i2 = cvfVar.j;
        int iC = cvfVar.c(nu5Var);
        int iH = cvfVar.h(cvfVar.b, cvfVar.r(iC + 1));
        cvfVar.i = iH;
        cvfVar.j = iH;
        cvfVar.x(1, iC);
        if (i >= iH) {
            i++;
            i2++;
        }
        cvfVar.c[iH] = objC;
        cvfVar.i = i;
        cvfVar.j = i2;
    }
}
