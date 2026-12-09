package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kui implements sv5 {
    public static final kui a;
    private static final i9e descriptor;

    static {
        kui kuiVar = new kui();
        a = kuiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.UserHistoryItem", kuiVar, 7);
        zlbVar.l("id", false);
        zlbVar.l("watched_at", true);
        zlbVar.l("action", false);
        zlbVar.l("type", false);
        zlbVar.l("movie", true);
        zlbVar.l("episode", true);
        zlbVar.l("show", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(j1i.a);
        id7 id7VarC2 = rn3.C(gxh.a);
        id7 id7VarC3 = rn3.C(fai.a);
        ocg ocgVar = ocg.a;
        return new id7[]{hg8.a, hfi.a, ocgVar, ocgVar, id7VarC, id7VarC2, id7VarC3};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        int i = 0;
        long jE = 0;
        hai haiVar = null;
        String str = null;
        String strO = null;
        String strO2 = null;
        l1i l1iVar = null;
        ixh ixhVar = null;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    jE = h13VarC.E(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    str = (String) h13VarC.s(i9eVar, 1, hfi.a, str);
                    i |= 2;
                    break;
                case 2:
                    strO = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strO2 = h13VarC.o(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    l1iVar = (l1i) h13VarC.y(i9eVar, 4, j1i.a, l1iVar);
                    i |= 16;
                    break;
                case 5:
                    ixhVar = (ixh) h13VarC.y(i9eVar, 5, gxh.a, ixhVar);
                    i |= 32;
                    break;
                case 6:
                    haiVar = (hai) h13VarC.y(i9eVar, 6, fai.a, haiVar);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new mui(i, jE, str, strO, strO2, l1iVar, ixhVar, haiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        mui muiVar = (mui) obj;
        muiVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        long j = muiVar.a;
        hai haiVar = muiVar.g;
        ixh ixhVar = muiVar.f;
        l1i l1iVar = muiVar.e;
        String str = muiVar.b;
        i13VarC.j(i9eVar, 0, j);
        if (i13VarC.f(i9eVar) || !e77.i(str, "1970-01-01T00:00:00.000Z")) {
            i13VarC.o(i9eVar, 1, hfi.a, str);
        }
        i13VarC.w(i9eVar, 2, muiVar.c);
        i13VarC.w(i9eVar, 3, muiVar.d);
        if (i13VarC.f(i9eVar) || l1iVar != null) {
            i13VarC.z(i9eVar, 4, j1i.a, l1iVar);
        }
        if (i13VarC.f(i9eVar) || ixhVar != null) {
            i13VarC.z(i9eVar, 5, gxh.a, ixhVar);
        }
        if (i13VarC.f(i9eVar) || haiVar != null) {
            i13VarC.z(i9eVar, 6, fai.a, haiVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
