package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class izh implements sv5 {
    public static final izh a;
    private static final i9e descriptor;

    static {
        izh izhVar = new izh();
        a = izhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktLimits", izhVar, 5);
        zlbVar.l("list", true);
        zlbVar.l("watchlist", true);
        zlbVar.l("favorites", true);
        zlbVar.l("collection", true);
        zlbVar.l("notes", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        e0i e0iVar = e0i.a;
        return new id7[]{rn3.C(e0iVar), rn3.C(e0iVar), rn3.C(e0iVar), rn3.C(e0iVar), rn3.C(e0iVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        g0i g0iVar = null;
        g0i g0iVar2 = null;
        g0i g0iVar3 = null;
        g0i g0iVar4 = null;
        g0i g0iVar5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                g0iVar = (g0i) h13VarC.y(i9eVar, 0, e0i.a, g0iVar);
                i |= 1;
            } else if (iK == 1) {
                g0iVar2 = (g0i) h13VarC.y(i9eVar, 1, e0i.a, g0iVar2);
                i |= 2;
            } else if (iK == 2) {
                g0iVar3 = (g0i) h13VarC.y(i9eVar, 2, e0i.a, g0iVar3);
                i |= 4;
            } else if (iK == 3) {
                g0iVar4 = (g0i) h13VarC.y(i9eVar, 3, e0i.a, g0iVar4);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                g0iVar5 = (g0i) h13VarC.y(i9eVar, 4, e0i.a, g0iVar5);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new kzh(i, g0iVar, g0iVar2, g0iVar3, g0iVar4, g0iVar5);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        kzh kzhVar = (kzh) obj;
        kzhVar.getClass();
        g0i g0iVar = kzhVar.e;
        g0i g0iVar2 = kzhVar.d;
        g0i g0iVar3 = kzhVar.c;
        g0i g0iVar4 = kzhVar.b;
        g0i g0iVar5 = kzhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || g0iVar5 != null) {
            i13VarC.z(i9eVar, 0, e0i.a, g0iVar5);
        }
        if (i13VarC.f(i9eVar) || g0iVar4 != null) {
            i13VarC.z(i9eVar, 1, e0i.a, g0iVar4);
        }
        if (i13VarC.f(i9eVar) || g0iVar3 != null) {
            i13VarC.z(i9eVar, 2, e0i.a, g0iVar3);
        }
        if (i13VarC.f(i9eVar) || g0iVar2 != null) {
            i13VarC.z(i9eVar, 3, e0i.a, g0iVar2);
        }
        if (i13VarC.f(i9eVar) || g0iVar != null) {
            i13VarC.z(i9eVar, 4, e0i.a, g0iVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
