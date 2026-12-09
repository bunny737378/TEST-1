package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zdi implements sv5 {
    public static final zdi a;
    private static final i9e descriptor;

    static {
        zdi zdiVar = new zdi();
        a = zdiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktTokenRequest", zdiVar, 5);
        zlbVar.l("code", false);
        zlbVar.l("client_id", false);
        zlbVar.l("redirect_uri", false);
        zlbVar.l("grant_type", true);
        zlbVar.l("code_verifier", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, ocgVar, ocgVar, rn3.C(ocgVar)};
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
        String str = null;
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
                str = (String) h13VarC.y(i9eVar, 4, ocg.a, str);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new bei(i, strO, strO2, strO3, strO4, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        bei beiVar = (bei) obj;
        beiVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = beiVar.a;
        String str2 = beiVar.e;
        String str3 = beiVar.d;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, beiVar.b);
        i13VarC.w(i9eVar, 2, beiVar.c);
        if (i13VarC.f(i9eVar) || !e77.i(str3, "authorization_code")) {
            i13VarC.w(i9eVar, 3, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
