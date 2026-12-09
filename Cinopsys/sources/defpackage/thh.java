package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class thh implements sv5 {
    public static final thh a;
    private static final i9e descriptor;

    static {
        thh thhVar = new thh();
        a = thhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.tmdb.TmdbFindTvEpisodeResult", thhVar, 5);
        zlbVar.l("id", false);
        zlbVar.l("name", true);
        zlbVar.l("episode_number", true);
        zlbVar.l("season_number", true);
        zlbVar.l("show_id", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{y47Var, rn3.C(ocg.a), rn3.C(y47Var), rn3.C(y47Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String str = null;
        Integer num = null;
        Integer num2 = null;
        Integer num3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            } else if (iK == 2) {
                num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                i |= 4;
            } else if (iK == 3) {
                num2 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num2);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                num3 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num3);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new vhh(i, iT, str, num, num2, num3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        vhh vhhVar = (vhh) obj;
        vhhVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = vhhVar.a;
        Integer num = vhhVar.e;
        Integer num2 = vhhVar.d;
        Integer num3 = vhhVar.c;
        String str = vhhVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 3, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 4, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
