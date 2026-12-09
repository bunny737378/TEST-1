package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cxd implements sv5 {
    public static final cxd a;
    private static final i9e descriptor;

    static {
        cxd cxdVar = new cxd();
        a = cxdVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.ui.navigation.SeasonDetailKey", cxdVar, 4);
        zlbVar.l("showBackendId", false);
        zlbVar.l("seasonNumber", false);
        zlbVar.l("showTmdbId", true);
        zlbVar.l("scrollToEpisode", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{ocg.a, y47Var, rn3.C(y47Var), rn3.C(y47Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String strO = null;
        Integer num = null;
        Integer num2 = null;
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
                num = (Integer) h13VarC.y(i9eVar, 2, y47.a, num);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                num2 = (Integer) h13VarC.y(i9eVar, 3, y47.a, num2);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new exd(i, strO, iT, num, num2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        exd exdVar = (exd) obj;
        exdVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        String str = exdVar.a;
        Integer num = exdVar.d;
        Integer num2 = exdVar.c;
        i13VarC.w(i9eVar, 0, str);
        i13VarC.v(1, exdVar.b, i9eVar);
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 2, y47.a, num2);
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
