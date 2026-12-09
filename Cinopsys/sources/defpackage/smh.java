package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class smh implements sv5 {
    public static final smh a;
    private static final i9e descriptor;

    static {
        smh smhVar = new smh();
        a = smhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbSeasonEpisode", smhVar, 11);
        zlbVar.l("id", false);
        zlbVar.l("name", true);
        zlbVar.l("overview", true);
        zlbVar.l("season_number", false);
        zlbVar.l("episode_number", false);
        zlbVar.l("still_path", true);
        zlbVar.l("air_date", true);
        zlbVar.l("runtime", true);
        zlbVar.l("vote_average", true);
        zlbVar.l("vote_count", true);
        zlbVar.l("episode_type", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        ocg ocgVar = ocg.a;
        return new id7[]{y47Var, rn3.C(ocgVar), rn3.C(ocgVar), y47Var, y47Var, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(te4.a), rn3.C(y47Var), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        String str = null;
        Integer num = null;
        boolean z = true;
        Double d = null;
        int i = 0;
        int iT = 0;
        String str2 = null;
        String str3 = null;
        int iT2 = 0;
        int iT3 = 0;
        String str4 = null;
        String str5 = null;
        Integer num2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    iT = h13VarC.t(i9eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                    i |= 2;
                    break;
                case 2:
                    str3 = (String) h13VarC.y(i9eVar, 2, ocg.a, str3);
                    i |= 4;
                    break;
                case 3:
                    iT2 = h13VarC.t(i9eVar, 3);
                    i |= 8;
                    continue;
                case 4:
                    iT3 = h13VarC.t(i9eVar, 4);
                    i |= 16;
                    continue;
                case 5:
                    str4 = (String) h13VarC.y(i9eVar, 5, ocg.a, str4);
                    i |= 32;
                    break;
                case 6:
                    str5 = (String) h13VarC.y(i9eVar, 6, ocg.a, str5);
                    i |= 64;
                    break;
                case 7:
                    num2 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num2);
                    i |= 128;
                    break;
                case 8:
                    d = (Double) h13VarC.y(i9eVar, 8, te4.a, d);
                    i |= 256;
                    break;
                case 9:
                    num = (Integer) h13VarC.y(i9eVar, 9, y47.a, num);
                    i |= 512;
                    break;
                case 10:
                    str = (String) h13VarC.y(i9eVar, 10, ocg.a, str);
                    i |= 1024;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
            z = z;
        }
        h13VarC.a(i9eVar);
        return new umh(i, iT, str2, str3, iT2, iT3, str4, str5, num2, d, num, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        umh umhVar = (umh) obj;
        umhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = umhVar.a;
        String str = umhVar.k;
        Integer num = umhVar.j;
        Double d = umhVar.i;
        Integer num2 = umhVar.h;
        String str2 = umhVar.g;
        String str3 = umhVar.f;
        String str4 = umhVar.c;
        String str5 = umhVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str4);
        }
        i13VarC.v(3, umhVar.d, i9eVar);
        i13VarC.v(4, umhVar.e, i9eVar);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 7, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 8, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 9, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
