package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zeh implements sv5 {
    public static final zeh a;
    private static final i9e descriptor;

    static {
        zeh zehVar = new zeh();
        a = zehVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbCatalogProvider", zehVar, 5);
        zlbVar.l("provider_id", true);
        zlbVar.l("provider_name", true);
        zlbVar.l("logo_path", true);
        zlbVar.l("display_priority", true);
        zlbVar.l("display_priorities", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = bfh.f;
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C((id7) zj7VarArr[4].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = bfh.f;
        boolean z = true;
        int i = 0;
        Integer num = null;
        String str = null;
        String str2 = null;
        Integer num2 = null;
        Map map = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                i |= 4;
            } else if (iK == 3) {
                num2 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num2);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                map = (Map) h13VarC.y(i9eVar, 4, (id7) zj7VarArr[4].getValue(), map);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new bfh(i, num, str, str2, num2, map);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        bfh bfhVar = (bfh) obj;
        bfhVar.getClass();
        Map map = bfhVar.e;
        Integer num = bfhVar.d;
        String str = bfhVar.c;
        String str2 = bfhVar.b;
        Integer num2 = bfhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = bfh.f;
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 3, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || map != null) {
            i13VarC.z(i9eVar, 4, (id7) zj7VarArr[4].getValue(), map);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
