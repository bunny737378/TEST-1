package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cei implements sv5 {
    public static final cei a;
    private static final i9e descriptor;

    static {
        cei ceiVar = new cei();
        a = ceiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktTokenResponse", ceiVar, 6);
        zlbVar.l("access_token", false);
        zlbVar.l("token_type", false);
        zlbVar.l("expires_in", false);
        zlbVar.l("refresh_token", false);
        zlbVar.l("scope", false);
        zlbVar.l("created_at", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        hg8 hg8Var = hg8.a;
        return new id7[]{ocgVar, ocgVar, hg8Var, ocgVar, ocgVar, hg8Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        int i = 0;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        String strO4 = null;
        long jE = 0;
        long jE2 = 0;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strO = h13VarC.o(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strO2 = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    jE = h13VarC.E(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strO3 = h13VarC.o(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strO4 = h13VarC.o(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    jE2 = h13VarC.E(i9eVar, 5);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new eei(i, jE, jE2, strO, strO2, strO3, strO4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        eei eeiVar = (eei) obj;
        eeiVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.w(i9eVar, 0, eeiVar.a);
        i13VarC.w(i9eVar, 1, eeiVar.b);
        i13VarC.j(i9eVar, 2, eeiVar.c);
        i13VarC.w(i9eVar, 3, eeiVar.d);
        i13VarC.w(i9eVar, 4, eeiVar.e);
        i13VarC.j(i9eVar, 5, eeiVar.f);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
