package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pmh implements sv5 {
    public static final pmh a;
    private static final i9e descriptor;

    static {
        pmh pmhVar = new pmh();
        a = pmhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbSeasonDetails", pmhVar, 5);
        zlbVar.l("id", false);
        zlbVar.l("name", true);
        zlbVar.l("overview", true);
        zlbVar.l("season_number", false);
        zlbVar.l("episodes", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = rmh.f;
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C((id7) zj7VarArr[4].getValue());
        y47 y47Var = y47.a;
        return new id7[]{y47Var, id7VarC, id7VarC2, y47Var, id7VarC3};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = rmh.f;
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        String str = null;
        String str2 = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                i |= 4;
            } else if (iK == 3) {
                iT2 = h13VarC.t(i9eVar, 3);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                list = (List) h13VarC.y(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new rmh(i, iT, str, str2, iT2, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        rmh rmhVar = (rmh) obj;
        rmhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = rmh.f;
        int i = rmhVar.a;
        List list = rmhVar.e;
        String str = rmhVar.c;
        String str2 = rmhVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        i13VarC.v(3, rmhVar.d, i9eVar);
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 4, (id7) zj7VarArr[4].getValue(), list);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
