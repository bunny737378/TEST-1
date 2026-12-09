package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l0k implements sv5 {
    public static final l0k a;
    private static final i9e descriptor;

    static {
        l0k l0kVar = new l0k();
        a = l0kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrSourceRating", l0kVar, 1);
        zlbVar.l("audience", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(oaj.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        qaj qajVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                qajVar = (qaj) h13VarC.y(i9eVar, 0, oaj.a, qajVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new n0k(i, qajVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        n0k n0kVar = (n0k) obj;
        n0kVar.getClass();
        qaj qajVar = n0kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || qajVar != null) {
            i13VarC.z(i9eVar, 0, oaj.a, qajVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
