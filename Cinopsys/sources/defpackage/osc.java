package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class osc implements sv5 {
    public static final osc a;
    private static final i9e descriptor;

    static {
        osc oscVar = new osc();
        a = oscVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.RatedMovieItem", oscVar, 4);
        zlbVar.l("rated_at", true);
        zlbVar.l("rating", false);
        zlbVar.l("type", false);
        zlbVar.l("movie", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), y47.a, ocgVar, j1i.a};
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
        String strO = null;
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
        return new qsc(i, iT, l1iVar, str, strO);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qsc qscVar = (qsc) obj;
        qscVar.getClass();
        String str = qscVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        i13VarC.v(1, qscVar.b, i9eVar);
        i13VarC.w(i9eVar, 2, qscVar.c);
        i13VarC.o(i9eVar, 3, j1i.a, qscVar.d);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
