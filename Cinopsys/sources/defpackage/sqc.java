package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sqc implements sv5 {
    public static final sqc a;
    private static final i9e descriptor;

    static {
        sqc sqcVar = new sqc();
        a = sqcVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.RatedAllItem", sqcVar, 7);
        zlbVar.l("rated_at", true);
        zlbVar.l("rating", false);
        zlbVar.l("type", false);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        return new id7[]{rn3.C(ocgVar), y47.a, ocgVar, rn3.C(j1i.a), rn3.C(fai.a), rn3.C(z8i.a), rn3.C(gxh.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        int iT = 0;
        String str = null;
        String strO = null;
        l1i l1iVar = null;
        hai haiVar = null;
        b9i b9iVar = null;
        ixh ixhVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                    i |= 1;
                    break;
                case 1:
                    iT = h13VarC.t(i9eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strO = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    l1iVar = (l1i) h13VarC.y(i9eVar, 3, j1i.a, l1iVar);
                    i |= 8;
                    break;
                case 4:
                    haiVar = (hai) h13VarC.y(i9eVar, 4, fai.a, haiVar);
                    i |= 16;
                    break;
                case 5:
                    b9iVar = (b9i) h13VarC.y(i9eVar, 5, z8i.a, b9iVar);
                    i |= 32;
                    break;
                case 6:
                    ixhVar = (ixh) h13VarC.y(i9eVar, 6, gxh.a, ixhVar);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new uqc(i, str, iT, strO, l1iVar, haiVar, b9iVar, ixhVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        uqc uqcVar = (uqc) obj;
        uqcVar.getClass();
        String str = uqcVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        int i = uqcVar.b;
        ixh ixhVar = uqcVar.g;
        b9i b9iVar = uqcVar.f;
        hai haiVar = uqcVar.e;
        l1i l1iVar = uqcVar.d;
        i13VarC.v(1, i, i9eVar);
        i13VarC.w(i9eVar, 2, uqcVar.c);
        if (i13VarC.f(i9eVar) || l1iVar != null) {
            i13VarC.z(i9eVar, 3, j1i.a, l1iVar);
        }
        if (i13VarC.f(i9eVar) || haiVar != null) {
            i13VarC.z(i9eVar, 4, fai.a, haiVar);
        }
        if (i13VarC.f(i9eVar) || b9iVar != null) {
            i13VarC.z(i9eVar, 5, z8i.a, b9iVar);
        }
        if (i13VarC.f(i9eVar) || ixhVar != null) {
            i13VarC.z(i9eVar, 6, gxh.a, ixhVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
