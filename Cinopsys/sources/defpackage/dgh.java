package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dgh implements sv5 {
    public static final dgh a;
    private static final i9e descriptor;

    static {
        dgh dghVar = new dgh();
        a = dghVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbEpisodeBrief", dghVar, 9);
        zlbVar.l("id", true);
        zlbVar.l("name", true);
        zlbVar.l("overview", true);
        zlbVar.l("season_number", true);
        zlbVar.l("episode_number", true);
        zlbVar.l("air_date", true);
        zlbVar.l("runtime", true);
        zlbVar.l("still_path", true);
        zlbVar.l("vote_average", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(te4.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        Double d = null;
        Integer num = null;
        String str = null;
        String str2 = null;
        Integer num2 = null;
        Integer num3 = null;
        String str3 = null;
        Integer num4 = null;
        String str4 = null;
        int i = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                    i |= 1;
                    break;
                case 1:
                    str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                    i |= 2;
                    break;
                case 2:
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    break;
                case 3:
                    num2 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num2);
                    i |= 8;
                    break;
                case 4:
                    num3 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num3);
                    i |= 16;
                    break;
                case 5:
                    str3 = (String) h13VarC.y(i9eVar, 5, ocg.a, str3);
                    i |= 32;
                    break;
                case 6:
                    num4 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num4);
                    i |= 64;
                    break;
                case 7:
                    str4 = (String) h13VarC.y(i9eVar, 7, ocg.a, str4);
                    i |= 128;
                    break;
                case 8:
                    d = (Double) h13VarC.y(i9eVar, 8, te4.a, d);
                    i |= 256;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new fgh(i, num, str, str2, num2, num3, str3, num4, str4, d);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fgh fghVar = (fgh) obj;
        fghVar.getClass();
        Double d = fghVar.i;
        String str = fghVar.h;
        Integer num = fghVar.g;
        String str2 = fghVar.f;
        Integer num2 = fghVar.e;
        Integer num3 = fghVar.d;
        String str3 = fghVar.c;
        String str4 = fghVar.b;
        Integer num4 = fghVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 4, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 6, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 8, te4.a, d);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
