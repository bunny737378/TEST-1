package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p89 implements sv5 {
    public static final p89 a;
    private static final i9e descriptor;

    static {
        p89 p89Var = new p89();
        a = p89Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistWatchedSeason", p89Var, 3);
        zlbVar.l("last_watched_at", true);
        zlbVar.l("season", true);
        zlbVar.l("show", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), rn3.C(o49.a), rn3.C(t49.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        q49 q49Var = null;
        v49 v49Var = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                q49Var = (q49) h13VarC.y(i9eVar, 1, o49.a, q49Var);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                v49Var = (v49) h13VarC.y(i9eVar, 2, t49.a, v49Var);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new r89(i, q49Var, v49Var, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        r89 r89Var = (r89) obj;
        r89Var.getClass();
        v49 v49Var = r89Var.c;
        q49 q49Var = r89Var.b;
        String str = r89Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || q49Var != null) {
            i13VarC.z(i9eVar, 1, o49.a, q49Var);
        }
        if (i13VarC.f(i9eVar) || v49Var != null) {
            i13VarC.z(i9eVar, 2, t49.a, v49Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
