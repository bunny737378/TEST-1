package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u2f implements sv5 {
    public static final u2f a;
    private static final i9e descriptor;

    static {
        u2f u2fVar = new u2f();
        a = u2fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklActivitiesDto", u2fVar, 5);
        zlbVar.l("all", true);
        zlbVar.l("tv_shows", true);
        zlbVar.l("anime", true);
        zlbVar.l("movies", true);
        zlbVar.l("custom_lists", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(ocg.a), rn3.C(kqf.a), rn3.C(y3f.a), rn3.C(pgf.a), rn3.C(j8f.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        mqf mqfVar = null;
        a4f a4fVar = null;
        rgf rgfVar = null;
        l8f l8fVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                str = (String) h13VarC.y(i9eVar, 0, ocg.a, str);
                i |= 1;
            } else if (iK == 1) {
                mqfVar = (mqf) h13VarC.y(i9eVar, 1, kqf.a, mqfVar);
                i |= 2;
            } else if (iK == 2) {
                a4fVar = (a4f) h13VarC.y(i9eVar, 2, y3f.a, a4fVar);
                i |= 4;
            } else if (iK == 3) {
                rgfVar = (rgf) h13VarC.y(i9eVar, 3, pgf.a, rgfVar);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                l8fVar = (l8f) h13VarC.y(i9eVar, 4, j8f.a, l8fVar);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new w2f(i, str, mqfVar, a4fVar, rgfVar, l8fVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        w2f w2fVar = (w2f) obj;
        w2fVar.getClass();
        l8f l8fVar = w2fVar.e;
        rgf rgfVar = w2fVar.d;
        a4f a4fVar = w2fVar.c;
        mqf mqfVar = w2fVar.b;
        String str = w2fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 0, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || mqfVar != null) {
            i13VarC.z(i9eVar, 1, kqf.a, mqfVar);
        }
        if (i13VarC.f(i9eVar) || a4fVar != null) {
            i13VarC.z(i9eVar, 2, y3f.a, a4fVar);
        }
        if (i13VarC.f(i9eVar) || rgfVar != null) {
            i13VarC.z(i9eVar, 3, pgf.a, rgfVar);
        }
        if (i13VarC.f(i9eVar) || l8fVar != null) {
            i13VarC.z(i9eVar, 4, j8f.a, l8fVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
