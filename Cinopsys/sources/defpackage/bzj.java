package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bzj implements sv5 {
    public static final bzj a;
    private static final i9e descriptor;

    static {
        bzj bzjVar = new bzj();
        a = bzjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrScrobbleEpisode", bzjVar, 2);
        zlbVar.l("season", false);
        zlbVar.l("number", false);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{y47Var, y47Var};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                iT2 = h13VarC.t(i9eVar, 1);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new dzj(i, iT, iT2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        dzj dzjVar = (dzj) obj;
        dzjVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        i13VarC.v(0, dzjVar.a, i9eVar);
        i13VarC.v(1, dzjVar.b, i9eVar);
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
