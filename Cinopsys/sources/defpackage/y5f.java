package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y5f implements sv5 {
    public static final y5f a;
    private static final i9e descriptor;

    static {
        y5f y5fVar = new y5f();
        a = y5fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklCheckInIds", y5fVar, 2);
        zlbVar.l("simkl", true);
        zlbVar.l("tmdb", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(hg8.a), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        Long l = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 1, ocg.a, str);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new a6f(i, l, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        a6f a6fVar = (a6f) obj;
        a6fVar.getClass();
        String str = a6fVar.b;
        Long l = a6fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
