package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e6f implements sv5 {
    public static final e6f a;
    private static final i9e descriptor;

    static {
        e6f e6fVar = new e6f();
        a = e6fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklCheckInRequest", e6fVar, 5);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("episode", true);
        zlbVar.l("progress", true);
        zlbVar.l("message", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        b6f b6fVar = b6f.a;
        return new id7[]{rn3.C(b6fVar), rn3.C(b6fVar), rn3.C(v5f.a), rn3.C(te4.a), rn3.C(ocg.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        d6f d6fVar = null;
        d6f d6fVar2 = null;
        x5f x5fVar = null;
        Double d = null;
        String str = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                d6fVar = (d6f) h13VarC.y(i9eVar, 0, b6f.a, d6fVar);
                i |= 1;
            } else if (iK == 1) {
                d6fVar2 = (d6f) h13VarC.y(i9eVar, 1, b6f.a, d6fVar2);
                i |= 2;
            } else if (iK == 2) {
                x5fVar = (x5f) h13VarC.y(i9eVar, 2, v5f.a, x5fVar);
                i |= 4;
            } else if (iK == 3) {
                d = (Double) h13VarC.y(i9eVar, 3, te4.a, d);
                i |= 8;
            } else {
                if (iK != 4) {
                    qp3.d(iK);
                    return null;
                }
                str = (String) h13VarC.y(i9eVar, 4, ocg.a, str);
                i |= 16;
            }
        }
        h13VarC.a(i9eVar);
        return new g6f(i, d6fVar, d6fVar2, x5fVar, d, str);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        g6f g6fVar = (g6f) obj;
        g6fVar.getClass();
        String str = g6fVar.e;
        Double d = g6fVar.d;
        x5f x5fVar = g6fVar.c;
        d6f d6fVar = g6fVar.b;
        d6f d6fVar2 = g6fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || d6fVar2 != null) {
            i13VarC.z(i9eVar, 0, b6f.a, d6fVar2);
        }
        if (i13VarC.f(i9eVar) || d6fVar != null) {
            i13VarC.z(i9eVar, 1, b6f.a, d6fVar);
        }
        if (i13VarC.f(i9eVar) || x5fVar != null) {
            i13VarC.z(i9eVar, 2, v5f.a, x5fVar);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 3, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
