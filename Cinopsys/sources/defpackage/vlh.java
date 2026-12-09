package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vlh implements sv5 {
    public static final vlh a;
    private static final i9e descriptor;

    static {
        vlh vlhVar = new vlh();
        a = vlhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbReleaseDate", vlhVar, 5);
        zlbVar.l("certification", true);
        zlbVar.l("release_date", true);
        zlbVar.l("type", true);
        zlbVar.l("note", true);
        zlbVar.l("descriptors", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = xlh.f;
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47.a), rn3.C(ocgVar), rn3.C((id7) zj7VarArr[4].getValue())};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = xlh.f;
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        List list = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                i |= 2;
            } else if (iK == 2) {
                num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                i |= 4;
            } else if (iK == 3) {
                str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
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
        return new xlh(i, str, str2, num, str3, list);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        xlh xlhVar = (xlh) obj;
        xlhVar.getClass();
        List list = xlhVar.e;
        String str = xlhVar.d;
        Integer num = xlhVar.c;
        String str2 = xlhVar.b;
        String str3 = xlhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = xlh.f;
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 2, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str);
        }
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
