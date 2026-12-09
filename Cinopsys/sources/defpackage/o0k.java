package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o0k implements sv5 {
    public static final o0k a;
    private static final i9e descriptor;

    static {
        o0k o0kVar = new o0k();
        a = o0kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrSourceRatings", o0kVar, 2);
        zlbVar.l("tmdb", true);
        zlbVar.l("imdb", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        l0k l0kVar = l0k.a;
        return new id7[]{rn3.C(l0kVar), rn3.C(l0kVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        n0k n0kVar = null;
        n0k n0kVar2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                n0kVar = (n0k) h13VarC.y(i9eVar, 0, l0k.a, n0kVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                n0kVar2 = (n0k) h13VarC.y(i9eVar, 1, l0k.a, n0kVar2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new q0k(i, n0kVar, n0kVar2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        q0k q0kVar = (q0k) obj;
        q0kVar.getClass();
        n0k n0kVar = q0kVar.b;
        n0k n0kVar2 = q0kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || n0kVar2 != null) {
            i13VarC.z(i9eVar, 0, l0k.a, n0kVar2);
        }
        if (i13VarC.f(i9eVar) || n0kVar != null) {
            i13VarC.z(i9eVar, 1, l0k.a, n0kVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
