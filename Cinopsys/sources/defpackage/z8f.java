package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z8f implements sv5 {
    public static final z8f a;
    private static final i9e descriptor;

    static {
        z8f z8fVar = new z8f();
        a = z8fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklEditMemoError", z8fVar, 2);
        zlbVar.l("request", true);
        zlbVar.l("error", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(sgf.a), rn3.C(c9f.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        ugf ugfVar = null;
        e9f e9fVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else if (iK == 0) {
                ugfVar = (ugf) h13VarC.y(i9eVar, 0, sgf.a, ugfVar);
                i |= 1;
            } else {
                if (iK != 1) {
                    qp3.d(iK);
                    return null;
                }
                e9fVar = (e9f) h13VarC.y(i9eVar, 1, c9f.a, e9fVar);
                i |= 2;
            }
        }
        h13VarC.a(i9eVar);
        return new b9f(i, ugfVar, e9fVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        b9f b9fVar = (b9f) obj;
        b9fVar.getClass();
        e9f e9fVar = b9fVar.b;
        ugf ugfVar = b9fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || ugfVar != null) {
            i13VarC.z(i9eVar, 0, sgf.a, ugfVar);
        }
        if (i13VarC.f(i9eVar) || e9fVar != null) {
            i13VarC.z(i9eVar, 1, c9f.a, e9fVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
