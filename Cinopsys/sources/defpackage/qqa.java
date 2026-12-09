package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qqa extends jra {
    public static final qqa c = new qqa(0, 3, 1);

    @Override // defpackage.jra
    public final void a(hj2 hj2Var, dd0 dd0Var, cvf cvfVar, hta htaVar, kra kraVar) {
        oj8 oj8Var;
        zuf zufVar = (zuf) hj2Var.c(1);
        nu5 nu5Var = (nu5) hj2Var.c(0);
        rf5 rf5Var = (rf5) hj2Var.c(2);
        cvf cvfVarO = zufVar.o();
        if (kraVar != null) {
            try {
                oj8Var = new oj8(kraVar, cvfVar, (byte) 20);
            } catch (Throwable th) {
                cvfVarO.f(false);
                throw th;
            }
        } else {
            oj8Var = null;
        }
        if (!rf5Var.s.m0()) {
            g13.a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        rf5Var.r.l0(dd0Var, cvfVarO, htaVar, oj8Var);
        cvfVarO.f(true);
        cvfVar.d();
        nu5Var.getClass();
        cvfVar.A(zufVar, zufVar.b(nu5Var));
        cvfVar.l();
    }
}
