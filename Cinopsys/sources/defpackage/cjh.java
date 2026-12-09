package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cjh implements sv5 {
    public static final cjh a;
    private static final i9e descriptor;

    static {
        cjh cjhVar = new cjh();
        a = cjhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbImage", cjhVar, 7);
        zlbVar.l("aspect_ratio", true);
        zlbVar.l("height", true);
        zlbVar.l("width", true);
        zlbVar.l("iso_639_1", true);
        zlbVar.l("file_path", true);
        zlbVar.l("vote_average", true);
        zlbVar.l("vote_count", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        te4 te4Var = te4.a;
        id7 id7VarC = rn3.C(te4Var);
        y47 y47Var = y47.a;
        id7 id7VarC2 = rn3.C(y47Var);
        id7 id7VarC3 = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(te4Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Double d = null;
        Integer num = null;
        Integer num2 = null;
        String str = null;
        String str2 = null;
        Double d2 = null;
        Integer num3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    d = (Double) h13VarC.y(i9eVar, 0, te4.a, d);
                    i |= 1;
                    break;
                case 1:
                    num = (Integer) h13VarC.y(i9eVar, 1, y47.a, num);
                    i |= 2;
                    break;
                case 2:
                    num2 = (Integer) h13VarC.y(i9eVar, 2, y47.a, num2);
                    i |= 4;
                    break;
                case 3:
                    str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                    i |= 8;
                    break;
                case 4:
                    str2 = (String) h13VarC.y(i9eVar, 4, ocg.a, str2);
                    i |= 16;
                    break;
                case 5:
                    d2 = (Double) h13VarC.y(i9eVar, 5, te4.a, d2);
                    i |= 32;
                    break;
                case 6:
                    num3 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num3);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new ejh(i, d, num, num2, str, str2, d2, num3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ejh ejhVar = (ejh) obj;
        ejhVar.getClass();
        Integer num = ejhVar.g;
        Double d = ejhVar.f;
        String str = ejhVar.e;
        String str2 = ejhVar.d;
        Integer num2 = ejhVar.c;
        Integer num3 = ejhVar.b;
        Double d2 = ejhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || d2 != null) {
            i13VarC.z(i9eVar, 0, te4.a, d2);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 5, te4.a, d);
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
