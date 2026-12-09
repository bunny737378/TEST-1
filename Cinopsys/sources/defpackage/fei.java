package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fei implements sv5 {
    public static final fei a;
    private static final i9e descriptor;

    static {
        fei feiVar = new fei();
        a = feiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktTrendingSearchItem", feiVar, 5);
        zlbVar.l("id", true);
        zlbVar.l("count", true);
        zlbVar.l("type", true);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{hg8.a, y47.a, ocg.a, rn3.C(j1i.a), rn3.C(fai.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        int i = 0;
        int iT = 0;
        long jE = 0;
        String strO = null;
        l1i l1iVar = null;
        hai haiVar = null;
        boolean z = true;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                jE = h13VarC.E(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                iT = h13VarC.t(i9eVar, 1);
                i |= 2;
            } else if (iK == 2) {
                strO = h13VarC.o(i9eVar, 2);
                i |= 4;
            } else if (iK == 3) {
                l1iVar = (l1i) h13VarC.y(i9eVar, 3, j1i.a, l1iVar);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                haiVar = (hai) h13VarC.y(i9eVar, 4, fai.a, haiVar);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new hei(i, jE, iT, strO, l1iVar, haiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        hei heiVar = (hei) obj;
        heiVar.getClass();
        hai haiVar = heiVar.e;
        l1i l1iVar = heiVar.d;
        String str = heiVar.c;
        int i = heiVar.b;
        long j = heiVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || j != 0) {
            i13VarC.j(i9eVar, 0, j);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(1, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str, "")) {
            i13VarC.w(i9eVar, 2, str);
        }
        if (i13VarC.f(i9eVar) || l1iVar != null) {
            i13VarC.z(i9eVar, 3, j1i.a, l1iVar);
        }
        if (i13VarC.f(i9eVar) || haiVar != null) {
            i13VarC.z(i9eVar, 4, fai.a, haiVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
