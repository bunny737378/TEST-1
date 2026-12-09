package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n7j implements sv5 {
    public static final n7j a;
    private static final i9e descriptor;

    static {
        n7j n7jVar = new n7j();
        a = n7jVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.WatchlistMovieItem", n7jVar, 6);
        zlbVar.l("rank", false);
        zlbVar.l("id", false);
        zlbVar.l("listed_at", false);
        zlbVar.l("notes", true);
        zlbVar.l("type", false);
        zlbVar.l("movie", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{y47.a, hg8.a, ocgVar, rn3.C(ocgVar), ocgVar, j1i.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        int i = 0;
        int iT = 0;
        long jE = 0;
        String strO = null;
        String str = null;
        String strO2 = null;
        l1i l1iVar = null;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    iT = h13VarC.t(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    jE = h13VarC.E(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strO = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                    i |= 8;
                    break;
                case 4:
                    strO2 = h13VarC.o(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    l1iVar = (l1i) h13VarC.s(i9eVar, 5, j1i.a, l1iVar);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new p7j(i, iT, jE, strO, str, strO2, l1iVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        p7j p7jVar = (p7j) obj;
        p7jVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = p7jVar.a;
        String str = p7jVar.d;
        i13VarC.v(0, i, i9eVar);
        i13VarC.j(i9eVar, 1, p7jVar.b);
        i13VarC.w(i9eVar, 2, p7jVar.c);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
        i13VarC.w(i9eVar, 4, p7jVar.e);
        i13VarC.o(i9eVar, 5, j1i.a, p7jVar.f);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
