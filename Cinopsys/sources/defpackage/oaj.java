package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oaj implements sv5 {
    public static final oaj a;
    private static final i9e descriptor;

    static {
        oaj oajVar = new oaj();
        a = oajVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrAudienceRating", oajVar, 4);
        zlbVar.l("rating", true);
        zlbVar.l("normalized_rating", true);
        zlbVar.l("base", true);
        zlbVar.l("votes", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        te4 te4Var = te4.a;
        return new id7[]{rn3.C(te4Var), rn3.C(te4Var), rn3.C(te4Var), rn3.C(y47.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Double d = null;
        Double d2 = null;
        Double d3 = null;
        Integer num = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                d = (Double) h13VarC.y(i9eVar, 0, te4.a, d);
                i |= 1;
            } else if (iK == 1) {
                d2 = (Double) h13VarC.y(i9eVar, 1, te4.a, d2);
                i |= 2;
            } else if (iK == 2) {
                d3 = (Double) h13VarC.y(i9eVar, 2, te4.a, d3);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                num = (Integer) h13VarC.y(i9eVar, 3, y47.a, num);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new qaj(i, d, d2, d3, num);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qaj qajVar = (qaj) obj;
        qajVar.getClass();
        Integer num = qajVar.d;
        Double d = qajVar.c;
        Double d2 = qajVar.b;
        Double d3 = qajVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || d3 != null) {
            i13VarC.z(i9eVar, 0, te4.a, d3);
        }
        if (i13VarC.f(i9eVar) || d2 != null) {
            i13VarC.z(i9eVar, 1, te4.a, d2);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 2, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 3, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
