package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ggh implements sv5 {
    public static final ggh a;
    private static final i9e descriptor;

    static {
        ggh gghVar = new ggh();
        a = gghVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbEpisodeDetails", gghVar, 9);
        zlbVar.l("id", false);
        zlbVar.l("name", false);
        zlbVar.l("overview", true);
        zlbVar.l("season_number", false);
        zlbVar.l("episode_number", false);
        zlbVar.l("air_date", true);
        zlbVar.l("runtime", true);
        zlbVar.l("still_path", true);
        zlbVar.l("vote_average", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        ocg ocgVar = ocg.a;
        return new id7[]{y47Var, ocgVar, rn3.C(ocgVar), y47Var, y47Var, rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(te4.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        Double d = null;
        String strO = null;
        String str = null;
        String str2 = null;
        Integer num = null;
        String str3 = null;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        int iT3 = 0;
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
                    strO = h13VarC.o(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                    i |= 4;
                    break;
                case 3:
                    iT2 = h13VarC.t(i9eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    iT3 = h13VarC.t(i9eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    str2 = (String) h13VarC.y(i9eVar, 5, ocg.a, str2);
                    i |= 32;
                    break;
                case 6:
                    num = (Integer) h13VarC.y(i9eVar, 6, y47.a, num);
                    i |= 64;
                    break;
                case 7:
                    str3 = (String) h13VarC.y(i9eVar, 7, ocg.a, str3);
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
        return new igh(i, iT, strO, str, iT2, iT3, str2, num, str3, d);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        igh ighVar = (igh) obj;
        ighVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = ighVar.a;
        Double d = ighVar.i;
        String str = ighVar.h;
        Integer num = ighVar.g;
        String str2 = ighVar.f;
        String str3 = ighVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.w(i9eVar, 1, ighVar.b);
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        i13VarC.v(3, ighVar.d, i9eVar);
        i13VarC.v(4, ighVar.e, i9eVar);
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
