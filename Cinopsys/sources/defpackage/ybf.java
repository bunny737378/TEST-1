package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ybf implements sv5 {
    public static final ybf a;
    private static final i9e descriptor;

    static {
        ybf ybfVar = new ybf();
        a = ybfVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.SimklListItemRefIds", ybfVar, 3);
        zlbVar.l("simkl", true);
        zlbVar.l("tmdb", true);
        zlbVar.l("imdb", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        id7 id7VarC = rn3.C(hg8.a);
        cc7 cc7Var = cc7.a;
        return new id7[]{id7VarC, rn3.C(cc7Var), rn3.C(cc7Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Long l = null;
        zb7 zb7Var = null;
        zb7 zb7Var2 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                i |= 1;
            } else if (iK == 1) {
                zb7Var = (zb7) h13VarC.y(i9eVar, 1, cc7.a, zb7Var);
                i |= 2;
            } else {
                if (iK != 2) {
                    qp3.d(iK);
                    return null;
                }
                zb7Var2 = (zb7) h13VarC.y(i9eVar, 2, cc7.a, zb7Var2);
                i |= 4;
            }
        }
        h13VarC.a(i9eVar);
        return new acf(i, l, zb7Var, zb7Var2);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        acf acfVar = (acf) obj;
        acfVar.getClass();
        zb7 zb7Var = acfVar.c;
        zb7 zb7Var2 = acfVar.b;
        Long l = acfVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || zb7Var2 != null) {
            i13VarC.z(i9eVar, 1, cc7.a, zb7Var2);
        }
        if (i13VarC.f(i9eVar) || zb7Var != null) {
            i13VarC.z(i9eVar, 2, cc7.a, zb7Var);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
