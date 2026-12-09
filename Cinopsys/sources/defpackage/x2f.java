package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x2f implements sv5 {
    public static final x2f a;
    private static final i9e descriptor;

    static {
        x2f x2fVar = new x2f();
        a = x2fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklAddStatus", x2fVar, 2);
        zlbVar.l("request", true);
        zlbVar.l("response", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(a3f.a), rn3.C(d3f.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        c3f c3fVar = null;
        f3f f3fVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                c3fVar = (c3f) h13VarC.y(i9eVar, 0, a3f.a, c3fVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                f3fVar = (f3f) h13VarC.y(i9eVar, 1, d3f.a, f3fVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new z2f(i, c3fVar, f3fVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        z2f z2fVar = (z2f) obj;
        z2fVar.getClass();
        f3f f3fVar = z2fVar.b;
        c3f c3fVar = z2fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || c3fVar != null) {
            i13VarC.z(i9eVar, 0, a3f.a, c3fVar);
        }
        if (i13VarC.f(i9eVar) || f3fVar != null) {
            i13VarC.z(i9eVar, 1, d3f.a, f3fVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
