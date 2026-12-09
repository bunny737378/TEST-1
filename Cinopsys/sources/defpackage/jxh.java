package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jxh implements sv5 {
    public static final jxh a;
    private static final i9e descriptor;

    static {
        jxh jxhVar = new jxh();
        a = jxhVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktExtendedRatings", jxhVar, 7);
        zlbVar.l("trakt", true);
        zlbVar.l("tmdb", true);
        zlbVar.l("imdb", true);
        zlbVar.l("metascore", true);
        zlbVar.l("rotten_tomatoes", true);
        zlbVar.l("mal", true);
        zlbVar.l("letterboxd", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(h7i.a);
        tci tciVar = tci.a;
        return new id7[]{id7VarC, rn3.C(tciVar), rn3.C(tciVar), rn3.C(g1i.a), rn3.C(c8i.a), rn3.C(tciVar), rn3.C(tciVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        j7i j7iVar = null;
        vci vciVar = null;
        vci vciVar2 = null;
        i1i i1iVar = null;
        e8i e8iVar = null;
        vci vciVar3 = null;
        vci vciVar4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    j7iVar = (j7i) h13VarC.y(i9eVar, 0, h7i.a, j7iVar);
                    i |= 1;
                    break;
                case 1:
                    vciVar = (vci) h13VarC.y(i9eVar, 1, tci.a, vciVar);
                    i |= 2;
                    break;
                case 2:
                    vciVar2 = (vci) h13VarC.y(i9eVar, 2, tci.a, vciVar2);
                    i |= 4;
                    break;
                case 3:
                    i1iVar = (i1i) h13VarC.y(i9eVar, 3, g1i.a, i1iVar);
                    i |= 8;
                    break;
                case 4:
                    e8iVar = (e8i) h13VarC.y(i9eVar, 4, c8i.a, e8iVar);
                    i |= 16;
                    break;
                case 5:
                    vciVar3 = (vci) h13VarC.y(i9eVar, 5, tci.a, vciVar3);
                    i |= 32;
                    break;
                case 6:
                    vciVar4 = (vci) h13VarC.y(i9eVar, 6, tci.a, vciVar4);
                    i |= 64;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new lxh(i, j7iVar, vciVar, vciVar2, i1iVar, e8iVar, vciVar3, vciVar4);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        lxh lxhVar = (lxh) obj;
        lxhVar.getClass();
        vci vciVar = lxhVar.g;
        vci vciVar2 = lxhVar.f;
        e8i e8iVar = lxhVar.e;
        i1i i1iVar = lxhVar.d;
        vci vciVar3 = lxhVar.c;
        vci vciVar4 = lxhVar.b;
        j7i j7iVar = lxhVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || j7iVar != null) {
            i13VarC.z(i9eVar, 0, h7i.a, j7iVar);
        }
        if (i13VarC.f(i9eVar) || vciVar4 != null) {
            i13VarC.z(i9eVar, 1, tci.a, vciVar4);
        }
        if (i13VarC.f(i9eVar) || vciVar3 != null) {
            i13VarC.z(i9eVar, 2, tci.a, vciVar3);
        }
        if (i13VarC.f(i9eVar) || i1iVar != null) {
            i13VarC.z(i9eVar, 3, g1i.a, i1iVar);
        }
        if (i13VarC.f(i9eVar) || e8iVar != null) {
            i13VarC.z(i9eVar, 4, c8i.a, e8iVar);
        }
        if (i13VarC.f(i9eVar) || vciVar2 != null) {
            i13VarC.z(i9eVar, 5, tci.a, vciVar2);
        }
        if (i13VarC.f(i9eVar) || vciVar != null) {
            i13VarC.z(i9eVar, 6, tci.a, vciVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
