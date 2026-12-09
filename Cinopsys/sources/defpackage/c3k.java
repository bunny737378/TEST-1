package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c3k implements sv5 {
    public static final c3k a;
    private static final i9e descriptor;

    static {
        c3k c3kVar = new c3k();
        a = c3kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrTokenRequest", c3kVar, 3);
        zlbVar.l("client_id", false);
        zlbVar.l("code", false);
        zlbVar.l("code_verifier", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, ocgVar};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                strO2 = h13VarC.o(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                strO3 = h13VarC.o(i9eVar, 2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new e3k(i, strO, strO2, strO3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        e3k e3kVar = (e3k) obj;
        e3kVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, e3kVar.a);
        i13VarC.w(i9eVar, 1, e3kVar.b);
        i13VarC.w(i9eVar, 2, e3kVar.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
