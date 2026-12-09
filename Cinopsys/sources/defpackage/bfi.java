package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bfi implements sv5 {
    public static final bfi a;
    private static final i9e descriptor;

    static {
        bfi bfiVar = new bfi();
        a = bfiVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.trakt.TraktUserStats", bfiVar, 6);
        zlbVar.l("movies", true);
        zlbVar.l("shows", true);
        zlbVar.l("seasons", true);
        zlbVar.l("episodes", true);
        zlbVar.l("network", true);
        zlbVar.l("ratings", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(x0a.a), rn3.C(d1f.a), rn3.C(a0e.a), rn3.C(kx4.a), rn3.C(qaa.a), rn3.C(oxc.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        z0a z0aVar = null;
        f1f f1fVar = null;
        c0e c0eVar = null;
        mx4 mx4Var = null;
        saa saaVar = null;
        qxc qxcVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    break;
                case 0:
                    z0aVar = (z0a) h13VarC.y(i9eVar, 0, x0a.a, z0aVar);
                    i |= 1;
                    break;
                case 1:
                    f1fVar = (f1f) h13VarC.y(i9eVar, 1, d1f.a, f1fVar);
                    i |= 2;
                    break;
                case 2:
                    c0eVar = (c0e) h13VarC.y(i9eVar, 2, a0e.a, c0eVar);
                    i |= 4;
                    break;
                case 3:
                    mx4Var = (mx4) h13VarC.y(i9eVar, 3, kx4.a, mx4Var);
                    i |= 8;
                    break;
                case 4:
                    saaVar = (saa) h13VarC.y(i9eVar, 4, qaa.a, saaVar);
                    i |= 16;
                    break;
                case 5:
                    qxcVar = (qxc) h13VarC.y(i9eVar, 5, oxc.a, qxcVar);
                    i |= 32;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new dfi(i, z0aVar, f1fVar, c0eVar, mx4Var, saaVar, qxcVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        dfi dfiVar = (dfi) obj;
        dfiVar.getClass();
        qxc qxcVar = dfiVar.f;
        saa saaVar = dfiVar.e;
        mx4 mx4Var = dfiVar.d;
        c0e c0eVar = dfiVar.c;
        f1f f1fVar = dfiVar.b;
        z0a z0aVar = dfiVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || z0aVar != null) {
            i13VarC.z(i9eVar, 0, x0a.a, z0aVar);
        }
        if (i13VarC.f(i9eVar) || f1fVar != null) {
            i13VarC.z(i9eVar, 1, d1f.a, f1fVar);
        }
        if (i13VarC.f(i9eVar) || c0eVar != null) {
            i13VarC.z(i9eVar, 2, a0e.a, c0eVar);
        }
        if (i13VarC.f(i9eVar) || mx4Var != null) {
            i13VarC.z(i9eVar, 3, kx4.a, mx4Var);
        }
        if (i13VarC.f(i9eVar) || saaVar != null) {
            i13VarC.z(i9eVar, 4, qaa.a, saaVar);
        }
        if (i13VarC.f(i9eVar) || qxcVar != null) {
            i13VarC.z(i9eVar, 5, oxc.a, qxcVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
