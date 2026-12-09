package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class spf implements sv5 {
    public static final spf a;
    private static final i9e descriptor;

    static {
        spf spfVar = new spf();
        a = spfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklTokenRequest", spfVar, 5);
        zlbVar.l("grant_type", true);
        zlbVar.l("code", false);
        zlbVar.l("client_id", false);
        zlbVar.l("code_verifier", false);
        zlbVar.l("redirect_uri", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, ocgVar, ocgVar, ocgVar};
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
        String strO4 = null;
        String strO5 = null;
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
            } else if (iK == 2) {
                strO3 = h13VarC.o(i9eVar, 2);
                i |= 4;
            } else if (iK == 3) {
                strO4 = h13VarC.o(i9eVar, 3);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                strO5 = h13VarC.o(i9eVar, 4);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new upf(i, strO, strO2, strO3, strO4, strO5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        upf upfVar = (upf) obj;
        upfVar.getClass();
        String str = upfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || !e77.i(str, "authorization_code")) {
            i13VarC.w(i9eVar, 0, str);
        }
        i13VarC.w(i9eVar, 1, upfVar.b);
        i13VarC.w(i9eVar, 2, upfVar.c);
        i13VarC.w(i9eVar, 3, upfVar.d);
        i13VarC.w(i9eVar, 4, upfVar.e);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
