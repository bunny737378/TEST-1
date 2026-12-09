package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ddf implements sv5 {
    public static final ddf a;
    private static final i9e descriptor;

    static {
        ddf ddfVar = new ddf();
        a = ddfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklListShowMetadata", ddfVar, 8);
        zlbVar.l("title", true);
        zlbVar.l("year", true);
        zlbVar.l("ids", true);
        zlbVar.l("status", true);
        zlbVar.l("first_aired", true);
        zlbVar.l("total_episodes", true);
        zlbVar.l("ratings", true);
        zlbVar.l("poster", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, rn3.C(y47Var), rn3.C(mbf.a), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(xkf.a), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        String str = null;
        Integer num = null;
        obf obfVar = null;
        String str2 = null;
        String str3 = null;
        Integer num2 = null;
        zkf zkfVar = null;
        String str4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                    i |= 2;
                    break;
                case 2:
                    obfVar = (obf) h13VarC.y(i9eVar, 2, mbf.a, obfVar);
                    i |= 4;
                    break;
                case 3:
                    str2 = (String) h13VarC.y(i9eVar, 3, ocg.a, str2);
                    i |= 8;
                    break;
                case 4:
                    str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                    i |= 16;
                    break;
                case 5:
                    num2 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num2);
                    i |= 32;
                    break;
                case 6:
                    zkfVar = (zkf) h13VarC.y(i9eVar, 6, xkf.a, zkfVar);
                    i |= 64;
                    break;
                case 7:
                    str4 = (String) h13VarC.y(i9eVar, 7, ocg.a, str4);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new fdf(i, str, num, obfVar, str2, str3, num2, zkfVar, str4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fdf fdfVar = (fdf) obj;
        fdfVar.getClass();
        String str = fdfVar.h;
        zkf zkfVar = fdfVar.g;
        Integer num = fdfVar.f;
        String str2 = fdfVar.e;
        String str3 = fdfVar.d;
        obf obfVar = fdfVar.c;
        Integer num2 = fdfVar.b;
        String str4 = fdfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || obfVar != null) {
            i13VarC.z(i9eVar, 2, mbf.a, obfVar);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 5, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || zkfVar != null) {
            i13VarC.z(i9eVar, 6, xkf.a, zkfVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
