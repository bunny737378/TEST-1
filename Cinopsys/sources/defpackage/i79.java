package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i79 implements sv5 {
    public static final i79 a;
    private static final i9e descriptor;

    static {
        i79 i79Var = new i79();
        a = i79Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistTokenResponse", i79Var, 3);
        zlbVar.l("access_token", false);
        zlbVar.l("expires_in", true);
        zlbVar.l("refresh_token", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, rn3.C(hg8.a), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        Long l = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                l = (Long) h13VarC.y(i9eVar, 1, hg8.a, l);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new k79(i, l, strO, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        k79 k79Var = (k79) obj;
        k79Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = k79Var.a;
        String str2 = k79Var.c;
        Long l = k79Var.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 1, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
