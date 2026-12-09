package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dcb implements id7 {
    public static final dcb a = new dcb();
    public static final k9e b;

    static {
        i9e[] i9eVarArr = new i9e[0];
        if (xcg.X0("Period")) {
            ds.i("Blank serial names are prohibited");
            return;
        }
        lg2 lg2Var = new lg2("Period");
        lg2Var.a("value", y47.b, (12 & 8) == 0);
        crb crbVar = ocg.b;
        lg2Var.a("unit", crbVar, (12 & 8) == 0);
        lg2Var.a("iso8601", crbVar, (12 & 8) == 0);
        b = new k9e("Period", idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        k9e k9eVar = b;
        h13 h13VarC = jv3Var.c(k9eVar);
        wbb wbbVarValueOf = wbb.UNKNOWN;
        String strO = "";
        int iT = 0;
        while (true) {
            int iK = h13VarC.k(k9eVar);
            if (iK == -1) {
                xbb xbbVar = new xbb(iT, wbbVarValueOf, strO);
                h13VarC.a(k9eVar);
                return xbbVar;
            }
            if (iK == 0) {
                iT = h13VarC.t(k9eVar, 0);
            } else if (iK == 1) {
                wbbVarValueOf = wbb.valueOf(h13VarC.o(k9eVar, 1));
            } else {
                if (iK != 2) {
                    ds.r(bjb.n("Unexpected index: ", iK));
                    return null;
                }
                strO = h13VarC.o(k9eVar, 2);
            }
        }
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        xbb xbbVar = (xbb) obj;
        xbbVar.getClass();
        k9e k9eVar = b;
        i13 i13VarC = yp4Var.c(k9eVar);
        i13VarC.v(0, xbbVar.q, k9eVar);
        i13VarC.w(k9eVar, 1, xbbVar.t.name());
        i13VarC.w(k9eVar, 2, xbbVar.u);
        i13VarC.a(k9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}
