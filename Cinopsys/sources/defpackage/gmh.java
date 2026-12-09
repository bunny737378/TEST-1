package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gmh implements sv5 {
    public static final gmh a;
    private static final i9e descriptor;

    static {
        gmh gmhVar = new gmh();
        a = gmhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbReview", gmhVar, 6);
        zlbVar.l("id", false);
        zlbVar.l("author", true);
        zlbVar.l("author_details", true);
        zlbVar.l("content", true);
        zlbVar.l("created_at", true);
        zlbVar.l("updated_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{ocgVar, rn3.C(ocgVar), rn3.C(jmh.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String strO = null;
        String str = null;
        lmh lmhVar = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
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
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    break;
                case 2:
                    lmhVar = (lmh) h13VarC.y(i9eVar, 2, jmh.a, lmhVar);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                    i |= 16;
                    break;
                case 5:
                    str4 = (String) h13VarC.y(i9eVar, 5, ocg.a, str4);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new imh(i, strO, str, lmhVar, str2, str3, str4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        imh imhVar = (imh) obj;
        imhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = imhVar.a;
        String str2 = imhVar.f;
        String str3 = imhVar.e;
        String str4 = imhVar.d;
        lmh lmhVar = imhVar.c;
        String str5 = imhVar.b;
        i13VarC.w(i9eVar, 0, str);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || lmhVar != null) {
            i13VarC.z(i9eVar, 2, jmh.a, lmhVar);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
