package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ma9 implements sv5 {
    public static final ma9 a;
    private static final i9e descriptor;

    static {
        ma9 ma9Var = new ma9();
        a = ma9Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistWriteSeason", ma9Var, 5);
        zlbVar.l("number", false);
        zlbVar.l("episodes", true);
        zlbVar.l("watched_at", true);
        zlbVar.l("rating", true);
        zlbVar.l("rated_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C((id7) oa9.f[1].getValue());
        ocg ocgVar = ocg.a;
        return new id7[]{y47.a, id7VarC, rn3.C(ocgVar), rn3.C(j39.a), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = oa9.f;
        boolean z = true;
        int i = 0;
        int iT = 0;
        Double d = null;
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
                list = (List) h13VarC.y(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
                i |= 2;
            } else if (iK == 2) {
                str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                i |= 4;
            } else if (iK == 3) {
                d = (Double) h13VarC.y(i9eVar, 3, j39.a, d);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                str2 = (String) h13VarC.y(i9eVar, 4, ocg.a, str2);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new oa9(i, iT, d, str, str2, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        oa9 oa9Var = (oa9) obj;
        oa9Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = oa9.f;
        int i = oa9Var.a;
        String str = oa9Var.e;
        Double d = oa9Var.d;
        String str2 = oa9Var.c;
        List list = oa9Var.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 1, (id7) zj7VarArr[1].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 3, j39.a, d);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
