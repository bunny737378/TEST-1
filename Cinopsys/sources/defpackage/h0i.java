package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h0i implements sv5 {
    public static final h0i a;
    private static final i9e descriptor;

    static {
        h0i h0iVar = new h0i();
        a = h0iVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktListOwner", h0iVar, 3);
        zlbVar.l("username", true);
        zlbVar.l("name", true);
        zlbVar.l("ids", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(pei.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        rei reiVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                str2 = (String) h13VarC.y(i9eVar, 1, ocg.a, str2);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                reiVar = (rei) h13VarC.y(i9eVar, 2, pei.a, reiVar);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new j0i(i, str, str2, reiVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        j0i j0iVar = (j0i) obj;
        j0iVar.getClass();
        rei reiVar = j0iVar.c;
        String str = j0iVar.b;
        String str2 = j0iVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || reiVar != null) {
            i13VarC.z(i9eVar, 2, pei.a, reiVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
