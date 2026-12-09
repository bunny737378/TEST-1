package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xkf implements sv5 {
    public static final xkf a;
    private static final i9e descriptor;

    static {
        xkf xkfVar = new xkf();
        a = xkfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklRatingsBlock", xkfVar, 2);
        zlbVar.l("simkl", true);
        zlbVar.l("imdb", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        rkf rkfVar = rkf.a;
        return new id7[]{rn3.C(rkfVar), rn3.C(rkfVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        vkf vkfVar = null;
        vkf vkfVar2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                vkfVar = (vkf) h13VarC.y(i9eVar, 0, rkf.a, vkfVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                vkfVar2 = (vkf) h13VarC.y(i9eVar, 1, rkf.a, vkfVar2);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new zkf(i, vkfVar, vkfVar2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        zkf zkfVar = (zkf) obj;
        zkfVar.getClass();
        vkf vkfVar = zkfVar.b;
        vkf vkfVar2 = zkfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || vkfVar2 != null) {
            i13VarC.z(i9eVar, 0, rkf.a, vkfVar2);
        }
        if (i13VarC.f(i9eVar) || vkfVar != null) {
            i13VarC.z(i9eVar, 1, rkf.a, vkfVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
