package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g5k implements sv5 {
    public static final g5k a;
    private static final i9e descriptor;

    static {
        g5k g5kVar = new g5k();
        a = g5kVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrWatchTime", g5kVar, 1);
        zlbVar.l("all", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(j5k.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        l5k l5kVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                l5kVar = (l5k) h13VarC.y(i9eVar, 0, j5k.a, l5kVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new i5k(i, l5kVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        i5k i5kVar = (i5k) obj;
        i5kVar.getClass();
        l5k l5kVar = i5kVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l5kVar != null) {
            i13VarC.z(i9eVar, 0, j5k.a, l5kVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
