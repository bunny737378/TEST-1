package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class llf implements sv5 {
    public static final llf a;
    private static final i9e descriptor;

    static {
        llf llfVar = new llf();
        a = llfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklRefreshRequest", llfVar, 3);
        zlbVar.l("grant_type", true);
        zlbVar.l("client_id", false);
        zlbVar.l("refresh_token", false);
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
        return new nlf(i, strO, strO2, strO3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        nlf nlfVar = (nlf) obj;
        nlfVar.getClass();
        String str = nlfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || !e77.i(str, "refresh_token")) {
            i13VarC.w(i9eVar, 0, str);
        }
        i13VarC.w(i9eVar, 1, nlfVar.b);
        i13VarC.w(i9eVar, 2, nlfVar.c);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
