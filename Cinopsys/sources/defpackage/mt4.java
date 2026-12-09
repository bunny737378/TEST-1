package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mt4 implements sv5 {
    public static final mt4 a;
    private static final i9e descriptor;

    static {
        mt4 mt4Var = new mt4();
        a = mt4Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.EpisodeCommentsKey", mt4Var, 4);
        zlbVar.l("showBackendId", false);
        zlbVar.l("seasonNumber", false);
        zlbVar.l("episodeNumber", false);
        zlbVar.l("title", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        id7 id7VarC = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{ocgVar, y47Var, y47Var, id7VarC};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        String strO = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                strO = h13VarC.o(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                iT = h13VarC.t(i9eVar, 1);
                i |= 2;
            } else if (iK == 2) {
                iT2 = h13VarC.t(i9eVar, 2);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 3, ocg.a, str);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new ot4(i, iT, iT2, strO, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ot4 ot4Var = (ot4) obj;
        ot4Var.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = ot4Var.a;
        String str2 = ot4Var.d;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.v(1, ot4Var.b, i9eVar);
        i13VarC.v(2, ot4Var.c, i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
