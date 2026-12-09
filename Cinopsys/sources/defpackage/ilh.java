package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ilh implements sv5 {
    public static final ilh a;
    private static final i9e descriptor;

    static {
        ilh ilhVar = new ilh();
        a = ilhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbProductionCompany", ilhVar, 4);
        zlbVar.l("id", false);
        zlbVar.l("name", false);
        zlbVar.l("logo_path", true);
        zlbVar.l("origin_country", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{y47.a, ocgVar, rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String strO = null;
        String str = null;
        String str2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                strO = h13VarC.o(i9eVar, 1);
                i |= 2;
            } else if (iK == 2) {
                str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new klh(i, iT, strO, str, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        klh klhVar = (klh) obj;
        klhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = klhVar.a;
        String str = klhVar.d;
        String str2 = klhVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.w(i9eVar, 1, klhVar.b);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
