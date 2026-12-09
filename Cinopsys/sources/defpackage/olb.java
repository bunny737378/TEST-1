package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class olb implements sv5 {
    public static final olb a;
    private static final i9e descriptor;

    static {
        olb olbVar = new olb();
        a = olbVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.plex.PlexSearchResult", olbVar, 1);
        zlbVar.l("Metadata", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(flb.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        hlb hlbVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                hlbVar = (hlb) h13VarC.y(i9eVar, 0, flb.a, hlbVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new qlb(i, hlbVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        qlb qlbVar = (qlb) obj;
        qlbVar.getClass();
        hlb hlbVar = qlbVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || hlbVar != null) {
            i13VarC.z(i9eVar, 0, flb.a, hlbVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
