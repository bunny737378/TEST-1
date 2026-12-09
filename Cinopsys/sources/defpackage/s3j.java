package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s3j implements sv5 {
    public static final s3j a;
    private static final i9e descriptor;

    static {
        s3j s3jVar = new s3j();
        a = s3jVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.WatchedMovieItem", s3jVar, 4);
        zlbVar.l("plays", false);
        zlbVar.l("last_watched_at", true);
        zlbVar.l("last_updated_at", true);
        zlbVar.l("movie", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{y47.a, hfi.a, rn3.C(ocg.a), j1i.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        l1i l1iVar = null;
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
                str = (String) h13VarC.s(i9eVar, 1, hfi.a, str);
                i |= 2;
            } else if (iK == 2) {
                str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                l1iVar = (l1i) h13VarC.s(i9eVar, 3, j1i.a, l1iVar);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new u3j(i, iT, l1iVar, str, str2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        u3j u3jVar = (u3j) obj;
        u3jVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = u3jVar.a;
        String str = u3jVar.c;
        String str2 = u3jVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || !e77.i(str2, "1970-01-01T00:00:00.000Z")) {
            i13VarC.o(i9eVar, 1, hfi.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        i13VarC.o(i9eVar, 3, j1i.a, u3jVar.d);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
