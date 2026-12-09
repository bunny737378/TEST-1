package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class olh implements sv5 {
    public static final olh a;
    private static final i9e descriptor;

    static {
        olh olhVar = new olh();
        a = olhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbProviderCatalogResponse", olhVar, 1);
        zlbVar.l("results", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C((id7) qlh.b[0].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = qlh.b;
        boolean z = true;
        int i = 0;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.y(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new qlh(i, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qlh qlhVar = (qlh) obj;
        qlhVar.getClass();
        List list = qlhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = qlh.b;
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 0, (id7) zj7VarArr[0].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
