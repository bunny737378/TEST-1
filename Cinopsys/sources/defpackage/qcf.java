package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qcf implements sv5 {
    public static final qcf a;
    private static final i9e descriptor;

    static {
        qcf qcfVar = new qcf();
        a = qcfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklListMovieMetadata", qcfVar, 7);
        zlbVar.l("title", true);
        zlbVar.l("year", true);
        zlbVar.l("ids", true);
        zlbVar.l("released", true);
        zlbVar.l("ratings", true);
        zlbVar.l("poster", true);
        zlbVar.l("runtime", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, rn3.C(y47Var), rn3.C(mbf.a), rn3.C(ocgVar), rn3.C(xkf.a), rn3.C(ocgVar), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        Integer num = null;
        obf obfVar = null;
        String str2 = null;
        zkf zkfVar = null;
        String str3 = null;
        Integer num2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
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
                    zkfVar = (zkf) h13VarC.y(i9eVar, 4, xkf.a, zkfVar);
                    i |= 16;
                    break;
                case 5:
                    str3 = (String) h13VarC.y(i9eVar, 5, ocg.a, str3);
                    i |= 32;
                    break;
                case 6:
                    num2 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num2);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new scf(i, str, num, obfVar, str2, zkfVar, str3, num2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        scf scfVar = (scf) obj;
        scfVar.getClass();
        Integer num = scfVar.g;
        String str = scfVar.f;
        zkf zkfVar = scfVar.e;
        String str2 = scfVar.d;
        obf obfVar = scfVar.c;
        Integer num2 = scfVar.b;
        String str3 = scfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || obfVar != null) {
            i13VarC.z(i9eVar, 2, mbf.a, obfVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || zkfVar != null) {
            i13VarC.z(i9eVar, 4, xkf.a, zkfVar);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 6, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
