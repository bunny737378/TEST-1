package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rsc implements sv5 {
    public static final rsc a;
    private static final i9e descriptor;

    static {
        rsc rscVar = new rsc();
        a = rscVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.RatedSeasonItem", rscVar, 5);
        zlbVar.l("rated_at", true);
        zlbVar.l("rating", false);
        zlbVar.l("type", false);
        zlbVar.l("season", false);
        zlbVar.l("show", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), y47.a, ocgVar, z8i.a, fai.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String str = null;
        String strO = null;
        b9i b9iVar = null;
        hai haiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                iT = h13VarC.t(i9eVar, 1);
                i |= 2;
            } else if (iK == 2) {
                strO = h13VarC.o(i9eVar, 2);
                i |= 4;
            } else if (iK == 3) {
                b9iVar = (b9i) h13VarC.s(i9eVar, 3, z8i.a, b9iVar);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                haiVar = (hai) h13VarC.s(i9eVar, 4, fai.a, haiVar);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new tsc(i, str, iT, strO, b9iVar, haiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        tsc tscVar = (tsc) obj;
        tscVar.getClass();
        String str = tscVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        i13VarC.v(1, tscVar.b, i9eVar);
        i13VarC.w(i9eVar, 2, tscVar.c);
        i13VarC.o(i9eVar, 3, z8i.a, tscVar.d);
        i13VarC.o(i9eVar, 4, fai.a, tscVar.e);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
