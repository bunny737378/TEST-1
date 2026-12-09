package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j8f implements sv5 {
    public static final j8f a;
    private static final i9e descriptor;

    static {
        j8f j8fVar = new j8f();
        a = j8fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.sync.SimklCustomListsActivities", j8fVar, 1);
        zlbVar.l("lists", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        return new id7[]{rn3.C(g8f.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        boolean z = true;
        int i = 0;
        i8f i8fVar = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            if (iK == -1) {
                z = false;
            } else {
                if (iK != 0) {
                    qp3.d(iK);
                    return null;
                }
                i8fVar = (i8f) h13VarC.y(i9eVar, 0, g8f.a, i8fVar);
                i = 1;
            }
        }
        h13VarC.a(i9eVar);
        return new l8f(i, i8fVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        l8f l8fVar = (l8f) obj;
        l8fVar.getClass();
        i8f i8fVar = l8fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || i8fVar != null) {
            i13VarC.z(i9eVar, 0, g8f.a, i8fVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
