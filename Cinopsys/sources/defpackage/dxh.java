package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dxh implements sv5 {
    public static final dxh a;
    private static final i9e descriptor;

    static {
        dxh dxhVar = new dxh();
        a = dxhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktEpisodeIds", dxhVar, 4);
        zlbVar.l("trakt", true);
        zlbVar.l("tvdb", true);
        zlbVar.l("imdb", true);
        zlbVar.l("tmdb", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocg.a), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        String str = null;
        Integer num3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                i |= 1;
            } else if (iK == 1) {
                num2 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num2);
                i |= 2;
            } else if (iK == 2) {
                str = (String) h13VarC.y(i9eVar, 2, ocg.a, str);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                num3 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num3);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new fxh(i, num, num2, str, num3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        fxh fxhVar = (fxh) obj;
        fxhVar.getClass();
        Integer num = fxhVar.d;
        String str = fxhVar.c;
        Integer num2 = fxhVar.b;
        Integer num3 = fxhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 3, y47.a, num);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
