package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f3k implements sv5 {
    public static final f3k a;
    private static final i9e descriptor;

    static {
        f3k f3kVar = new f3k();
        a = f3kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrTokenResponse", f3kVar, 5);
        zlbVar.l("access_token", false);
        zlbVar.l("token_type", true);
        zlbVar.l("expires_in", true);
        zlbVar.l("refresh_token", true);
        zlbVar.l("new_refresh_token", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, rn3.C(ocgVar), rn3.C(hg8.a), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Long l = null;
        String strO = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                l = (Long) h13VarC.y(i9eVar, 2, hg8.a, l);
                i |= 4;
            } else if (iK == 3) {
                str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new h3k(i, l, strO, str, str2, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        h3k h3kVar = (h3k) obj;
        h3kVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = h3kVar.a;
        String str2 = h3kVar.e;
        String str3 = h3kVar.d;
        Long l = h3kVar.c;
        String str4 = h3kVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 2, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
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
