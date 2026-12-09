package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jnh implements sv5 {
    public static final jnh a;
    private static final i9e descriptor;

    static {
        jnh jnhVar = new jnh();
        a = jnhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbShowSeason", jnhVar, 8);
        zlbVar.l("id", true);
        zlbVar.l("name", true);
        zlbVar.l("overview", true);
        zlbVar.l("season_number", true);
        zlbVar.l("episode_count", true);
        zlbVar.l("air_date", true);
        zlbVar.l("poster_path", true);
        zlbVar.l("vote_average", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(te4.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        Integer num = null;
        String str = null;
        String str2 = null;
        Integer num2 = null;
        Integer num3 = null;
        String str3 = null;
        String str4 = null;
        Double d = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    continue;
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
                    str4 = (String) h13VarC.y(i9eVar, 6, ocg.a, str4);
                    i |= 64;
                    break;
                case 7:
                    d = (Double) h13VarC.y(i9eVar, 7, te4.a, d);
                    i |= 128;
                    break;
                default:
                    qp3.d(iK);
                    return obj;
            }
            obj = null;
        }
        h13VarC.a(i9eVar);
        return new lnh(i, num, str, str2, num2, num3, str3, str4, d);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lnh lnhVar = (lnh) obj;
        lnhVar.getClass();
        Double d = lnhVar.h;
        String str = lnhVar.g;
        String str2 = lnhVar.f;
        Integer num = lnhVar.e;
        Integer num2 = lnhVar.d;
        String str3 = lnhVar.c;
        String str4 = lnhVar.b;
        Integer num3 = lnhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 7, te4.a, d);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
