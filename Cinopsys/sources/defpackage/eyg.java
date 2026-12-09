package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class eyg implements id7 {
    public static final eyg a = new eyg();
    public static final k9e b;

    static {
        i9e[] i9eVarArr = new i9e[0];
        if (xcg.X0("TargetingContext")) {
            ds.i("Blank serial names are prohibited");
            return;
        }
        lg2 lg2Var = new lg2("TargetingContext");
        lg2Var.a("revision", y47.b, (12 & 8) == 0);
        lg2Var.a("ruleId", ocg.b, (12 & 8) == 0);
        b = new k9e("TargetingContext", idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        k9e k9eVar = b;
        h13 h13VarC = jv3Var.c(k9eVar);
        String strO = "";
        int iT = 0;
        while (true) {
            int iK = h13VarC.k(k9eVar);
            if (iK == -1) {
                gqb gqbVar = new gqb(iT, strO);
                h13VarC.a(k9eVar);
                return gqbVar;
            }
            if (iK == 0) {
                iT = h13VarC.t(k9eVar, 0);
            } else {
                if (iK != 1) {
                    ds.r(bjb.n("Unexpected index: ", iK));
                    return null;
                }
                strO = h13VarC.o(k9eVar, 1);
            }
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        gqb gqbVar = (gqb) obj;
        gqbVar.getClass();
        k9e k9eVar = b;
        i13 i13VarC = yp4Var.c(k9eVar);
        i13VarC.v(0, gqbVar.q, k9eVar);
        i13VarC.w(k9eVar, 1, gqbVar.t);
        i13VarC.a(k9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
