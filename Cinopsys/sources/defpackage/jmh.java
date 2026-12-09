package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jmh implements sv5 {
    public static final jmh a;
    private static final i9e descriptor;

    static {
        jmh jmhVar = new jmh();
        a = jmhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbReviewAuthor", jmhVar, 4);
        zlbVar.l("name", true);
        zlbVar.l("username", true);
        zlbVar.l("avatar_path", true);
        zlbVar.l("rating", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(te4.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        Double d = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                i |= 2;
            } else if (iK == 2) {
                str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                d = (Double) h13VarC.y(i9eVar, 3, te4.a, d);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new lmh(i, str, str2, str3, d);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lmh lmhVar = (lmh) obj;
        lmhVar.getClass();
        Double d = lmhVar.d;
        String str = lmhVar.c;
        String str2 = lmhVar.b;
        String str3 = lmhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 3, te4.a, d);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
