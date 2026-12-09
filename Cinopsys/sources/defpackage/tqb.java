package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class tqb implements id7 {
    public static final tqb a = new tqb();
    public static final k9e b;

    static {
        i9e[] i9eVarArr = new i9e[0];
        if (xcg.X0("Price")) {
            ds.i("Blank serial names are prohibited");
            return;
        }
        lg2 lg2Var = new lg2("Price");
        crb crbVar = ocg.b;
        lg2Var.a("formatted", crbVar, (12 & 8) == 0);
        lg2Var.a("amount_micros", hg8.b, (12 & 8) == 0);
        lg2Var.a("currency_code", crbVar, (12 & 8) == 0);
        b = new k9e("Price", idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        k9e k9eVar = b;
        h13 h13VarC = jv3Var.c(k9eVar);
        String strO = "";
        long jE = 0;
        String strO2 = "";
        while (true) {
            int iK = h13VarC.k(k9eVar);
            if (iK == -1) {
                sqb sqbVar = new sqb(jE, strO, strO2);
                h13VarC.a(k9eVar);
                return sqbVar;
            }
            if (iK == 0) {
                strO = h13VarC.o(k9eVar, 0);
            } else if (iK == 1) {
                jE = h13VarC.E(k9eVar, 1);
            } else {
                if (iK != 2) {
                    ds.r(bjb.n("Unexpected index: ", iK));
                    return null;
                }
                strO2 = h13VarC.o(k9eVar, 2);
            }
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        sqb sqbVar = (sqb) obj;
        sqbVar.getClass();
        k9e k9eVar = b;
        i13 i13VarC = yp4Var.c(k9eVar);
        i13VarC.w(k9eVar, 0, sqbVar.q);
        i13VarC.j(k9eVar, 1, sqbVar.t);
        i13VarC.w(k9eVar, 2, sqbVar.u);
        i13VarC.a(k9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
