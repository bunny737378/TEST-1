package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class faf implements sv5 {
    public static final faf a;
    private static final i9e descriptor;

    static {
        faf fafVar = new faf();
        a = fafVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklHistoryEpisode", fafVar, 4);
        zlbVar.l("number", false);
        zlbVar.l("watched_at", true);
        zlbVar.l("ids", true);
        zlbVar.l("is_rewatch", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{y47.a, rn3.C(ocg.a), rn3.C(irf.a), rn3.C(al1.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String str = null;
        krf krfVar = null;
        Boolean bool = null;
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
                krfVar = (krf) h13VarC.y(i9eVar, 2, irf.a, krfVar);
                i |= 4;
            } else {
                if (iK != 3) {
                    qp3.d(iK);
                    return null;
                }
                bool = (Boolean) h13VarC.y(i9eVar, 3, al1.a, bool);
                i |= 8;
            }
        }
        h13VarC.a(i9eVar);
        return new haf(i, iT, str, krfVar, bool);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        haf hafVar = (haf) obj;
        hafVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        int i = hafVar.a;
        Boolean bool = hafVar.d;
        krf krfVar = hafVar.c;
        String str = hafVar.b;
        i13VarC.v(0, i, i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || krfVar != null) {
            i13VarC.z(i9eVar, 2, irf.a, krfVar);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 3, al1.a, bool);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
