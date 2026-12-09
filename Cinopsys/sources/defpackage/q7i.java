package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q7i implements sv5 {
    public static final q7i a;
    private static final i9e descriptor;

    static {
        q7i q7iVar = new q7i();
        a = q7iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktRefreshTokenRequest", q7iVar, 4);
        zlbVar.l("refresh_token", false);
        zlbVar.l("client_id", false);
        zlbVar.l("redirect_uri", false);
        zlbVar.l("grant_type", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, ocgVar, ocgVar, ocgVar};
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
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                strO4 = h13VarC.o(i9eVar, 3);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new s7i(strO, i, strO2, strO3, strO4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        s7i s7iVar = (s7i) obj;
        s7iVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = s7iVar.a;
        String str2 = s7iVar.d;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.w(i9eVar, 1, s7iVar.b);
        i13VarC.w(i9eVar, 2, s7iVar.c);
        if (i13VarC.f(i9eVar) || !e77.i(str2, "refresh_token")) {
            i13VarC.w(i9eVar, 3, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
