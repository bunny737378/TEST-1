package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j3j implements sv5 {
    public static final j3j a;
    private static final i9e descriptor;

    static {
        j3j j3jVar = new j3j();
        a = j3jVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.WatchedEpisodeData", j3jVar, 3);
        zlbVar.l("number", false);
        zlbVar.l("plays", false);
        zlbVar.l("last_watched_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        return new id7[]{y47Var, y47Var, hfi.a};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        int iT2 = 0;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                iT = h13VarC.t(i9eVar, 0);
                i |= 1;
            } else if (iK == 1) {
                iT2 = h13VarC.t(i9eVar, 1);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.s(i9eVar, 2, hfi.a, str);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new l3j(i, iT, iT2, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        l3j l3jVar = (l3j) obj;
        l3jVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = l3jVar.a;
        String str = l3jVar.c;
        i13VarC.v(0, i, i9eVar);
        i13VarC.v(1, l3jVar.b, i9eVar);
        if (i13VarC.f(i9eVar) || !e77.i(str, "1970-01-01T00:00:00.000Z")) {
            i13VarC.o(i9eVar, 2, hfi.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
