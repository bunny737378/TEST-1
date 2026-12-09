package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yyj implements sv5 {
    public static final yyj a;
    private static final i9e descriptor;

    static {
        yyj yyjVar = new yyj();
        a = yyjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrScrobbleBody", yyjVar, 4);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("episode", true);
        zlbVar.l("app_version", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        gzj gzjVar = gzj.a;
        return new id7[]{rn3.C(gzjVar), rn3.C(gzjVar), rn3.C(bzj.a), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        izj izjVar = null;
        izj izjVar2 = null;
        dzj dzjVar = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                izjVar = (izj) h13VarC.y(i9eVar, 0, gzj.a, izjVar);
                i |= 1;
            } else if (iK == 1) {
                izjVar2 = (izj) h13VarC.y(i9eVar, 1, gzj.a, izjVar2);
                i |= 2;
            } else if (iK == 2) {
                dzjVar = (dzj) h13VarC.y(i9eVar, 2, bzj.a, dzjVar);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new azj(i, izjVar, izjVar2, dzjVar, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        azj azjVar = (azj) obj;
        azjVar.getClass();
        String str = azjVar.d;
        dzj dzjVar = azjVar.c;
        izj izjVar = azjVar.b;
        izj izjVar2 = azjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || izjVar2 != null) {
            i13VarC.z(i9eVar, 0, gzj.a, izjVar2);
        }
        if (i13VarC.f(i9eVar) || izjVar != null) {
            i13VarC.z(i9eVar, 1, gzj.a, izjVar);
        }
        if (i13VarC.f(i9eVar) || dzjVar != null) {
            i13VarC.z(i9eVar, 2, bzj.a, dzjVar);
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
