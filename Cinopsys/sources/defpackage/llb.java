package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class llb implements sv5 {
    public static final llb a;
    private static final i9e descriptor;

    static {
        llb llbVar = new llb();
        a = llbVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.plex.PlexSearchResponse", llbVar, 1);
        zlbVar.l("MediaContainer", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(blb.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        dlb dlbVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                dlbVar = (dlb) h13VarC.y(i9eVar, 0, blb.a, dlbVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new nlb(i, dlbVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        nlb nlbVar = (nlb) obj;
        nlbVar.getClass();
        dlb dlbVar = nlbVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || dlbVar != null) {
            i13VarC.z(i9eVar, 0, blb.a, dlbVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
